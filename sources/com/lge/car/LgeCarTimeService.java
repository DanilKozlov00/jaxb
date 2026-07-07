package com.lge.car;

import android.app.AlarmManager;
import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.database.ContentObserver;
import android.location.GnssStatus;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.SystemClock;
import android.os.SystemProperties;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import com.android.internal.annotations.GuardedBy;
import com.geely.car.factory.DefLib;
import com.lge.car.base.LgeCarPropertyAgent;
import com.lge.car.base.LgeCarServiceBase;
import com.lge.car.base.LgeCarServiceHelper;
import com.lge.config.Features;
import com.lge.location.LgeLocationManager;
import com.lge.location.LocListener;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import lge.car.property.ILgeCarPropertyEventListener;
import lge.car.property.LgeCarPropertyEvent;
import lge.car.property.LgeCarPropertyValue;
import lge.car.time.ILgeCarTime;
import lge.car.time.ITimeEventListener;
import lge.car.time.LgeCarTimeManager;
import lge.car.time.TimeEvent;
import vendor.lge.hardware.automotive.vehicle.common.V2_0.LgeVehicleProperty;

/* JADX INFO: loaded from: classes.dex */
public class LgeCarTimeService extends ILgeCarTime.Stub implements LgeCarServiceBase {
    private static final String CONFIG_INIT_ALL = "com.lge.ivi.config.INIT_ALL";
    private static final int INFO_COUNTRY = 557888007;
    private static final String PROP_ENABLE_GPS = "persist.lge.enable_gps";
    private static final String PROP_TIME_FORMAT = "persist.lge.time_format";
    private AlarmManager mAlarmManager;
    private final LgeCarTimeConfigLoader mConfigLoader;
    private final Context mContext;
    private LgeLocationManager mLgeLocationManager;
    private LocationManager mLocationManager;
    private final LgeCarPropertyAgent mPropertyAgent;
    private SettingsObserver mSettingsObserver;
    private final SharedPreferences mSp;
    private final int TIME_SYNC_INTERVAL = 900000;
    private final long TIME_MAX_SEC = 2145916790000L;
    private final long TIME_MIN_SEC = 1325376000000L;
    private final long TIME_PI_SEC = 1560988800000L;
    private final String PREF_NAME = "lge.car.time_preferences";
    private final int FROM_APP = 1;
    private final int FROM_MICOM = 2;
    private final int[] RESET_TIME = {2012, 1, 1, 0, 0};
    private Integer[] MICOM_DATE = {2011, 1, 1};
    private Integer[] MICOM_TIME = {0, 0, 0};
    private int mTimeSource = 0;
    private boolean mTimeAvailable = false;
    private boolean mGpsTimeEnabled = true;
    private boolean mFirstFixed = false;
    private long mGpsTime = 0;
    private long mNtpTime = 0;
    private long mLastGpsElapsedTime = 0;
    private long mLastNtpElapsedTime = 0;
    private boolean mGpsTimeSync = false;
    private int mDateFormat = 0;
    private int mTimeFormat = 0;
    private long mGpsTimeDiff = 0;
    private int mFixType = 0;
    private boolean mNtpFirstFixed = false;
    private Integer[] mDate = null;
    private Integer[] mTime = null;
    private String mDefaultTimeZone = null;
    private String mSetTimeZone = null;
    private String mUserTimeZone = null;
    private String mNaviTimeZone = null;
    private boolean mDSTEnable = false;
    private boolean mIsTime2038op = false;
    private final Object mLock = new Object();

    @GuardedBy("mPendingLock")
    private final Object mPendingLock = new Object();

    @GuardedBy("mLock")
    private final Map<IBinder, TimeDeathRecipient> mDeathRecipientMap = new ConcurrentHashMap();

