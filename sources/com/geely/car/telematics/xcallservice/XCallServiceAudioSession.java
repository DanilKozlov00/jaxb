package com.geely.car.telematics.xcallservice;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Process;
import android.os.StrictMode;
import android.os.SystemProperties;
import android.util.Log;
import com.geely.car.telematics.xcallservice.rtp.RtpFactory;
import com.geely.car.telematics.xcallservice.rtp.RtpSession;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.UnknownHostException;
import telematics.net.rtp.AudioCodec;
import telematics.net.rtp.AudioGroup;
import telematics.net.rtp.AudioStream;

/* JADX INFO: loaded from: classes.dex */
public class XCallServiceAudioSession {
    private static final int AUDIO_CODE_PCMA = 8;
    private static final int AUDIO_SAMPLE_RATE = 8000;
    private static final String CALL_STATUS_CONNECTED = "Connected";
    private static final String CALL_STATUS_CONNECTING = "Connecting";
    private static final String CALL_STATUS_DISCONNECTED = "Disconnected";
    private static final String CALL_STATUS_INCOMMING = "Incoming";
    private static final String CALL_STATUS_INITIALIZINNG = "Initializing";
    private static final String CALL_STATUS_STANDBY = "StandBy";
    private static final String CALL_STATUS_TEMCONNECTIONLOST = "TemConnectionLostDuringCall";
    private static final String CALL_STATUS_UNKNOWN = "Unknown";
    private static final int DESTINATION_IHU = 1000;
    private static final int DESTINATION_TEM = 2000;
    private static final String DEVICE_CX11 = "cx11";
    private static final String IHU_IP_ADDRESS = "198.18.50.1";
    private static final int IHU_PORT = 50010;
    private static final String MODE_BICALL_START = "AudioControlMode=01122001";
    private static final String MODE_BICALL_STOP = "AudioControlMode=01122000";
    private static final String MODE_ECALL_START = "AudioControlMode=01122301";
    private static final String MODE_ECALL_STOP = "AudioControlMode=01122300";
    private static final String TAG = "[TEMsvc]XCallServiceAudioSession";
    private static final String TEM_IP_ADDRESS = "198.18.50.97";
    private static final int TEM_PORT = 50012;
    private static final int XCALL_ID_BCALL = 2;
    private static final int XCALL_ID_ECALL = 1;
    private static final int XCALL_ID_ICALL = 3;
    private static final int XCALL_ID_MAX = 5;
    private static final int XCALL_ID_SDNCALL = 4;
    private AudioAttributes mAudioAttributes;
    private AudioFocusRequest mAudioFocusRequest;
    private AudioGroup mAudioGroup;
    private AudioManager mAudioManager;
    private AudioStream mAudioStream;
    private final CarXCallService mCarXCallService;
    private DatagramSocket mConnectedSocket;
    private Context mContext;
    private DatagramSocket mReceivedSocket;
    private RtpSession mRtpSession;
    private int mCurrentCallType = 5;
    private String mCurrentCallStatus = CALL_STATUS_UNKNOWN;
    private XCALL_AUDIO_FOCUS_STATUS mFocusStatus = XCALL_AUDIO_FOCUS_STATUS.NONE;
    private XCALL_AUDIO_CALL_MODE mAudioCallMode = XCALL_AUDIO_CALL_MODE.NONE;
    private XCALL_RTP_MODE mRTPMode = XCALL_RTP_MODE.NONE;

    enum XCALL_AUDIO_CALL_MODE {
        NONE,
        BICALL,
        ECALL
    }

    enum XCALL_AUDIO_FOCUS_STATUS {
        NONE,
        BICALL,
        ECALL
    }

    enum XCALL_RTP_MODE {
        NONE,
        BICALL,
        ECALL
    }

    public XCallServiceAudioSession(Context context, CarXCallService carXCallService) {
        this.mContext = context;
        this.mAudioManager = (AudioManager) this.mContext.getSystemService("audio");
        this.mCarXCallService = carXCallService;
    }

