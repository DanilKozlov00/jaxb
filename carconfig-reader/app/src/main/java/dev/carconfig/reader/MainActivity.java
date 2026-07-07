package dev.carconfig.reader;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;

/**
 * Safe read-only probe for Geely/LGE factory CarConfig.
 *
 * It sends only the existing AT read command CAR_CONFIG_READ_REQ for parameter 191 through
 * FACTORY_COMMAND_REQUEST and then polls FACTORY_COMMAND_RESULT. No MICOM write command,
 * MP mode command, HIDL set(), or factory reset property is used here.
 */
public final class MainActivity extends Activity {
    private static final String TAG = "CarConfigReader";
    private static final String LGE_CAR_PACKAGE = "com.lge.car";
    private static final String LGE_CAR_SERVICE = "com.lge.car.LgeCarService";
    private static final String LGE_PROPERTY_SERVICE_NAME = "property";
    private static final int FACTORY_COMMAND_REQUEST = 561011200;
    private static final int FACTORY_COMMAND_RESULT = 561011201;
    private static final String READ_REGION_AT_COMMAND = "AT+CAR_CONFIG_READ_REQ:191";
    private static final long RESULT_POLL_DELAY_MS = 500L;
    private static final int RESULT_POLL_ATTEMPTS = 10;

    private final Handler mainHandler = new Handler(Looper.getMainLooper());
    private TextView logView;
    private Button readButton;

    private Object lgeCar;
    private Object propertyService;

    private final ServiceConnection serviceConnection = new ServiceConnection() {
        @Override
        public void onServiceConnected(ComponentName name, IBinder service) {
            append("Connected to " + name.flattenToShortString());
            try {
                lgeCar = asInterface("lge.car.ILgeCar$Stub", service);
                IBinder propertyBinder = (IBinder) invoke(lgeCar, "getLgeCarService", new Class<?>[]{String.class}, LGE_PROPERTY_SERVICE_NAME);
                propertyService = asInterface("lge.car.property.ILgeCarProperty$Stub", propertyBinder);
                append("LGE property service is ready");
                readRegion();
            } catch (Throwable t) {
                appendError("Failed to initialize LGE car binders", t);
            }
        }

        @Override
        public void onServiceDisconnected(ComponentName name) {
            append("Disconnected from " + name.flattenToShortString());
            lgeCar = null;
            propertyService = null;
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(createContentView());
        append("Ready. This app only reads CarConfig 191.");
        append("Sign with platform/test key before installing on the vehicle.");
    }

    @Override
    protected void onDestroy() {
        try {
            unbindService(serviceConnection);
        } catch (IllegalArgumentException ignored) {
            // Not bound.
        }
        super.onDestroy();
    }

    private View createContentView() {
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        int padding = dp(16);
        root.setPadding(padding, padding, padding, padding);

        readButton = new Button(this);
        readButton.setText("Read telematics region (CarConfig 191)");
        readButton.setOnClickListener(v -> bindAndRead());
        root.addView(readButton, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT));

        logView = new TextView(this);
        logView.setTextIsSelectable(true);
        logView.setTextSize(14f);

        ScrollView scrollView = new ScrollView(this);
        scrollView.addView(logView);
        root.addView(scrollView, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                0,
                1f));

        return root;
    }

    private void bindAndRead() {
        readButton.setEnabled(false);
        append("Binding to LGE car service...");
        Intent intent = new Intent();
        intent.setClassName(LGE_CAR_PACKAGE, LGE_CAR_SERVICE);
        boolean bound = bindService(intent, serviceConnection, Context.BIND_AUTO_CREATE);
        if (!bound) {
            append("bindService returned false");
            readButton.setEnabled(true);
        }
    }

    private void readRegion() {
        if (propertyService == null) {
            append("Property service is not ready");
            readButton.setEnabled(true);
            return;
        }
        try {
            append("Sending read-only AT command: " + READ_REGION_AT_COMMAND);
            Object requestValue = newLgeCarPropertyValue(
                    FACTORY_COMMAND_REQUEST,
                    0,
                    READ_REGION_AT_COMMAND);
            invoke(propertyService, "setProperty", new Class<?>[]{requestValue.getClass()}, requestValue);
            pollResult(1);
        } catch (Throwable t) {
            appendError("Failed to send read command", t);
            readButton.setEnabled(true);
        }
    }

    private void pollResult(int attempt) {
        mainHandler.postDelayed(() -> {
            try {
                Object result = invoke(propertyService, "getProperty", new Class<?>[]{int.class, int.class}, FACTORY_COMMAND_RESULT, 0);
                Object rawValue = invoke(result, "getValue", new Class<?>[]{});
                String printable = printableValue(rawValue);
                append("FACTORY_COMMAND_RESULT attempt " + attempt + ": " + printable);
                readButton.setEnabled(true);
            } catch (Throwable t) {
                if (attempt < RESULT_POLL_ATTEMPTS) {
                    pollResult(attempt + 1);
                } else {
                    appendError("No readable result after polling", t);
                    readButton.setEnabled(true);
                }
            }
        }, RESULT_POLL_DELAY_MS);
    }

    private Object newLgeCarPropertyValue(int propertyId, int areaId, Object value) throws Exception {
        Class<?> valueClass = Class.forName("lge.car.property.LgeCarPropertyValue");
        Constructor<?> ctor = valueClass.getConstructor(int.class, int.class, Object.class);
        return ctor.newInstance(propertyId, areaId, value);
    }

    private Object asInterface(String stubClassName, IBinder binder) throws Exception {
        Class<?> stubClass = Class.forName(stubClassName);
        Method asInterface = stubClass.getMethod("asInterface", IBinder.class);
        return asInterface.invoke(null, binder);
    }

    private Object invoke(Object target, String methodName, Class<?>[] argTypes, Object... args) throws Exception {
        Method method = target.getClass().getMethod(methodName, argTypes);
        return method.invoke(target, args);
    }

    private String printableValue(Object rawValue) {
        if (rawValue == null) {
            return "<null>";
        }
        if (rawValue instanceof byte[]) {
            byte[] bytes = (byte[]) rawValue;
            return new String(bytes, StandardCharsets.UTF_8).trim() + "  [hex=" + toHex(bytes) + "]";
        }
        return String.valueOf(rawValue);
    }

    private String toHex(byte[] bytes) {
        StringBuilder sb = new StringBuilder(bytes.length * 3);
        for (byte b : bytes) {
            if (sb.length() > 0) {
                sb.append(' ');
            }
            sb.append(String.format("%02X", b & 0xFF));
        }
        return sb.toString();
    }

    private void append(String message) {
        Log.i(TAG, message);
        logView.append(message + "\n");
    }

    private void appendError(String message, Throwable t) {
        Log.e(TAG, message, t);
        logView.append(message + ": " + t.getClass().getSimpleName() + ": " + t.getMessage() + "\n");
    }

    private int dp(int value) {
        return (int) (value * getResources().getDisplayMetrics().density + 0.5f);
    }
}
