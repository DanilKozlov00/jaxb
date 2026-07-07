package com.lge.car;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.os.ShellCallback;
import android.os.ShellCommand;
import android.util.Log;
import com.lge.car.base.LgeCarPropertyAgent;
import com.lge.car.base.LgeCarPropertySpecBase;
import com.lge.car.base.LgeCarServiceBase;
import com.lge.car.base.LgeCarServiceHelper;
import com.lge.config.Features;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import lge.car.property.ILgeCarProperty;
import lge.car.property.ILgeCarPropertyEventListener;
import lge.car.property.LgeCarPropertyConfig;
import lge.car.property.LgeCarPropertyManager;
import lge.car.property.LgeCarPropertyValue;

/* JADX INFO: loaded from: classes.dex */
public class LgeCarPropertyService extends ILgeCarProperty.Stub implements LgeCarServiceBase {
    private final LgeCarPropertySpecBase mCarPropertySpec;
    private final Context mContext;
    private final LgeCarPropertyAgent mPropertyAgent;

    /* JADX WARN: Multi-variable type inference failed */
    public LgeCarPropertyService(Context context, LgeCarPropertyAgent propertyAgent, LgeCarPropertySpecBase spec) {
        this.mContext = context;
        this.mPropertyAgent = propertyAgent;
        this.mCarPropertySpec = spec;
        if ("Hyundai".equals(Features.LAMPAUTO_FEATURE_OEM)) {
            Bundle b = new Bundle();
            b.putBinder("binder", this);
            ContentResolver cr = context.getContentResolver();
            cr.call(Uri.parse("content://lge.hyundai.car.binder"), "set-internal", "property", b);
        }
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public void init() {
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public void release() {
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public void setHelper(LgeCarServiceHelper helper) {
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public String getManagerName() {
        return LgeCarPropertyManager.class.getName();
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public String getServiceName() {
        return "property";
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public String getServicePermission() {
        return null;
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public void dump(PrintWriter writer) {
        writer.println(LgeCarLog.TAG_PROPERTY);
        writer.println("*Properties Available");
        List<LgeCarPropertyConfig> props = this.mPropertyAgent.getPropertyList();
        for (LgeCarPropertyConfig p : props) {
            String readPermission = this.mCarPropertySpec.getReadPermission(p.getPropertyId());
            String writePermission = this.mCarPropertySpec.getWritePermission(p.getPropertyId());
            writer.println("    " + p.toString());
            writer.println("    Read Permission: " + readPermission + ", WritePermission: " + writePermission);
        }
    }

    public void registerListener(int propId, float rate, ILgeCarPropertyEventListener listener) {
        if (this.mCarPropertySpec == null) {
            throw new SecurityException("No specification is defined for OEM car properties");
        }
        if (!this.mCarPropertySpec.isSupportedProperty(propId)) {
            Log.e(LgeCarLog.TAG_PROPERTY, "Unsupported property");
            return;
        }
        String permission = this.mCarPropertySpec.getReadPermission(propId);
        ILgeCarImpl.assertPermission(this.mContext, permission);
        this.mPropertyAgent.registerListener(propId, rate, listener);
    }

    public void unregisterListener(int propId, ILgeCarPropertyEventListener listener) {
        if (this.mCarPropertySpec == null) {
            throw new SecurityException("No specification is defined for OEM car properties");
        }
        if (!this.mCarPropertySpec.isSupportedProperty(propId)) {
            Log.e(LgeCarLog.TAG_PROPERTY, "Unsupported property");
            return;
        }
        String permission = this.mCarPropertySpec.getReadPermission(propId);
        ILgeCarImpl.assertPermission(this.mContext, permission);
        this.mPropertyAgent.unregisterListener(propId, listener);
    }

    public void registerListenerArray(int[] propId, float rate, ILgeCarPropertyEventListener listener) {
        if (this.mCarPropertySpec == null) {
            throw new SecurityException("No specification is defined for OEM car properties");
        }
        for (int i = 0; i < propId.length; i++) {
            if (!this.mCarPropertySpec.isSupportedProperty(propId[i])) {
                Log.e(LgeCarLog.TAG_PROPERTY, "Unsupported property, prop id = " + propId[i]);
            } else {
                String permission = this.mCarPropertySpec.getReadPermission(propId[i]);
                ILgeCarImpl.assertPermission(this.mContext, permission);
                this.mPropertyAgent.registerListener(propId[i], rate, listener);
            }
        }
    }

    public void unregisterListenerArray(int[] propId, ILgeCarPropertyEventListener listener) {
        if (this.mCarPropertySpec == null) {
            throw new SecurityException("No specification is defined for OEM car properties");
        }
        for (int i = 0; i < propId.length; i++) {
            if (!this.mCarPropertySpec.isSupportedProperty(propId[i])) {
                Log.e(LgeCarLog.TAG_PROPERTY, "Unsupported property, prop id = " + propId[i]);
            } else {
                String permission = this.mCarPropertySpec.getReadPermission(propId[i]);
                ILgeCarImpl.assertPermission(this.mContext, permission);
                this.mPropertyAgent.unregisterListener(propId[i], listener);
            }
        }
    }

    public List<LgeCarPropertyConfig> getPropertyList() {
        if (this.mCarPropertySpec == null) {
            throw new SecurityException("No specification is defined for OEM car properties");
        }
        List<LgeCarPropertyConfig> props = this.mPropertyAgent.getPropertyList();
        List<LgeCarPropertyConfig> returnList = new ArrayList<>();
        for (LgeCarPropertyConfig c : props) {
            String permission = this.mCarPropertySpec.getReadPermission(c.getPropertyId());
            if (ILgeCarImpl.hasPermission(this.mContext, permission)) {
                returnList.add(c);
            }
        }
        return returnList;
    }

    public LgeCarPropertyValue getProperty(int propId, int zone) {
        if (this.mCarPropertySpec == null) {
            throw new SecurityException("No specification is defined for OEM car properties");
        }
        if (!this.mCarPropertySpec.isSupportedProperty(propId)) {
            Log.e(LgeCarLog.TAG_PROPERTY, "Unsupported property");
            return null;
        }
        String permission = this.mCarPropertySpec.getReadPermission(propId);
        ILgeCarImpl.assertPermission(this.mContext, permission);
        return this.mPropertyAgent.getProperty(propId, zone);
    }

    public void setProperty(LgeCarPropertyValue value) {
        if (this.mCarPropertySpec == null) {
            throw new SecurityException("No specification is defined for OEM car properties");
        }
        int propId = value.getPropertyId();
        if (!this.mCarPropertySpec.isSupportedProperty(propId)) {
            Log.e(LgeCarLog.TAG_PROPERTY, "Unsupported property");
            return;
        }
        String permission = this.mCarPropertySpec.getWritePermission(propId);
        ILgeCarImpl.assertPermission(this.mContext, permission);
        this.mPropertyAgent.setProperty(value);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.lge.car.base.LgeCarServiceBase
    public void lgeShellCommand(FileDescriptor in, FileDescriptor out, FileDescriptor err, String[] args, ShellCallback callback, ResultReceiver resultReceiver) {
        new LgeCarPropertyShellCommand().exec(this, in, out, err, args, callback, resultReceiver);
    }

    private class LgeCarPropertyShellCommand extends ShellCommand {
        private LgeCarPropertyShellCommand() {
        }

        public int onCommand(String cmd) {
            Log.d(LgeCarLog.TAG_SERVICE, "LgeCarPropertyShellCommand called= " + cmd);
            return -1;
        }

        public void onHelp() {
        }
    }
}