    @GuardedBy("mLock")
    private final Map<IBinder, ITimeEventListener> mListenersMap = new ConcurrentHashMap();
    private final Handler mHandlerExtClockN2038of = new Handler(Looper.getMainLooper()) { // from class: com.lge.car.LgeCarTimeService.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            Calendar cal = Calendar.getInstance();
            TimeZone tz = cal.getTimeZone();
            long gmtmsec = cal.getTimeInMillis() + ((long) tz.getRawOffset());
            if (gmtmsec >= 2145916790000L) {
                Log.d(LgeCarLog.TAG_TIME, "Time Overflow!!!");
                LgeCarTimeService.this.mIsTime2038op = false;
                LgeCarTimeService.this.updateTimeSetting(false, 0);
                LgeCarTimeService.this.setTime(LgeCarTimeService.this.RESET_TIME[0], LgeCarTimeService.this.RESET_TIME[1], LgeCarTimeService.this.RESET_TIME[2], LgeCarTimeService.this.RESET_TIME[3], LgeCarTimeService.this.RESET_TIME[4]);
            }
            LgeCarTimeService.this.mHandlerExtClockN2038of.sendEmptyMessageDelayed(0, 1000L);
        }
    };
    private final BroadcastReceiver mReceiver = new BroadcastReceiver() { // from class: com.lge.car.LgeCarTimeService.2
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (LgeCarTimeService.CONFIG_INIT_ALL.equals(action)) {
                Log.d(LgeCarLog.TAG_TIME, "initialize time setting!");
                LgeCarTimeService.this.setTimeFormat(2);
                LgeCarTimeService.this.enableGpsTime(true);
            }
        }
    };
    private final LocListener mFixListener = new LocListener(1) { // from class: com.lge.car.LgeCarTimeService.3
        public void onFixTypeChanged(int fixType) {
            LgeCarTimeService.this.mFixType = fixType;
            boolean checkAuto = Settings.Global.getInt(LgeCarTimeService.this.mContext.getContentResolver(), "auto_time", 0) == 1;
            Log.d(LgeCarLog.TAG_TIME, "fix type changed : " + LgeCarTimeService.this.mFixType + "checkAuto:" + checkAuto);
            if (!checkAuto || LgeCarTimeService.this.mGpsTimeSync) {
                return;
            }
            if (fixType == 2 || fixType == 3 || fixType == 4) {
                LgeCarTimeService.this.mGpsTime = LgeCarTimeService.this.mLgeLocationManager.getGnssTime();
                Log.d(LgeCarLog.TAG_TIME, "First Fix!!!! mGpsTime : " + LgeCarTimeService.this.mGpsTime);
                LgeCarTimeService.this.mFirstFixed = true;
                LgeCarTimeService.this.setGpsTime(LgeCarTimeService.this.mGpsTime);
            }
        }
    };
    private final ILgeCarPropertyEventListener mPropertyEventListener = new ILgeCarPropertyEventListener.Stub() { // from class: com.lge.car.LgeCarTimeService.4
        public void onEvent(LgeCarPropertyEvent event) {
            if (!"Hyundai".equals(Features.LAMPAUTO_FEATURE_OEM)) {
                Log.d(LgeCarLog.TAG_TIME, "onEvent : " + event);
            }
            switch (event.getEventType()) {
                case 0:
                    LgeCarPropertyValue value = event.getLgeCarPropertyValue();
                    int propertyId = value.getPropertyId();
                    if (propertyId == 557863940) {
                        if (LgeCarTimeService.this.getTimeFormat() != ((Integer) value.getValue()).intValue()) {
                            LgeCarTimeService.this.setTimeFormat(((Integer) value.getValue()).intValue(), 2);
                            return;
                        }
                        return;
                    } else {
                        if (propertyId != 557863942) {
                            if ((propertyId == 557929472 || propertyId == 557929474) && !"Hyundai".equals(Features.LAMPAUTO_FEATURE_OEM)) {
                                LgeCarTimeService.this.castingToIntegerValue((Object[]) value.getValue(), value.getPropertyId());
                                LgeCarTimeService.this.setMicomClockTime();
                                return;
                            }
                            return;
                        }
                        if (LgeCarTimeService.this.getDateFormat() != ((Integer) value.getValue()).intValue()) {
                            LgeCarTimeService.this.setDateFormat(((Integer) value.getValue()).intValue(), 2);
                            return;
                        }
                        return;
                    }
                case 1:
                    Log.d(LgeCarLog.TAG_TIME, "onErrorEvent" + event);
                    return;
                default:
                    throw new IllegalArgumentException();
            }
        }
    };
    private final LocationListener mLocationListener = new LocationListener() { // from class: com.lge.car.LgeCarTimeService.5
        @Override // android.location.LocationListener
        public void onLocationChanged(Location location) {
            LgeCarTimeService.this.mGpsTime = location.getTime();
            LgeCarTimeService.this.mLastGpsElapsedTime = SystemClock.elapsedRealtimeNanos() / 1000000;
        }

        @Override // android.location.LocationListener
        public void onProviderDisabled(String provider) {
        }

        @Override // android.location.LocationListener
        public void onProviderEnabled(String provider) {
        }

        @Override // android.location.LocationListener
        public void onStatusChanged(String provider, int status, Bundle extras) {
        }
    };
    private final GnssStatus.Callback mGpsStatusCallback = new GnssStatus.Callback() { // from class: com.lge.car.LgeCarTimeService.6
        @Override // android.location.GnssStatus.Callback
        public void onStarted() {
        }

        @Override // android.location.GnssStatus.Callback
        public void onStopped() {
        }

        @Override // android.location.GnssStatus.Callback
        public void onSatelliteStatusChanged(GnssStatus status) {
        }

        @Override // android.location.GnssStatus.Callback
        public void onFirstFix(int ttffMillis) {
            boolean checkAuto = Settings.Global.getInt(LgeCarTimeService.this.mContext.getContentResolver(), "auto_time", 0) == 1;
            if (!"Hyundai".equals(Features.LAMPAUTO_FEATURE_OEM) && checkAuto) {
                Log.d(LgeCarLog.TAG_TIME, "onFirstFix: " + ttffMillis + "auto_time:" + checkAuto);
                if (ttffMillis != 0) {
                    LgeCarTimeService.this.mFirstFixed = true;
                }
            }
        }
    };
    private HashMap<Integer, String> TimeZoneMap = new HashMap<Integer, String>() { // from class: com.lge.car.LgeCarTimeService.7
        {
            put(0, "Asia/Seoul");
            put(16, "Asia/Kolkata");
            put(17, "Africa/Johannesburg");
        }
    };

    public static class COUNTRY {
        public static final int AUSTRIA = 12;
        public static final int BRAZIL = 10;
        public static final int CANADA = 6;
        public static final int CHILLE = 33;
        public static final int CHINA = 2;
        public static final int CRIMEA = 13;
        public static final int EUROPE = 5;
        public static final int GENERAL = 3;
        public static final int INDIA = 16;
        public static final int IRAN = 35;
        public static final int JAPAN = 11;
        public static final int KOREA = 0;
        public static final int MEXICO = 32;
        public static final int MIDDLE_EAST = 4;
        public static final int PERU = 34;
        public static final int PORTUGAL = 15;
        public static final int RUSSIA = 7;
        public static final int SINGAPORE = 36;
        public static final int SOUTH_AFRICA = 17;
        public static final int TURKEY = 8;
        public static final int USA = 1;
        public static final int VIETNAM = 37;
    }

    private class SettingsObserver extends ContentObserver {
        SettingsObserver(Handler handler) {
            super(handler);
        }

        void observe(Context context) {
            ContentResolver resolver = context.getContentResolver();
            resolver.registerContentObserver(Settings.Global.getUriFor("auto_time"), false, this);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean selfChange) {
            boolean checkAuto = Settings.Global.getInt(LgeCarTimeService.this.mContext.getContentResolver(), "auto_time", 0) == 1;
            Log.d(LgeCarLog.TAG_TIME, "[SettingsObserver]:onChange +checkAuto:" + checkAuto);
            if (!"Hyundai".equals(Features.LAMPAUTO_FEATURE_OEM) && checkAuto) {
                LgeCarTimeService.this.enableGpsTime(true);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LgeCarTimeService(Context context, LgeCarPropertyAgent propertyAgent) {
        Log.d(LgeCarLog.TAG_TIME, "LgeCarTimeService start");
        this.mContext = context;
        this.mPropertyAgent = propertyAgent;
        this.mSp = this.mContext.createDeviceProtectedStorageContext().getSharedPreferences("lge.car.time_preferences", 0);
        Context context2 = this.mContext;
        Context context3 = this.mContext;
        this.mLocationManager = (LocationManager) context2.getSystemService("location");
        Context context4 = this.mContext;
        Context context5 = this.mContext;
        this.mAlarmManager = (AlarmManager) context4.getSystemService("alarm");
        this.mConfigLoader = new LgeCarTimeConfigLoader(this.mContext, R.xml.lge_car_time_config);
        this.mLgeLocationManager = LgeLocationManager.getInstance();
        this.mSettingsObserver = new SettingsObserver(new Handler());
        this.mSettingsObserver.observe(this.mContext);
        if ("Hyundai".equals(Features.LAMPAUTO_FEATURE_OEM)) {
            Bundle b = new Bundle();
            b.putBinder("binder", this);
            ContentResolver cr = context.getContentResolver();
            cr.call(Uri.parse("content://lge.hyundai.car.binder"), "set-internal", "time", b);
        }
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public void init() {
        if ("Hyundai".equals(Features.LAMPAUTO_FEATURE_OEM)) {
            Settings.Global.putInt(this.mContext.getContentResolver(), "auto_time", 0);
            Settings.Global.putInt(this.mContext.getContentResolver(), "auto_time_zone", 0);
            this.mLocationManager.requestLocationUpdates("gps", 1000L, 0.0f, this.mLocationListener);
            this.mLocationManager.registerGnssStatusCallback(this.mGpsStatusCallback);
            this.mDefaultTimeZone = setDefaultTimeZoneByCountry();
        } else {
            this.mDefaultTimeZone = this.mConfigLoader.getDefaultTimeZone();
        }
        this.mAlarmManager.setTimeZone(this.mDefaultTimeZone);
        this.mLgeLocationManager.regiLocListener(this.mFixListener);
        loadValuesFromPreferences();
        initTimeSetting();
        this.mHandlerExtClockN2038of.sendEmptyMessageDelayed(0, 100L);
        Iterator<Integer> it = getTimeProperties().iterator();
        while (it.hasNext()) {
            int propId = it.next().intValue();
            this.mPropertyAgent.registerListener(propId, 0.0f, this.mPropertyEventListener);
        }
        Log.d(LgeCarLog.TAG_TIME, "LgeCarTimeService init complete");
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public void release() {
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public void setHelper(LgeCarServiceHelper helper) {
        if ("Hyundai".equals(Features.LAMPAUTO_FEATURE_OEM)) {
            IntentFilter filter = new IntentFilter(CONFIG_INIT_ALL);
            this.mContext.registerReceiver(this.mReceiver, filter);
        }
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public String getManagerName() {
        return LgeCarTimeManager.class.getName();
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public String getServiceName() {
        return "time";
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public String getServicePermission() {
        return null;
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public void dump(PrintWriter writer) {
    }

    public void enableGpsTime(boolean enable) {
        Log.d(LgeCarLog.TAG_TIME, "[enableGpsTime] enable : " + enable);
        this.mGpsTimeEnabled = enable;
        if ("Hyundai".equals(Features.LAMPAUTO_FEATURE_OEM)) {
            SystemProperties.set(PROP_ENABLE_GPS, String.valueOf(this.mGpsTimeEnabled));
        }
        SharedPreferences.Editor editor = this.mSp.edit();
        editor.putBoolean("GpsTimeEnabled", this.mGpsTimeEnabled);
        editor.apply();
        if (enable) {
            if (this.mFixType == 0 && !this.mGpsTimeSync && this.mNtpTime != 0) {
                setTimeDiff(0L);
                long ntpMillis = (SystemClock.elapsedRealtimeNanos() / 1000000) - this.mLastNtpElapsedTime;
                setNtpTime(this.mNtpTime + ntpMillis);
            } else {
                long millis = (SystemClock.elapsedRealtimeNanos() / 1000000) - this.mLastGpsElapsedTime;
                setGpsTime(this.mGpsTime + millis);
            }
        }
    }

    public void setTime(int year, int month, int day, int hour, int minute) {
        int i;
        long prevUserDiff = 0;
        Calendar c = Calendar.getInstance();
        long prevTime = SystemClock.currentTimeMicro();
        c.set(year, month - 1, day, hour, minute, 0);
        long when = c.getTimeInMillis();
        SystemClock.setCurrentTimeMillis(when);
        long prevTime2 = prevTime / 1000;
        Log.d(LgeCarLog.TAG_TIME, "[setDateTime] prev : " + prevTime2);
        long diff = when - prevTime2;
        if (!this.mGpsTimeEnabled || this.mIsTime2038op) {
            prevUserDiff = this.mGpsTimeDiff;
        }
        Log.d(LgeCarLog.TAG_TIME, "diff : " + diff + ", prevUserDiff : " + prevUserDiff + ", mGpsTimeDiff : " + this.mGpsTimeDiff);
        if (!this.mTimeAvailable) {
            setTimeDiff(0L);
        } else {
            setTimeDiff(diff + prevUserDiff);
        }
        Log.d(LgeCarLog.TAG_TIME, "[setDateTime] date: " + year + "/" + month + "/" + day + " time: " + hour + ":" + minute + ":0 diff:" + diff);
        Intent intent = new Intent("android.intent.action.TIME_SET");
        this.mContext.sendBroadcast(intent);
        if ("Hyundai".equals(Features.LAMPAUTO_FEATURE_OEM)) {
            if (!this.mTimeAvailable) {
                i = 1;
                updateTimeSetting(true, 1);
            } else {
                i = 1;
            }
            Integer[] micom_date = new Integer[3];
            micom_date[0] = Integer.valueOf(c.get(i));
            micom_date[i] = Integer.valueOf(c.get(2) + 1);
            micom_date[2] = Integer.valueOf(c.get(5));
            Integer[] micom_time = {Integer.valueOf(c.get(11)), Integer.valueOf(c.get(12)), Integer.valueOf(c.get(13))};
            sendTimeToMicom(micom_date, micom_time);
        }
        if ("Hyundai".equals(Features.LAMPAUTO_FEATURE_OEM)) {
            return;
        }
        List<LgeCarPropertyValue> props = new ArrayList<>();
        props.add(new LgeCarPropertyValue(LgeVehicleProperty.CLOCK_SET_DATE, 0, new Integer[]{Integer.valueOf(year), Integer.valueOf(month), Integer.valueOf(day)}));
        props.add(new LgeCarPropertyValue(LgeVehicleProperty.CLOCK_SET_TIME, 0, new Integer[]{Integer.valueOf(hour), Integer.valueOf(minute), 0}));
        props.add(new LgeCarPropertyValue(LgeVehicleProperty.CLOCK_DATA_OPTION, 0, 3));
        setTimeProperties(props);
    }

    private void setTime(int year, int month, int day, int hour, int minute, int second) {
        Calendar c = Calendar.getInstance();
        c.set(year, month - 1, day, hour, minute, second);
        long when = c.getTimeInMillis();
        SystemClock.setCurrentTimeMillis(when);
        setTimeDiff(0L);
        Log.d(LgeCarLog.TAG_TIME, "[setDateTime From RTC] date: " + year + "/" + month + "/" + day + " time: " + hour + ":" + minute + ":" + second);
        updateTimeSetting(true, 1);
        Intent intent = new Intent("android.intent.action.TIME_SET");
        this.mContext.sendBroadcast(intent);
    }

    public void setNtpTime(long millis) {
        if (!this.mNtpFirstFixed) {
            this.mNtpTime = millis;
            this.mLastNtpElapsedTime = SystemClock.elapsedRealtimeNanos() / 1000000;
            this.mNtpFirstFixed = true;
        }
        if (this.mTimeSource == 3) {
            Log.d(LgeCarLog.TAG_TIME, "[setNtpTime] already fixed by gps. So, don't set ntp time : " + millis);
            return;
        }
        if (millis >= 1325376000000L && millis <= 2145916790000L) {
            if (this.mGpsTimeEnabled) {
                Log.d(LgeCarLog.TAG_TIME, "[setNtpTime] set time by ntp : " + millis);
                this.mAlarmManager.setTime(millis);
                updateTimeSetting(true, 2);
                Intent i = new Intent("android.intent.action.TIME_SET");
                this.mContext.sendBroadcast(i);
                Calendar c = Calendar.getInstance();
                Integer[] date = {Integer.valueOf(c.get(1)), Integer.valueOf(c.get(2) + 1), Integer.valueOf(c.get(5))};
                Integer[] time = {Integer.valueOf(c.get(11)), Integer.valueOf(c.get(12)), Integer.valueOf(c.get(13))};
                Log.d(LgeCarLog.TAG_TIME, "[setNtpTime] date: " + date[0] + "/" + date[1] + "/" + date[2] + " time: " + time[0] + ":" + time[1] + ":" + time[2]);
                sendTimeToMicom(date, time);
                return;
            }
            long prevTime = SystemClock.currentTimeMicro();
            long diff = millis - (prevTime / 1000);
            setTimeDiff(diff);
            this.mTimeSource = 2;
            Log.d(LgeCarLog.TAG_TIME, "[setNtpTime] GPSTIME uncheck, don't set ntp time. Instead, set Time Diff : " + diff);
        }
    }

    public void setDateFormat(int format) {
        setDateFormat(format, 1);
    }

    public void setTimeFormat(int format) {
        setTimeFormat(format, 1);
    }

    public void setTimeZone(String tz, int setby) {
        if (TextUtils.isEmpty(tz)) {
            Log.d(LgeCarLog.TAG_TIME, "input TimeZone is null, default set TimeZone");
            return;
        }
        this.mAlarmManager.setTimeZone(tz);
        TimeZone timezone = TimeZone.getTimeZone(tz);
        if (setby == 1) {
            String id = timezone.getID();
            this.mUserTimeZone = id;
            this.mSetTimeZone = id;
        } else if (setby == 2) {
            String id2 = timezone.getID();
            this.mNaviTimeZone = id2;
            this.mSetTimeZone = id2;
        }
    }

    public boolean isGpsTimeEnable() {
        return this.mGpsTimeEnabled;
    }

    public boolean isGpsTimeSync() {
        return this.mGpsTimeSync;
    }

    public boolean isTimeAvailable() {
        return this.mTimeAvailable;
    }

    public boolean isDaylightTime() {
        Calendar cal = Calendar.getInstance();
        TimeZone tz = cal.getTimeZone();
        boolean isDst = tz.useDaylightTime();
        Log.d(LgeCarLog.TAG_TIME, "TimeZone : " + tz.getID() + " isDst : " + isDst);
        return isDst;
    }

    public boolean isTime2038op() {
        return this.mIsTime2038op;
    }

    public int getDateFormat() {
        return this.mDateFormat;
    }

    public int getTimeFormat() {
        return this.mTimeFormat;
    }

    public int getTimeSource() {
        return this.mTimeSource;
    }

    public String getTimeZone() {
        return this.mSetTimeZone;
    }

    public String getNaviTimeZone() {
        return this.mNaviTimeZone;
    }

    public String getUserTimeZone() {
        return this.mUserTimeZone;
    }

    public boolean getRtcTimePI(int msec) {
        boolean ret = false;
        int cnt = 0;
        long[] rtcTime = new long[2];
        if (msec > 4000) {
            msec = 4000;
        }
        if (getTimeFromMicom() == -1) {
            Log.e(LgeCarLog.TAG_TIME, "[getRtcTimePI] property service is null!");
            return false;
        }
        do {
            rtcTime[0] = getTimeFromMicom();
            try {
                Thread.sleep(msec);
            } catch (InterruptedException e) {
                Log.e(LgeCarLog.TAG_TIME, "[getRtcTimePI] sleep fail");
            }
            rtcTime[1] = getTimeFromMicom();
            if (rtcTime[1] - rtcTime[0] <= msec + 1000) {
                ret = true;
            }
            Log.d(LgeCarLog.TAG_TIME, "[getRtcTimePI] cnt : " + cnt + ", 1st time : " + rtcTime[0] + ", 2nd time : " + rtcTime[1] + ", interval : " + msec + "diff : " + (rtcTime[1] - rtcTime[0]));
            cnt++;
            if (cnt >= 3) {
                break;
            }
        } while (!ret);
        if (ret) {
            Log.e(LgeCarLog.TAG_TIME, "[getRtcTimePI] result true");
        } else {
            Log.e(LgeCarLog.TAG_TIME, "[getRtcTimePI] result false");
        }
        return ret;
    }

    public void registerListener(ITimeEventListener listener) {
        if (listener == null) {
            Log.e(LgeCarLog.TAG_TIME, "registerListener: Listener is null.");
            throw new IllegalArgumentException("listener cannot be null.");
        }
        IBinder listenerBinder = listener.asBinder();
        synchronized (this.mLock) {
            if (this.mListenersMap.containsKey(listenerBinder)) {
                Log.e(LgeCarLog.TAG_TIME, "registerListener: Listener is already registered.");
                return;
            }
            TimeDeathRecipient deathRecipient = new TimeDeathRecipient(listenerBinder);
            try {
                listenerBinder.linkToDeath(deathRecipient, 0);
                this.mDeathRecipientMap.put(listenerBinder, deathRecipient);
                this.mListenersMap.put(listenerBinder, listener);
            } catch (RemoteException e) {
                Log.e(LgeCarLog.TAG_TIME, "Failed to link death for recipient. " + e);
                throw new IllegalStateException();
            }
        }
    }

    public void unregisterListener(ITimeEventListener listener) {
        if (listener == null) {
            Log.e(LgeCarLog.TAG_TIME, "unregisterListener: Listener is null.");
            throw new IllegalArgumentException("Listener is null");
        }
        IBinder listenerBinder = listener.asBinder();
        synchronized (this.mLock) {
            if (!this.mListenersMap.containsKey(listenerBinder)) {
                Log.e(LgeCarLog.TAG_TIME, "unregisterListener: Listener was not previously registered.");
            }
            unregisterListenerLocked(listenerBinder);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void unregisterListenerLocked(IBinder listenerBinder) {
        boolean found = this.mListenersMap.remove(listenerBinder) != null;
        if (found) {
            this.mDeathRecipientMap.get(listenerBinder).release();
            this.mDeathRecipientMap.remove(listenerBinder);
        }
    }

    private class TimeDeathRecipient implements IBinder.DeathRecipient {
        private IBinder mListenerBinder;

        TimeDeathRecipient(IBinder listenerBinder) {
            this.mListenerBinder = listenerBinder;
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            Log.d(LgeCarLog.TAG_TIME, "binderDied " + this.mListenerBinder);
            LgeCarTimeService.this.unregisterListenerLocked(this.mListenerBinder);
        }

        void release() {
            this.mListenerBinder.unlinkToDeath(this, 0);
        }
    }

    public long getUtcTime(int timesource) {
        long result = 0;
        if (!this.mTimeAvailable) {
            result = 0;
        }
        if (timesource == 0) {
            result = (SystemClock.currentTimeMicro() / 1000) - this.mGpsTimeDiff;
            if (!"Hyundai".equals(Features.LAMPAUTO_FEATURE_OEM)) {
                Log.d(LgeCarLog.TAG_TIME, "[getUtcTime] - no source: " + result);
            }
        } else if (timesource == 1) {
            result = 0;
            if (!"Hyundai".equals(Features.LAMPAUTO_FEATURE_OEM)) {
                Log.d(LgeCarLog.TAG_TIME, "[getUtcTime] - MiCOM RTC: 0");
            }
        } else if (timesource == 2) {
            result = 0;
            if (!"Hyundai".equals(Features.LAMPAUTO_FEATURE_OEM)) {
                Log.d(LgeCarLog.TAG_TIME, "[getUtcTime] - NTP: 0");
            }
        } else if (timesource == 3) {
            result = this.mLgeLocationManager.getGnssTime();
            if (!"Hyundai".equals(Features.LAMPAUTO_FEATURE_OEM)) {
                Log.d(LgeCarLog.TAG_TIME, "[getUtcTime] - GPS: " + result);
            }
        }
        return result;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setGpsTime(long millis) {
        int fixState = this.mLgeLocationManager.getState(1);
        if (!this.mFirstFixed && fixState == 0) {
            Log.d(LgeCarLog.TAG_TIME, "[setGpsTime] gps fix not yet, don't set gps time. First Fix : " + this.mFirstFixed + ", Fix Type : " + fixState);
            return;
        }
        this.mGpsTimeSync = true;
        if (this.mGpsTimeEnabled) {
            Log.d(LgeCarLog.TAG_TIME, "[setGpsTime] GPSTIME check, set gps time!");
            this.mAlarmManager.setTime(millis);
            updateTimeSetting(true, 3);
            setTimeDiff(0L);
            Calendar c = Calendar.getInstance();
            Integer[] date = {Integer.valueOf(c.get(1)), Integer.valueOf(c.get(2) + 1), Integer.valueOf(c.get(5))};
            Integer[] time = {Integer.valueOf(c.get(11)), Integer.valueOf(c.get(12)), Integer.valueOf(c.get(13))};
            Log.d(LgeCarLog.TAG_TIME, "[setGpsTime] date: " + date[0] + "/" + date[1] + "/" + date[2] + " time: " + time[0] + ":" + time[1] + ":" + time[2]);
            sendTimeToMicom(date, time);
        } else {
            long prevTime = SystemClock.currentTimeMicro();
            long diff = millis - (prevTime / 1000);
            setTimeDiff(diff);
            this.mTimeSource = 3;
            Log.d(LgeCarLog.TAG_TIME, "[setGpsTime] GPSTIME uncheck, don't set gps time. Instead, set Time Diff : " + diff);
        }
        if (!"Hyundai".equals(Features.LAMPAUTO_FEATURE_OEM)) {
            updateTimeSetting(true, 3);
            Calendar c2 = Calendar.getInstance();
            Integer[] date2 = {Integer.valueOf(c2.get(1)), Integer.valueOf(c2.get(2) + 1), Integer.valueOf(c2.get(5))};
            Integer[] time2 = {Integer.valueOf(c2.get(11)), Integer.valueOf(c2.get(12)), Integer.valueOf(c2.get(13))};
            Log.d(LgeCarLog.TAG_TIME, "[setGpsTime] date: " + date2[0] + "/" + date2[1] + "/" + date2[2] + " time: " + time2[0] + ":" + time2[1] + ":" + time2[2]);
            List<LgeCarPropertyValue> props = new ArrayList<>();
            props.add(new LgeCarPropertyValue(LgeVehicleProperty.CLOCK_SET_DATE, 0, date2));
            props.add(new LgeCarPropertyValue(LgeVehicleProperty.CLOCK_SET_TIME, 0, time2));
            props.add(new LgeCarPropertyValue(LgeVehicleProperty.CLOCK_DATA_OPTION, 0, 3));
            setTimeProperties(props);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMicomClockTime() {
        if (this.mDate != null && this.mTime != null) {
            Calendar c = Calendar.getInstance();
            c.set(this.mDate[0].intValue(), this.mDate[1].intValue(), this.mDate[2].intValue(), this.mTime[0].intValue(), this.mTime[1].intValue(), this.mTime[2].intValue());
            long millis = c.getTimeInMillis();
            long diff = Math.abs(millis - System.currentTimeMillis());
            Log.d(LgeCarLog.TAG_TIME, "[setMicomClockTime]diff bet cem and systme time=" + diff);
            Log.d(LgeCarLog.TAG_TIME, "[setMicomClockTime] date: " + this.mDate[0] + "/" + this.mDate[1] + "/" + this.mDate[2] + " time: " + this.mTime[0] + ":" + this.mTime[1] + ":" + this.mTime[2]);
            if (diff >= 1000) {
                SystemClock.setCurrentTimeMillis(millis);
            }
            this.mTimeAvailable = true;
            this.mTimeSource = 1;
            sendTimeEvent(new TimeEvent(2, Boolean.valueOf(this.mTimeAvailable)));
            sendTimeEvent(new TimeEvent(1, Integer.valueOf(this.mTimeSource)));
            this.mDate = null;
            this.mTime = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDateFormat(int format, int from) {
        Settings.System.putString(this.mContext.getContentResolver(), "date_format", format == 1 ? "yyyy/mm/dd" : "dd/mm/yy");
        this.mDateFormat = format;
        SharedPreferences.Editor editor = this.mSp.edit();
        editor.putInt("DateFormat", this.mDateFormat);
        editor.apply();
        Log.d(LgeCarLog.TAG_TIME, "Get DateFormat: " + this.mSp.getInt("DateFormat", -1));
        if (from == 1) {
            List<LgeCarPropertyValue> props = new ArrayList<>();
            props.add(new LgeCarPropertyValue(LgeVehicleProperty.CLOCK_SET_DATE_FORMAT, 0, Integer.valueOf(format)));
            setTimeProperties(props);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTimeFormat(int format, int from) {
        if (!"Hyundai".equals(Features.LAMPAUTO_FEATURE_OEM)) {
            Settings.System.putString(this.mContext.getContentResolver(), "time_12_24", format == 1 ? "24" : "12");
        }
        this.mTimeFormat = format;
        sendTimeEvent(new TimeEvent(3, Integer.valueOf(this.mTimeFormat)));
        SharedPreferences.Editor editor = this.mSp.edit();
        editor.putInt("TimeFormat", this.mTimeFormat == 1 ? 1 : 2);
        editor.apply();
        if (!"Hyundai".equals(Features.LAMPAUTO_FEATURE_OEM)) {
            Log.d(LgeCarLog.TAG_TIME, "Get TimeFormat: " + this.mSp.getInt("TimeFormat", -1));
        } else {
            SystemProperties.set(PROP_TIME_FORMAT, String.valueOf(this.mTimeFormat));
            String formatStr = SystemProperties.get(PROP_TIME_FORMAT, DefLib.FM_RADIO_MODE);
            int formatResult = Integer.parseInt(formatStr);
            Log.d(LgeCarLog.TAG_TIME, "set timeformat : " + formatResult);
        }
        Intent i = new Intent("android.intent.action.TIME_SET");
        this.mContext.sendBroadcast(i);
        if (from == 1 && !"Hyundai".equals(Features.LAMPAUTO_FEATURE_OEM)) {
            int timeFormat = format != 1 ? 2 : 1;
            List<LgeCarPropertyValue> props = new ArrayList<>();
            props.add(new LgeCarPropertyValue(LgeVehicleProperty.CLOCK_SET_TIME_FORMAT, 0, Integer.valueOf(timeFormat)));
            setTimeProperties(props);
        }
    }

    private void setTimeDiff(long diff) {
        SharedPreferences.Editor editor = this.mSp.edit();
        this.mGpsTimeDiff = diff;
        editor.putLong("GpsTimeDiff", this.mGpsTimeDiff);
        editor.apply();
        Log.d(LgeCarLog.TAG_TIME, "set TimeOffsetFromSP : " + this.mSp.getLong("GpsTimeDiff", -1L));
    }

    private void sendTimeEvent(TimeEvent event) {
        ITimeEventListener[] listeners = getListeners();
        for (ITimeEventListener listener : listeners) {
            try {
                listener.onEvent(event);
            } catch (RemoteException ex) {
                Log.e(LgeCarLog.TAG_TIME, "onEvent calling failed : " + ex);
            }
        }
    }

    private void sendTimeToMicom(Integer[] date, Integer[] time) {
        Log.d(LgeCarLog.TAG_TIME, "[sendTimeToMicom] date: " + date[0] + "/" + date[1] + "/" + date[2] + " time: " + time[0] + ":" + time[1] + ":" + time[2]);
        List<LgeCarPropertyValue> props = new ArrayList<>();
        props.add(new LgeCarPropertyValue(LgeVehicleProperty.CLOCK_SET_DATE, 0, date));
        props.add(new LgeCarPropertyValue(LgeVehicleProperty.CLOCK_SET_TIME, 0, time));
        setTimeProperties(props);
    }

    private long getTimeFromMicom() {
        if (this.mPropertyAgent != null) {
            LgeCarPropertyValue micomDate = this.mPropertyAgent.getProperty(LgeVehicleProperty.CLOCK_GET_DATE, 0);
            castingToIntegerValueForMicom((Object[]) micomDate.getValue(), micomDate.getPropertyId());
            LgeCarPropertyValue micomTime = this.mPropertyAgent.getProperty(LgeVehicleProperty.CLOCK_GET_TIME, 0);
            castingToIntegerValueForMicom((Object[]) micomTime.getValue(), micomTime.getPropertyId());
            Log.d(LgeCarLog.TAG_TIME, "[getTimeFromMicom] date: " + (this.MICOM_DATE[0].intValue() + 1900) + "/" + this.MICOM_DATE[1] + "/" + this.MICOM_DATE[2] + " time: " + this.MICOM_TIME[0] + ":" + this.MICOM_TIME[1] + ":" + this.MICOM_TIME[2]);
            Calendar c = Calendar.getInstance();
            c.set(this.MICOM_DATE[0].intValue() + 1900, this.MICOM_DATE[1].intValue() + (-1), this.MICOM_DATE[2].intValue(), this.MICOM_TIME[0].intValue(), this.MICOM_TIME[1].intValue(), this.MICOM_TIME[2].intValue());
            long when = c.getTimeInMillis();
            StringBuilder sb = new StringBuilder();
            sb.append("[getTimeFromMicom] micom time : ");
            sb.append(when);
            Log.d(LgeCarLog.TAG_TIME, sb.toString());
            return when;
        }
        Log.e(LgeCarLog.TAG_TIME, "[getTimeFromMicom] Property Agent is NULL!!!");
        return -1L;
    }

    private void initTimeSetting() {
        long micomTime = getTimeFromMicom();
        if (micomTime >= 1325376000000L) {
            Log.d(LgeCarLog.TAG_TIME, "[initTimeSetting] set Micom Time : " + micomTime);
            setTime(this.MICOM_DATE[0].intValue() + 1900, this.MICOM_DATE[1].intValue(), this.MICOM_DATE[2].intValue(), this.MICOM_TIME[0].intValue(), this.MICOM_TIME[1].intValue(), this.MICOM_TIME[2].intValue());
        } else {
            Log.e(LgeCarLog.TAG_TIME, "[initTimeSetting] lost RTC Time! : " + micomTime);
            updateTimeSetting(false, 0);
            setTimeDiff(0L);
            SystemClock.setCurrentTimeMillis(1560988800000L);
        }
        boolean checkAuto = Settings.Global.getInt(this.mContext.getContentResolver(), "auto_time", 0) == 1;
        if (this.mGpsTimeEnabled && checkAuto) {
            this.mFixType = this.mLgeLocationManager.getState(1);
            if (this.mFixType == 2 || this.mFixType == 3 || this.mFixType == 4) {
                Log.d(LgeCarLog.TAG_TIME, "[initTimeSetting] gps already fix!!");
                this.mGpsTime = this.mLgeLocationManager.getGnssTime();
                setGpsTime(this.mGpsTime);
            }
        }
        Log.d(LgeCarLog.TAG_TIME, "[initTimeSetting] check fix type : " + this.mFixType + "checkAuto:" + checkAuto);
    }

    private ITimeEventListener[] getListeners() {
        ITimeEventListener[] iTimeEventListenerArr;
        synchronized (this.mLock) {
            int size = this.mListenersMap.values().size();
            iTimeEventListenerArr = (ITimeEventListener[]) this.mListenersMap.values().toArray(new ITimeEventListener[size]);
        }
        return iTimeEventListenerArr;
    }

    private List<Integer> getTimeProperties() {
        List<Integer> props = new ArrayList<>();
        props.add(Integer.valueOf(LgeVehicleProperty.CLOCK_GET_DATE));
        props.add(Integer.valueOf(LgeVehicleProperty.CLOCK_GET_TIME));
        if (!"Hyundai".equals(Features.LAMPAUTO_FEATURE_OEM)) {
            props.add(Integer.valueOf(LgeVehicleProperty.CLOCK_GET_DATE_FORMAT));
            props.add(Integer.valueOf(LgeVehicleProperty.CLOCK_GET_TIME_FORMAT));
            props.add(Integer.valueOf(LgeVehicleProperty.CLOCK_GET_ADJUSTMENT));
        }
        return props;
    }

    private void setTimeProperties(List<LgeCarPropertyValue> props) {
        Log.d(LgeCarLog.TAG_TIME, "setTimeProperties : " + props);
        if (this.mPropertyAgent != null) {
            synchronized (this.mPendingLock) {
                for (LgeCarPropertyValue prop : props) {
                    this.mPropertyAgent.setProperty(prop);
                }
            }
            return;
        }
        Log.e(LgeCarLog.TAG_TIME, "setTimeProperties Error!, PropertyAgent is null!");
    }

    private void loadValuesFromPreferences() {
        if ("Hyundai".equals(Features.LAMPAUTO_FEATURE_OEM)) {
            String enable = SystemProperties.get(PROP_ENABLE_GPS, "");
            if (enable.equals("false")) {
                this.mGpsTimeEnabled = false;
            } else {
                this.mGpsTimeEnabled = true;
            }
            String format = SystemProperties.get(PROP_TIME_FORMAT, "2");
            Log.d(LgeCarLog.TAG_TIME, "[loadValuesFromPreferences_Property] enable : " + enable + ", format : " + format);
            this.mTimeFormat = Integer.parseInt(format);
            this.mGpsTimeDiff = this.mSp.getLong("GpsTimeDiff", 0L);
            this.mDateFormat = this.mSp.getInt("DateFormat", -1);
        } else {
            this.mGpsTimeEnabled = this.mSp.getBoolean("GpsTimeEnabled", true);
            this.mDateFormat = this.mSp.getInt("DateFormat", -1);
            this.mTimeFormat = this.mSp.getInt("TimeFormat", 2);
            this.mGpsTimeDiff = this.mSp.getLong("GpsTimeDiff", 0L);
        }
        Log.d(LgeCarLog.TAG_TIME, "[loadValuesFromPreferences] mGpsTimeEnabled : " + this.mGpsTimeEnabled + ", mDateFormat : " + this.mDateFormat + ", mTimeFormat : " + this.mTimeFormat + ", mGpsTimeDiff : " + this.mGpsTimeDiff);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void castingToIntegerValue(Object[] obj, int propId) {
        Integer[] values = new Integer[3];
        for (int i = 0; i < obj.length; i++) {
            values[i] = (Integer) obj[i];
        }
        if (propId == 557929472) {
            this.mDate = values;
        } else if (propId == 557929474) {
            this.mTime = values;
        }
    }

    private void castingToIntegerValueForMicom(Object[] obj, int propId) {
        Integer[] values = new Integer[3];
        for (int i = 0; i < obj.length; i++) {
            values[i] = (Integer) obj[i];
        }
        if (propId == 557929472) {
            this.MICOM_DATE = values;
        } else if (propId == 557929474) {
            this.MICOM_TIME = values;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateTimeSetting(boolean timeAvailable, int timeSource) {
        Log.d(LgeCarLog.TAG_TIME, "[updateTimeSetting] TimeAvailable : " + timeAvailable + ", Timesource : " + timeSource);
        this.mTimeSource = timeSource;
        this.mTimeAvailable = timeAvailable;
        sendTimeEvent(new TimeEvent(2, Boolean.valueOf(timeAvailable)));
        sendTimeEvent(new TimeEvent(1, Integer.valueOf(timeSource)));
    }

    private String setDefaultTimeZoneByCountry() {
        int countryCode = ((Integer) this.mPropertyAgent.getProperty(INFO_COUNTRY, 0).getValue()).intValue();
        String tz = this.TimeZoneMap.get(Integer.valueOf(countryCode));
        Log.d(LgeCarLog.TAG_TIME, "[setDefaultTimeZoneByCountry] country code : " + countryCode + ", TimeZone : " + tz);
        return tz;
    }
}
