package com.geely.car.extendedprofile;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.UserInfo;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.UserManager;
import android.util.Slog;
import com.geely.car.extendedprofile.GeelyCarExtendedProfileService;
import com.lge.car.base.LgeCarPropertyAgent;
import com.lge.car.base.LgeCarServiceBase;
import com.lge.car.base.LgeCarServiceHelper;
import java.io.PrintWriter;
import java.util.List;
import lge.car.property.ILgeCarPropertyEventListener;
import lge.car.property.LgeCarPropertyConfig;
import lge.car.property.LgeCarPropertyEvent;
import lge.car.property.LgeCarPropertyValue;
import vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyVehicleProperty;

/* JADX INFO: loaded from: classes.dex */
public class GeelyCarExtendedProfileService implements LgeCarServiceBase {
    public static final String ACTION_EXTENTEDPROFILE_CB_PSET_AUTLOGOUT = "geely.car.extendedprofile.action.CB_PSET_AUTLOGOUT";
    public static final String ACTION_EXTENTEDPROFILE_CB_PSET_CONNECTKEY = "geely.car.extendedprofile.action.CB_PSET_CONNECTKEY";
    public static final String ACTION_EXTENTEDPROFILE_CB_PSET_DELETEPROFILE = "geely.car.extendedprofile.action.CB_PSET_DELETEPROFILE";
    public static final String ACTION_EXTENTEDPROFILE_CB_PSET_FACTORYDEFAULT = "geely.car.extendedprofile.action.CB_PSET_FACTORYDEFAULT";
    public static final String ACTION_EXTENTEDPROFILE_CB_PSET_LCOKCODE = "geely.car.extendedprofile.action.CB_PSET_LCOKCODE";
    public static final String ACTION_EXTENTEDPROFILE_CB_PSET_LOGOUT = "geely.car.extendedprofile.action.CB_PSET_LOGOUT";
    public static final String ACTION_EXTENTEDPROFILE_CB_PSET_NAME = "geely.car.extendedprofile.action.CB_PSET_NAME";
    public static final String ACTION_EXTENTEDPROFILE_CB_PSET_NEWPROFILE = "geely.car.extendedprofile.action.CB_PSET_NEWPROFILE";
    public static final String ACTION_EXTENTEDPROFILE_CB_PSET_PROFILEFACTORYDEFAULT = "geely.car.extendedprofile.action.CB_PSET_PROFILEFACTORYDEFAULT";
    public static final String ACTION_EXTENTEDPROFILE_CB_PSET_REARRANGECONFORD = "geely.car.extendedprofile.action.CB_PSET_REARRANGECONFORD";
    public static final String ACTION_EXTENTEDPROFILE_CB_PSET_REQUESTACTIVEPROFILE = "geely.car.extendedprofile.action.CB_PSET_REQUESTACTIVEPROFILE";
    public static final String ACTION_EXTENTEDPROFILE_CB_PSET_SIMPLUNLOCKP = "geely.car.extendedprofile.action.CB_PSET_SIMPLUNLOCKP";
    public static final String ACTION_EXTENTEDPROFILE_PA_LS_LANGUAGESET = "geely.car.extendedprofile.action.PA_LS_LANGUAGESET";
    public static final String ACTION_EXTENTEDPROFILE_PA_PSET_ACTIVEPROFILE = "geely.car.extendedprofile.action.PA_PSET_ACTIVEPROFILE";
    public static final String ACTION_EXTENTEDPROFILE_PA_PSET_MAXNRPROFREACHED = "geely.car.extendedprofile.action.PA_PSET_MAXNRPROFREACHED";
    public static final String ACTION_EXTENTEDPROFILE_PA_PSET_NAMECURRENT = "geely.car.extendedprofile.action.PA_PSET_NAMECURRENT";
    public static final String ACTION_EXTENTEDPROFILE_PA_PSET_PCHANGEALLOWED = "geely.car.extendedprofile.action.PA_PSET_PCHANGEALLOWED";
    private static final boolean DEBUG = true;
    public static final String EXTENDEDPROFILE_SERVICE = "expendedprofile";
    private static final String TAG = "GeelyCarExtendedProfileService";
    int isMaxSupportedUsers;
    private final Context mContext;
    private BroadcastReceiver mGeelyCarProfileReceiver;
    private ExtendedProfileHandler mHandler;
    private LgeCarPropertyAgent mPropertyAgent;
    private List<LgeCarPropertyConfig> mPropertyList;
    private ILgeCarPropertyEventListener mPropertyListener;
    private BroadcastReceiver mUserChangedReceiver;
    private UserManager mUserManager;