    public void controlXcallAudio(int calltype, String callStatus) {
        Log.d(TAG, "controlXcallAudio() - calltype : " + calltype + " callStatus : " + callStatus);
        this.mCurrentCallType = calltype;
        this.mCurrentCallStatus = callStatus;
        if (isActivateXCall(callStatus)) {
            requestAudioFocus(calltype);
            sendXCallModeToMicom(calltype);
            startRTP();
        } else if (isDisconnectedCall(callStatus)) {
            stopRTP();
            stopXCallModeToMicom(calltype);
            abandonXCallAudioFocus();
        }
    }

    private int abandonXCallAudioFocus() {
        this.mFocusStatus = XCALL_AUDIO_FOCUS_STATUS.NONE;
        if (this.mAudioFocusRequest == null) {
            return 0;
        }
        int abandonRequest = this.mAudioManager.abandonAudioFocusRequest(this.mAudioFocusRequest);
        Log.d(TAG, "abandonXCallAudioFocus() - abandonRequest : " + abandonRequest);
        return abandonRequest;
    }

    private int requestECallAudioFocus() {
        if (this.mFocusStatus != XCALL_AUDIO_FOCUS_STATUS.ECALL) {
            this.mFocusStatus = XCALL_AUDIO_FOCUS_STATUS.ECALL;
            this.mAudioAttributes = new AudioAttributes.Builder().setUsage(17).setContentType(27).build();
            this.mAudioFocusRequest = new AudioFocusRequest.Builder(1).setAudioAttributes(this.mAudioAttributes).setOnAudioFocusChangeListener(new AudioManager.OnAudioFocusChangeListener() { // from class: com.geely.car.telematics.xcallservice.XCallServiceAudioSession.1
                @Override // android.media.AudioManager.OnAudioFocusChangeListener
                public void onAudioFocusChange(int focusChange) {
                    Log.d(XCallServiceAudioSession.TAG, "<< onAudioFocusChangeListener focuschange " + focusChange);
                }
            }).build();
            int focusRequest = this.mAudioManager.requestAudioFocus(this.mAudioFocusRequest);
            Log.d(TAG, "requestECallAudioFocus() - focusRequest : " + focusRequest);
            return focusRequest;
        }
        Log.e(TAG, "requestECallAudioFocus() - Already request audio focus");
        return -1;
    }

    private int requestBICallAudioFocus() {
        if (this.mFocusStatus != XCALL_AUDIO_FOCUS_STATUS.BICALL) {
            this.mFocusStatus = XCALL_AUDIO_FOCUS_STATUS.BICALL;
            this.mAudioAttributes = new AudioAttributes.Builder().setUsage(18).setContentType(25).build();
            this.mAudioFocusRequest = new AudioFocusRequest.Builder(1).setAudioAttributes(this.mAudioAttributes).setOnAudioFocusChangeListener(new AudioManager.OnAudioFocusChangeListener() { // from class: com.geely.car.telematics.xcallservice.XCallServiceAudioSession.2
                @Override // android.media.AudioManager.OnAudioFocusChangeListener
                public void onAudioFocusChange(int focusChange) {
                    Log.d(XCallServiceAudioSession.TAG, "<< onAudioFocusChangeListener(BI) focuschange " + focusChange);
                }
            }).build();
            int focusRequest = this.mAudioManager.requestAudioFocus(this.mAudioFocusRequest);
            Log.d(TAG, "requestBICallAudioFocus() - focusRequest : " + focusRequest);
            return focusRequest;
        }
        Log.e(TAG, "requestBICallAudioFocus() - Already request audio focus");
        return -1;
    }

    private void requestAudioFocus(int calltype) {
        Log.d(TAG, "requestAudioFocus() - calltype : " + calltype + " current status : " + this.mFocusStatus.ordinal());
        initAudioFocus(calltype);
        if (calltype == 1 || calltype == 4) {
            requestECallAudioFocus();
        } else if (calltype == 2 || calltype == 3) {
            requestBICallAudioFocus();
        }
    }

