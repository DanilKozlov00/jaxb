package com.geely.car.wifi.did;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Handler;
import android.util.Slog;
import com.lge.car.base.LgeCarPropertyAgent;
import com.lge.config.Features;
import java.net.InetAddress;
import java.net.UnknownHostException;
import lge.car.property.LgeCarPropertyValue;
import vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyVehicleProperty;

/* JADX INFO: loaded from: classes.dex */
public class ConnmanDidController {
    private static final String LGE_TARGET_CN = Features.LAMPAUTO_FEATURE_RAWNET_CN;
    private static final String LGE_TARGET_EU = Features.LAMPAUTO_FEATURE_RAWNET_EU;
    private static final String TAG = "ConnmanDidController";
    private String RESOLUTION_ADDRESS;
    private ConnectivityManager mConnectivityManager;
    private final Context mContext;
    private Handler mHandler;
    private InetAddress mIn;
    private LgeCarPropertyAgent mPropertyAgent;
    private int NumOfSuccessfulConnection_T_SIM = 0;
    private int NumOfFailedConnection_T_SIM = 0;
    private boolean isReady = false;

    private void init() {
        this.mConnectivityManager = (ConnectivityManager) this.mContext.getSystemService("connectivity");
        if (LGE_TARGET_CN.equals("true")) {
            this.RESOLUTION_ADDRESS = "www.baidu.com";
        } else {
            this.RESOLUTION_ADDRESS = "www.google.com";
        }
        Slog.d(TAG, "Target resolution address : " + this.RESOLUTION_ADDRESS);
        LgeCarPropertyValue prop_Conn_Cnt_T_SIM = this.mPropertyAgent.getProperty(GeelyVehicleProperty.DID_WIFI_Conn_Cnt_T_SIM_Initial_Value, 0);
        this.NumOfSuccessfulConnection_T_SIM = ((Integer) prop_Conn_Cnt_T_SIM.getValue()).intValue();
        Slog.d(TAG, "read value of DID_WIFI_Conn_Cnt_T_SIM_Initial_Value: " + prop_Conn_Cnt_T_SIM.getValue() + " NumOfSuccessfulConnection T_SIM : " + this.NumOfSuccessfulConnection_T_SIM);
        LgeCarPropertyValue prop_Conn_Fail_Cnt_T_SIM = this.mPropertyAgent.getProperty(GeelyVehicleProperty.DID_WIFI_Conn_Fail_Cnt_T_SIM_Initial_Value, 0);
        this.NumOfFailedConnection_T_SIM = ((Integer) prop_Conn_Fail_Cnt_T_SIM.getValue()).intValue();
        Slog.d(TAG, "read value of DID_WIFI_Conn_Fail_Cnt_T_SIM_Initial_Value: " + prop_Conn_Fail_Cnt_T_SIM.getValue() + " NumOfFailedConnection WLAN_STA : " + this.NumOfFailedConnection_T_SIM);
        this.isReady = true;
    }

    private void checkDNSresolution() throws UnknownHostException {
        InetAddress[] addrs = new InetAddress[0];
        Slog.d(TAG, "Target resolution address : " + this.RESOLUTION_ADDRESS);
        try {
            addrs = InetAddress.getAllByName(this.RESOLUTION_ADDRESS);
        } catch (UnknownHostException e) {
            Slog.d(TAG, "DNS resolution failed");
        }
        if (this.isReady) {
            if (addrs.length != 0) {
                this.NumOfSuccessfulConnection_T_SIM++;
                this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.DID_CONN_Source_Availability_T_SIM, 0, 1));
            } else {
                this.NumOfFailedConnection_T_SIM++;
                this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.DID_CONN_Source_Availability_T_SIM, 0, 0));
            }
        } else {
            Slog.d(TAG, "Connection count initalization is not ready");
        }
        this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.DID_WIFI_Conn_Cnt, 0, Integer.valueOf(this.NumOfSuccessfulConnection_T_SIM)));
        this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.DID_WIFI_Conn_Fail_Cnt, 0, Integer.valueOf(this.NumOfFailedConnection_T_SIM)));
    }

    public ConnmanDidController(Context context, LgeCarPropertyAgent propertyAgent, Handler handler) {
        this.mContext = context;
        this.mPropertyAgent = propertyAgent;
        this.mHandler = handler;
        init();
    }

    public void handleConnectivityAction(NetworkInfo ni) throws UnknownHostException {
        Slog.d(TAG, "isConnected state : " + ni.isConnected());
        Slog.d(TAG, "Changed Network getType : " + ni.getType());
        if (ni.getType() == 1) {
            if (ni.isConnected()) {
                Slog.d(TAG, "CONNECTIVITY_ACTION: WLAN STA is used as an internet source ");
                Slog.d(TAG, "WIFI, getDetailedState : " + ni.getDetailedState());
                this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.DID_CONN_Source_Select_WLAN_STA, 0, 1));
                this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.DID_CONN_Source_Select_T_SIM, 0, 0));
                this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.DID_WIFI_WLAN_STA_Internet_Gateway, 0, 1));
                this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.DID_CONN_Source_Availability_T_SIM, 0, 0));
                return;
            }
            ni.getDetailedState();
            NetworkInfo.DetailedState detailedState = NetworkInfo.DetailedState.DISCONNECTED;
            return;
        }
        if (ni.getType() == 9 || ni.getType() == 0) {
            if (ni.isConnected()) {
                Slog.d(TAG, "CONNECTIVITY_ACTION: TEM is used as an internet source ");
                Slog.d(TAG, "TEM, getDetailedState : " + ni.getDetailedState());
                this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.DID_CONN_Source_Select_WLAN_STA, 0, 0));
                this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.DID_CONN_Source_Select_T_SIM, 0, 1));
                this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.DID_CONN_Connection_Status, 0, 1));
                this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.DID_WIFI_Conn_Src, 0, 4));
                this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.DID_WIFI_WLAN_STA_Internet_Gateway, 0, 2));
                checkDNSresolution();
                return;
            }
            if (ni.getDetailedState() == NetworkInfo.DetailedState.DISCONNECTED) {
                Slog.d(TAG, "Switched TEM off, getDetailedState : " + ni.getDetailedState());
                this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.DID_CONN_Connection_Status, 0, 0));
                this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.DID_CONN_Source_Availability_T_SIM, 0, 0));
                this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.DID_CONN_Source_Select_T_SIM, 0, 0));
                if (this.mConnectivityManager.getActiveNetworkInfo() == null) {
                    Slog.d(TAG, "current Internet source is none");
                    this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.DID_WIFI_WLAN_STA_Internet_Gateway, 0, 0));
                }
            }
        }
    }
}