    /* JADX INFO: renamed from: com.geely.car.extendedprofile.GeelyCarExtendedProfileService$1, reason: invalid class name */
    class AnonymousClass1 extends ILgeCarPropertyEventListener.Stub {
        AnonymousClass1() {
        }

        public void onEvent(LgeCarPropertyEvent event) {
            final int eventType = event.getEventType();
            final LgeCarPropertyValue prop = event.getLgeCarPropertyValue();
            GeelyCarExtendedProfileService.this.mHandler.post(new Runnable() { // from class: com.geely.car.extendedprofile.-$$Lambda$GeelyCarExtendedProfileService$1$5B_xVBH5v_oICs4API-Z85bzTIU
                @Override // java.lang.Runnable
                public final void run() {
                    GeelyCarExtendedProfileService.AnonymousClass1.lambda$onEvent$0(this.f$0, eventType, prop);
                }
            });
        }

        public static /* synthetic */ void lambda$onEvent$0(AnonymousClass1 anonymousClass1, int eventType, LgeCarPropertyValue prop) {
            if (eventType == 1) {
                String propId = prop == null ? "UNKNOWN" : String.valueOf(prop.getPropertyId());
                Slog.w(GeelyCarExtendedProfileService.TAG, "Property error: " + propId);
                return;
            }
            if (eventType == 0) {
                Slog.d(GeelyCarExtendedProfileService.TAG, "Listner PROPERTY_EVENT_PROPERTY_CHANGE");
                GeelyCarExtendedProfileService.this.handlePropertyChanged(prop);
            }
        }
    }