    private void startAudioRTPSession(final int calltype) {
        Log.i(TAG, "startAudioRTPSession() - started rtp stream ? " + this.mRTPMode.ordinal());
        if (isStartRtpStream(calltype)) {
            setRtpMode(calltype);
            this.mAudioManager.setParameters("xcall_enable=true");
            Thread startCallThread = new Thread(new Runnable() { // from class: com.geely.car.telematics.xcallservice.XCallServiceAudioSession.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Process.setThreadPriority(-19);
                        XCallServiceAudioSession.this.mRtpSession = RtpFactory.createAudioSession(8);
                        XCallServiceAudioSession.this.mRtpSession.setDestination(XCallServiceAudioSession.DESTINATION_TEM);
                        XCallServiceAudioSession.this.mRtpSession.setCallType(calltype);
                        XCallServiceAudioSession.this.mRtpSession.setAudioSessionId(XCallServiceAudioSession.this.mAudioManager.generateAudioSessionId());
                        if (1000 == XCallServiceAudioSession.this.mRtpSession.getDestination()) {
                            XCallServiceAudioSession.this.mRtpSession.setRemoteAddr(InetAddress.getByName(XCallServiceAudioSession.IHU_IP_ADDRESS));
                            XCallServiceAudioSession.this.mRtpSession.setRemotePort(XCallServiceAudioSession.IHU_PORT);
                        } else {
                            XCallServiceAudioSession.this.mRtpSession.setRemoteAddr(InetAddress.getByName(XCallServiceAudioSession.TEM_IP_ADDRESS));
                            XCallServiceAudioSession.this.mRtpSession.setRemotePort(XCallServiceAudioSession.TEM_PORT);
                        }
                        if (1000 == XCallServiceAudioSession.this.mRtpSession.getDestination()) {
                            XCallServiceAudioSession.this.mConnectedSocket = new DatagramSocket(XCallServiceAudioSession.TEM_PORT);
                        } else {
                            XCallServiceAudioSession.this.mConnectedSocket = new DatagramSocket(XCallServiceAudioSession.IHU_PORT);
                        }
                        XCallServiceAudioSession.this.mRtpSession.start(XCallServiceAudioSession.AUDIO_SAMPLE_RATE, XCallServiceAudioSession.this.mConnectedSocket);
                    } catch (Exception e) {
                        Log.e(XCallServiceAudioSession.TAG, "startAudioRTPSession() - error : " + e);
                    }
                }
            });
            startCallThread.start();
            return;
        }
        Log.e(TAG, "startAudioRTPSession() - Error : Already Start RTP");
    }

    private void stopAudioRTPSession() {
        if (this.mRTPMode == XCALL_RTP_MODE.ECALL || this.mRTPMode == XCALL_RTP_MODE.BICALL) {
            this.mRTPMode = XCALL_RTP_MODE.NONE;
            this.mAudioManager.setParameters("xcall_enable=false");
            Thread stopCallThread = new Thread(new Runnable() { // from class: com.geely.car.telematics.xcallservice.XCallServiceAudioSession.4
                @Override // java.lang.Runnable
                public void run() {
                    Log.i(XCallServiceAudioSession.TAG, "stopAudioRTPSession()");
                    if (XCallServiceAudioSession.this.mRtpSession != null) {
                        XCallServiceAudioSession.this.mRtpSession.stop();
                    }
                    if (XCallServiceAudioSession.this.mConnectedSocket != null) {
                        XCallServiceAudioSession.this.mConnectedSocket.close();
                        XCallServiceAudioSession.this.mConnectedSocket = null;
                    }
                }
            });
            stopCallThread.start();
        }
    }

    private void startAudioXRTPStream(int calltype) {
        if (isStartRtpStream(calltype)) {
            setRtpMode(calltype);
            this.mAudioManager.setParameters("xcall_enable=true");
            StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
            StrictMode.setThreadPolicy(policy);
            try {
                this.mAudioManager.setMode(3);
                this.mAudioGroup = new AudioGroup();
                this.mAudioGroup.setXCallType(calltype);
                this.mAudioGroup.setMode(2);
                this.mAudioStream = new AudioStream(InetAddress.getByName(IHU_IP_ADDRESS));
                int localPort = this.mAudioStream.getLocalPort();
                Log.d(TAG, "startAudioXRTPStream - localPort : " + localPort);
                this.mAudioStream.setCodec(AudioCodec.PCMA);
                this.mAudioStream.setMode(0);
            } catch (Exception e) {
                Log.e(TAG, "Error : " + e);
            }
            try {
                Log.d(TAG, "startAudioRTPStream - associate RTPStream");
                this.mAudioStream.associate(InetAddress.getByName(TEM_IP_ADDRESS), TEM_PORT);
            } catch (UnknownHostException e2) {
                e2.printStackTrace();
            }
            this.mAudioStream.join(this.mAudioGroup);
            return;
        }
        Log.e(TAG, "startAudioXRTPStream() - Error : Already Start XRTP");
    }

    private void stopAudioXRTPStream() {
        if (this.mRTPMode == XCALL_RTP_MODE.ECALL || this.mRTPMode == XCALL_RTP_MODE.BICALL) {
            this.mRTPMode = XCALL_RTP_MODE.NONE;
            this.mAudioManager.setParameters("xcall_enable=false");
            if (this.mAudioStream != null) {
                Log.d(TAG, "release XRTPStream");
                if (this.mAudioGroup != null) {
                    this.mAudioGroup.clear();
                }
                this.mAudioStream.release();
            }
        }
    }

    public void startRTP() {
        boolean isPremium = this.mCarXCallService == null ? false : this.mCarXCallService.isActivatePremiumAudio();
        int calltype = this.mCurrentCallType;
        if (isECallforCX11(calltype)) {
            Log.e(TAG, "startRTP() - not support rtp");
            return;
        }
        if (!isPremium) {
            Log.e(TAG, "startRTP() - not support rtp in case of backup");
            return;
        }
        String callStatus = this.mCurrentCallStatus;
        if (!isActivateXCall(callStatus)) {
            Log.e(TAG, "startRTP() - no active call");
            return;
        }
        boolean isEnabledXRtpStream = this.mCarXCallService != null ? this.mCarXCallService.getEnableAospRtp() : false;
        Log.d(TAG, "startRTP() - call type : " + calltype);
        initRtpStream(calltype);
        if (isEnabledXRtpStream) {
            startAudioXRTPStream(calltype);
        } else {
            startAudioRTPSession(calltype);
        }
    }

    private void stopRTP() {
        boolean isEnabledXRtpStream = this.mCarXCallService == null ? false : this.mCarXCallService.getEnableAospRtp();
        Log.d(TAG, "stopRTP() - xrtp enabled ? " + isEnabledXRtpStream);
        if (this.mCarXCallService != null) {
            this.mCarXCallService.setPremiumAudioStatus(false);
        }
        if (isEnabledXRtpStream) {
            stopAudioXRTPStream();
            return;
        }
        if (this.mRtpSession != null) {
            this.mRtpSession.setCallType(-1);
            this.mRtpSession.setAudioSessionId(-1);
        }
        stopAudioRTPSession();
    }

    private boolean isActivateXCall(String status) {
        return CALL_STATUS_CONNECTING.equals(status) || CALL_STATUS_INCOMMING.equals(status) || CALL_STATUS_CONNECTED.equals(status) || CALL_STATUS_INITIALIZINNG.equals(status) || CALL_STATUS_STANDBY.equals(status);
    }

    private boolean isDisconnectedCall(String status) {
        return CALL_STATUS_DISCONNECTED.equals(status) || CALL_STATUS_TEMCONNECTIONLOST.equals(status);
    }

    private void sendXCallModeToMicom(int calltype) {
        Log.d(TAG, "sendXCallModeToMicom() - calltype : " + calltype + " current mode : " + this.mAudioCallMode.ordinal());
        if (calltype == 1 || calltype == 4) {
            initAudioCallMode(calltype);
            if (this.mAudioCallMode != XCALL_AUDIO_CALL_MODE.ECALL) {
                this.mAudioCallMode = XCALL_AUDIO_CALL_MODE.ECALL;
                this.mAudioManager.setParameters(MODE_ECALL_START);
                return;
            } else {
                Log.e(TAG, "sendXCallModeToMicom() - already set mode : " + this.mAudioCallMode.ordinal());
                return;
            }
        }
        if (calltype == 2 || calltype == 3) {
            initAudioCallMode(calltype);
            if (this.mAudioCallMode != XCALL_AUDIO_CALL_MODE.BICALL) {
                this.mAudioCallMode = XCALL_AUDIO_CALL_MODE.BICALL;
                this.mAudioManager.setParameters(MODE_BICALL_START);
                return;
            } else {
                Log.e(TAG, "sendXCallModeToMicom() - already set mode : " + this.mAudioCallMode.ordinal());
                return;
            }
        }
        Log.e(TAG, "sendXCallModeToMicom() - no valid call");
    }

    private void stopXCallModeToMicom(int calltype) {
        Log.d(TAG, "stopXCallModeToMicom() - calltype : " + calltype + " current mode : " + this.mAudioCallMode.ordinal());
        if (calltype == 1 || calltype == 4) {
            if (this.mAudioCallMode == XCALL_AUDIO_CALL_MODE.ECALL) {
                this.mAudioCallMode = XCALL_AUDIO_CALL_MODE.NONE;
                this.mAudioManager.setParameters(MODE_ECALL_STOP);
                return;
            }
            return;
        }
        if ((calltype == 2 || calltype == 3) && this.mAudioCallMode == XCALL_AUDIO_CALL_MODE.BICALL) {
            this.mAudioCallMode = XCALL_AUDIO_CALL_MODE.NONE;
            this.mAudioManager.setParameters(MODE_BICALL_STOP);
        }
    }

    private boolean isECallforCX11(int calltype) {
        return SystemProperties.get("ro.product.device").equals(DEVICE_CX11) && (calltype == 1 || calltype == 4);
    }

    private void initAudioFocus(int calltype) {
        if ((calltype == 1 || calltype == 4) && this.mFocusStatus == XCALL_AUDIO_FOCUS_STATUS.BICALL) {
            Log.d(TAG, "initAudioFocus() - release previous BICall audio focus");
            abandonXCallAudioFocus();
        } else if ((calltype == 2 || calltype == 3) && this.mFocusStatus == XCALL_AUDIO_FOCUS_STATUS.ECALL) {
            Log.d(TAG, "initAudioFocus() - release previous ECall audio focus");
            abandonXCallAudioFocus();
        }
    }

    private void initAudioCallMode(int calltype) {
        if ((calltype == 1 || calltype == 4) && this.mAudioCallMode == XCALL_AUDIO_CALL_MODE.BICALL) {
            Log.d(TAG, "initAudioCallMode() - stop previous audio BICall mode");
            this.mAudioCallMode = XCALL_AUDIO_CALL_MODE.NONE;
            this.mAudioManager.setParameters(MODE_BICALL_STOP);
        } else if ((calltype == 2 || calltype == 3) && this.mAudioCallMode == XCALL_AUDIO_CALL_MODE.ECALL) {
            Log.d(TAG, "initAudioCallMode() - stop previous audio ECall mode");
            this.mAudioCallMode = XCALL_AUDIO_CALL_MODE.NONE;
            this.mAudioManager.setParameters(MODE_ECALL_STOP);
        }
    }

    private boolean isStartRtpStream(int calltype) {
        if ((calltype == 1 || calltype == 4) && this.mRTPMode != XCALL_RTP_MODE.ECALL) {
            return true;
        }
        if ((calltype == 2 || calltype == 3) && this.mRTPMode != XCALL_RTP_MODE.BICALL) {
            return true;
        }
        return false;
    }

    private void setRtpMode(int calltype) {
        if (calltype == 1 || calltype == 4) {
            this.mRTPMode = XCALL_RTP_MODE.ECALL;
        } else if (calltype == 2 || calltype == 3) {
            this.mRTPMode = XCALL_RTP_MODE.BICALL;
        } else {
            this.mRTPMode = XCALL_RTP_MODE.NONE;
        }
    }

    private void initRtpStream(int calltype) {
        Log.d(TAG, "initRtpStreamForBICall() - calltype : " + calltype + " rtp mode : " + this.mRTPMode);
        if (((calltype == 2 || calltype == 3) && this.mRTPMode == XCALL_RTP_MODE.ECALL) || ((calltype == 1 || calltype == 4) && this.mRTPMode == XCALL_RTP_MODE.BICALL)) {
            stopRTP();
        }
    }
}