    public GeelyCarExtendedProfileService(Context context) {
        UserManager userManager = this.mUserManager;
        this.isMaxSupportedUsers = UserManager.getMaxSupportedUsers();
        this.mPropertyListener = new AnonymousClass1();
        this.mUserChangedReceiver = new BroadcastReceiver() { // from class: com.geely.car.extendedprofile.GeelyCarExtendedProfileService.2
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                int userId;
                Slog.d(GeelyCarExtendedProfileService.TAG, "mUserChangedReceiver onReceive Start");
                if (intent == null) {
                    return;
                }
                String action = intent.getAction();
                if (GeelyCarExtendedProfileService.this.isMaxSupportedUsers == 1) {
                    return;
                }
                if ("android.intent.action.USER_SWITCHED".equals(action)) {
                    List<UserInfo> list = GeelyCarExtendedProfileService.this.mUserManager.getUsers();
                    int userId2 = intent.getIntExtra("android.intent.extra.user_handle", -10000);
                    if (userId2 != -10000 && GeelyCarExtendedProfileService.this.mPropertyAgent != null) {
                        Slog.d(GeelyCarExtendedProfileService.TAG, action + " : " + userId2);
                        GeelyCarExtendedProfileService.this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.CB_PSET_RequestActiveProfile, 0, Integer.valueOf(userId2)));
                        for (UserInfo user : list) {
                            if (user.id == userId2) {
                                String userName = user.name;
                                Slog.d(GeelyCarExtendedProfileService.TAG, action + " : " + userName);
                                GeelyCarExtendedProfileService.this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.CB_PSET_Name, 0, userName));
                            }
                        }
                        return;
                    }
                    return;
                }
                if ("android.intent.action.USER_ADDED".equals(action)) {
                    int userId3 = intent.getIntExtra("android.intent.extra.user_handle", -10000);
                    if (userId3 != -10000 && GeelyCarExtendedProfileService.this.mPropertyAgent != null) {
                        Slog.d(GeelyCarExtendedProfileService.TAG, action + " : " + userId3);
                        GeelyCarExtendedProfileService.this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.CB_PSET_NewProfile, 0, Integer.valueOf(userId3)));
                        return;
                    }
                    return;
                }
                if ("android.intent.action.USER_REMOVED".equals(action) && (userId = intent.getIntExtra("android.intent.extra.user_handle", -10000)) != -10000 && GeelyCarExtendedProfileService.this.mPropertyAgent != null) {
                    Slog.d(GeelyCarExtendedProfileService.TAG, action + " : " + userId);
                    GeelyCarExtendedProfileService.this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.CB_PSET_DeleteProfile, 0, Integer.valueOf(userId)));
                }
            }
        };
        this.mGeelyCarProfileReceiver = new BroadcastReceiver() { // from class: com.geely.car.extendedprofile.GeelyCarExtendedProfileService.3
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                Slog.d(GeelyCarExtendedProfileService.TAG, "GeelyCarProfileReceiver onReceive Start ");
                if (intent == null) {
                    return;
                }
                int value = 0;
                String action = intent.getAction();
                if (GeelyCarExtendedProfileService.ACTION_EXTENTEDPROFILE_CB_PSET_REQUESTACTIVEPROFILE.equals(action)) {
                    value = intent.getExtras().getInt(GeelyCarExtendedProfileService.ACTION_EXTENTEDPROFILE_CB_PSET_REQUESTACTIVEPROFILE);
                    GeelyCarExtendedProfileService.this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.CB_PSET_RequestActiveProfile, 0, Integer.valueOf(value)));
                } else if (GeelyCarExtendedProfileService.ACTION_EXTENTEDPROFILE_CB_PSET_NEWPROFILE.equals(action)) {
                    value = intent.getExtras().getInt(GeelyCarExtendedProfileService.ACTION_EXTENTEDPROFILE_CB_PSET_NEWPROFILE);
                    GeelyCarExtendedProfileService.this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.CB_PSET_NewProfile, 0, Integer.valueOf(value)));
                } else if (GeelyCarExtendedProfileService.ACTION_EXTENTEDPROFILE_CB_PSET_DELETEPROFILE.equals(action)) {
                    value = intent.getExtras().getInt(GeelyCarExtendedProfileService.ACTION_EXTENTEDPROFILE_CB_PSET_DELETEPROFILE);
                    GeelyCarExtendedProfileService.this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.CB_PSET_DeleteProfile, 0, Integer.valueOf(value)));
                } else if (GeelyCarExtendedProfileService.ACTION_EXTENTEDPROFILE_CB_PSET_REARRANGECONFORD.equals(action)) {
                    value = intent.getExtras().getInt(GeelyCarExtendedProfileService.ACTION_EXTENTEDPROFILE_CB_PSET_REARRANGECONFORD);
                    GeelyCarExtendedProfileService.this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.CB_PSET_RearrangeConfOrd, 0, Integer.valueOf(value)));
                } else if (GeelyCarExtendedProfileService.ACTION_EXTENTEDPROFILE_CB_PSET_AUTLOGOUT.equals(action)) {
                    value = intent.getExtras().getInt(GeelyCarExtendedProfileService.ACTION_EXTENTEDPROFILE_CB_PSET_AUTLOGOUT);
                    GeelyCarExtendedProfileService.this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.CB_PSET_AutLogOut, 0, Integer.valueOf(value)));
                } else if (GeelyCarExtendedProfileService.ACTION_EXTENTEDPROFILE_CB_PSET_NAME.equals(action)) {
                    value = intent.getExtras().getInt(GeelyCarExtendedProfileService.ACTION_EXTENTEDPROFILE_CB_PSET_NAME);
                    GeelyCarExtendedProfileService.this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.CB_PSET_Name, 0, Integer.valueOf(value)));
                } else if (GeelyCarExtendedProfileService.ACTION_EXTENTEDPROFILE_CB_PSET_LCOKCODE.equals(action)) {
                    value = intent.getExtras().getInt(GeelyCarExtendedProfileService.ACTION_EXTENTEDPROFILE_CB_PSET_LCOKCODE);
                    GeelyCarExtendedProfileService.this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.CB_PSET_LockCode, 0, Integer.valueOf(value)));
                } else if (GeelyCarExtendedProfileService.ACTION_EXTENTEDPROFILE_CB_PSET_CONNECTKEY.equals(action)) {
                    value = intent.getExtras().getInt(GeelyCarExtendedProfileService.ACTION_EXTENTEDPROFILE_CB_PSET_CONNECTKEY);
                    GeelyCarExtendedProfileService.this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.CB_PSET_ConnectKey, 0, Integer.valueOf(value)));
                } else if (GeelyCarExtendedProfileService.ACTION_EXTENTEDPROFILE_CB_PSET_SIMPLUNLOCKP.equals(action)) {
                    value = intent.getExtras().getInt(GeelyCarExtendedProfileService.ACTION_EXTENTEDPROFILE_CB_PSET_SIMPLUNLOCKP);
                    GeelyCarExtendedProfileService.this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.CB_PSET_SimplUnlockP, 0, Integer.valueOf(value)));
                } else if (GeelyCarExtendedProfileService.ACTION_EXTENTEDPROFILE_CB_PSET_PROFILEFACTORYDEFAULT.equals(action)) {
                    value = intent.getExtras().getInt(GeelyCarExtendedProfileService.ACTION_EXTENTEDPROFILE_CB_PSET_PROFILEFACTORYDEFAULT);
                    GeelyCarExtendedProfileService.this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.CB_PSET_ProfileFactoryDefault, 0, Integer.valueOf(value)));
                } else if (GeelyCarExtendedProfileService.ACTION_EXTENTEDPROFILE_CB_PSET_FACTORYDEFAULT.equals(action)) {
                    value = intent.getExtras().getInt(GeelyCarExtendedProfileService.ACTION_EXTENTEDPROFILE_CB_PSET_FACTORYDEFAULT);
                    GeelyCarExtendedProfileService.this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.CB_PSET_FactoryDefault, 0, Integer.valueOf(value)));
                } else if (GeelyCarExtendedProfileService.ACTION_EXTENTEDPROFILE_CB_PSET_LOGOUT.equals(action)) {
                    value = intent.getExtras().getInt(GeelyCarExtendedProfileService.ACTION_EXTENTEDPROFILE_CB_PSET_LOGOUT);
                    GeelyCarExtendedProfileService.this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.CB_PSET_Logout, 0, Integer.valueOf(value)));
                }
                Slog.d(GeelyCarExtendedProfileService.TAG, action + " : " + value);
            }
        };
        Slog.d(TAG, "Called constructor");
        this.mContext = context;
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public void init() {
        Slog.d(TAG, "Called init");
        HandlerThread thread = new HandlerThread(TAG, 10);
        thread.start();
        this.mHandler = new ExtendedProfileHandler(thread.getLooper());
        this.mUserManager = (UserManager) this.mContext.getSystemService("user");
        IntentFilter userchangedintentfilter = new IntentFilter();
        userchangedintentfilter.addAction("android.intent.action.USER_SWITCHED");
        userchangedintentfilter.addAction("android.intent.action.USER_ADDED");
        userchangedintentfilter.addAction("android.intent.action.USER_REMOVED");
        new IntentFilter("android.intent.action.LOCALE_CHANGED");
        IntentFilter geelycarprofileintentfilter = new IntentFilter();
        geelycarprofileintentfilter.addAction(ACTION_EXTENTEDPROFILE_CB_PSET_REQUESTACTIVEPROFILE);
        geelycarprofileintentfilter.addAction(ACTION_EXTENTEDPROFILE_CB_PSET_NEWPROFILE);
        geelycarprofileintentfilter.addAction(ACTION_EXTENTEDPROFILE_CB_PSET_DELETEPROFILE);
        geelycarprofileintentfilter.addAction(ACTION_EXTENTEDPROFILE_CB_PSET_REARRANGECONFORD);
        geelycarprofileintentfilter.addAction(ACTION_EXTENTEDPROFILE_CB_PSET_AUTLOGOUT);
        geelycarprofileintentfilter.addAction(ACTION_EXTENTEDPROFILE_CB_PSET_NAME);
        geelycarprofileintentfilter.addAction(ACTION_EXTENTEDPROFILE_CB_PSET_LCOKCODE);
        geelycarprofileintentfilter.addAction(ACTION_EXTENTEDPROFILE_CB_PSET_CONNECTKEY);
        geelycarprofileintentfilter.addAction(ACTION_EXTENTEDPROFILE_CB_PSET_SIMPLUNLOCKP);
        geelycarprofileintentfilter.addAction(ACTION_EXTENTEDPROFILE_CB_PSET_PROFILEFACTORYDEFAULT);
        geelycarprofileintentfilter.addAction(ACTION_EXTENTEDPROFILE_CB_PSET_FACTORYDEFAULT);
        geelycarprofileintentfilter.addAction(ACTION_EXTENTEDPROFILE_CB_PSET_LOGOUT);
        Slog.d(TAG, "isMaxSupportedUsers : " + this.isMaxSupportedUsers);
        if (this.isMaxSupportedUsers != 1) {
            this.mContext.registerReceiver(this.mUserChangedReceiver, userchangedintentfilter);
        }
        this.mContext.registerReceiver(this.mGeelyCarProfileReceiver, geelycarprofileintentfilter);
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public void release() {
        Slog.d(TAG, "Called release");
        this.mPropertyAgent.unregisterListener(GeelyVehicleProperty.PA_PSET_PChangeAllowed, this.mPropertyListener);
        this.mPropertyAgent.unregisterListener(GeelyVehicleProperty.PA_PSET_MaxNrProfReached, this.mPropertyListener);
        this.mPropertyAgent.unregisterListener(GeelyVehicleProperty.PA_PSET_ActiveProfile, this.mPropertyListener);
        this.mPropertyAgent.unregisterListener(GeelyVehicleProperty.PA_PSET_NameCurrent, this.mPropertyListener);
        this.mPropertyAgent.unregisterListener(GeelyVehicleProperty.PA_LS_LanguageSet, this.mPropertyListener);
        this.mPropertyAgent.unregisterListener(GeelyVehicleProperty.CB_PSET_RequestActiveProfile, this.mPropertyListener);
        this.mPropertyAgent.unregisterListener(GeelyVehicleProperty.CB_PSET_NewProfile, this.mPropertyListener);
        this.mPropertyAgent.unregisterListener(GeelyVehicleProperty.CB_PSET_DeleteProfile, this.mPropertyListener);
        this.mPropertyAgent.unregisterListener(GeelyVehicleProperty.CB_PSET_RearrangeConfOrd, this.mPropertyListener);
        this.mPropertyAgent.unregisterListener(GeelyVehicleProperty.CB_PSET_AutLogOut, this.mPropertyListener);
        this.mPropertyAgent.unregisterListener(GeelyVehicleProperty.CB_PSET_Name, this.mPropertyListener);
        this.mPropertyAgent.unregisterListener(GeelyVehicleProperty.CB_PSET_LockCode, this.mPropertyListener);
        this.mPropertyAgent.unregisterListener(GeelyVehicleProperty.CB_PSET_ConnectKey, this.mPropertyListener);
        this.mPropertyAgent.unregisterListener(GeelyVehicleProperty.CB_PSET_SimplUnlockP, this.mPropertyListener);
        this.mPropertyAgent.unregisterListener(GeelyVehicleProperty.CB_PSET_ProfileFactoryDefault, this.mPropertyListener);
        this.mPropertyAgent.unregisterListener(GeelyVehicleProperty.CB_PSET_FactoryDefault, this.mPropertyListener);
        this.mPropertyAgent.unregisterListener(GeelyVehicleProperty.CB_PSET_Logout, this.mPropertyListener);
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public void setHelper(LgeCarServiceHelper helper) {
        Slog.d(TAG, "Called setHelper");
        this.mPropertyAgent = helper.getLgeCarPropertyAgent();
        this.mPropertyList = this.mPropertyAgent.getPropertyList();
        this.mPropertyAgent.registerListener(GeelyVehicleProperty.PA_PSET_PChangeAllowed, 0.0f, this.mPropertyListener);
        Slog.d(TAG, "mPropertyAgent.registerListener: GeelyVehicleProperty.PA_PSET_PChangeAllowed = " + this.mPropertyListener);
        this.mPropertyAgent.registerListener(GeelyVehicleProperty.PA_PSET_MaxNrProfReached, 0.0f, this.mPropertyListener);
        Slog.d(TAG, "mPropertyAgent.registerListener: GeelyVehicleProperty.PA_PSET_MaxNrProfReached = " + this.mPropertyListener);
        this.mPropertyAgent.registerListener(GeelyVehicleProperty.PA_PSET_ActiveProfile, 0.0f, this.mPropertyListener);
        Slog.d(TAG, "mPropertyAgent.registerListener: GeelyVehicleProperty.PA_PSET_ActiveProfile = " + this.mPropertyListener);
        this.mPropertyAgent.registerListener(GeelyVehicleProperty.PA_PSET_NameCurrent, 0.0f, this.mPropertyListener);
        Slog.d(TAG, "mPropertyAgent.registerListener: GeelyVehicleProperty.PA_PSET_NameCurrent = " + this.mPropertyListener);
        this.mPropertyAgent.registerListener(GeelyVehicleProperty.PA_LS_LanguageSet, 0.0f, this.mPropertyListener);
        Slog.d(TAG, "mPropertyAgent.registerListener: GeelyVehicleProperty.PA_LS_LanguageSet = " + this.mPropertyListener);
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public String getServiceName() {
        return EXTENDEDPROFILE_SERVICE;
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public String getServicePermission() {
        return null;
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public void dump(PrintWriter writer) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handlePropertyChanged(LgeCarPropertyValue prop) {
        int propId = prop.getPropertyId();
        Slog.d(TAG, "propId = " + propId);
        if (propId == 557847393) {
            Slog.d(TAG, "propId is  GeelyVehicleProperty.PA_LS_LanguageSet");
            broadcastLanguageSetIntent((byte[]) prop.getValue());
            return;
        }
        if (propId != 560993093) {
            switch (propId) {
                case GeelyVehicleProperty.PA_PSET_PChangeAllowed /* 560993072 */:
                    Slog.d(TAG, "propId is  GeelyVehicleProperty.PA_PSET_PChangeAllowed");
                    broadcastPChangeAllowedIntent((byte[]) prop.getValue());
                    break;
                case GeelyVehicleProperty.PA_PSET_MaxNrProfReached /* 560993073 */:
                    Slog.d(TAG, "propId is  GeelyVehicleProperty.PA_PSET_MaxNrProfReached");
                    broadcastMaxNrProfReachedIntent((byte[]) prop.getValue());
                    break;
                case GeelyVehicleProperty.PA_PSET_ActiveProfile /* 560993074 */:
                    Slog.d(TAG, "propId is  GeelyVehicleProperty.PA_PSET_ActiveProfile");
                    broadcastActiveProfileIntent((byte[]) prop.getValue());
                    break;
                default:
                    Slog.w(TAG, "Unknown property changed: " + propId);
                    break;
            }
            return;
        }
        Slog.d(TAG, "propId is  GeelyVehicleProperty.PA_PSET_NameCurrent");
        broadcastNameCurrentIntent((byte[]) prop.getValue());
    }

    private void broadcastPChangeAllowedIntent(byte[] ids) {
        Intent intent = new Intent(ACTION_EXTENTEDPROFILE_PA_PSET_PCHANGEALLOWED);
        intent.addFlags(16777248);
        intent.putExtra("PA_PSET_PChangeAllowed", ids);
        Slog.d(TAG, "broadcastPChangeAllowedIntent PA_PSET_PChangeAllowed : " + ids);
        this.mContext.sendBroadcast(intent);
    }

    private void broadcastMaxNrProfReachedIntent(byte[] ids) {
        Intent intent = new Intent(ACTION_EXTENTEDPROFILE_PA_PSET_MAXNRPROFREACHED);
        intent.addFlags(16777248);
        intent.putExtra("PA_PSET_MaxNrProfReached", ids);
        Slog.d(TAG, "broadcastMaxNrProfReachedIntent PA_PSET_MaxNrProfReached : " + ids);
        this.mContext.sendBroadcast(intent);
    }

    private void broadcastActiveProfileIntent(byte[] ids) {
        Intent intent = new Intent(ACTION_EXTENTEDPROFILE_PA_PSET_ACTIVEPROFILE);
        intent.addFlags(16777248);
        intent.putExtra("PA_PSET_ActiveProfile", ids);
        Slog.d(TAG, "broadcastActiveProfileIntent PA_PSET_ActiveProfile : " + ids);
        this.mContext.sendBroadcast(intent);
    }

    private void broadcastNameCurrentIntent(byte[] ids) {
        Intent intent = new Intent(ACTION_EXTENTEDPROFILE_PA_PSET_NAMECURRENT);
        intent.addFlags(16777248);
        intent.putExtra("PA_PSET_NameCurrent", ids);
        Slog.d(TAG, "broadcastNameCurrentIntent PA_PSET_NameCurrent : " + ids);
        this.mContext.sendBroadcast(intent);
    }

    private void broadcastLanguageSetIntent(byte[] ids) {
        Intent intent = new Intent(ACTION_EXTENTEDPROFILE_PA_LS_LANGUAGESET);
        intent.addFlags(16777248);
        intent.putExtra("PA_LS_LanguageSet", ids);
        Slog.d(TAG, "broadcastLanguageSetIntent PA_LS_LanguageSet : " + ids);
        this.mContext.sendBroadcast(intent);
    }

    private final class ExtendedProfileHandler extends Handler {
        public ExtendedProfileHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            Slog.w(GeelyCarExtendedProfileService.TAG, "Not in use, yet");
        }
    }
}
