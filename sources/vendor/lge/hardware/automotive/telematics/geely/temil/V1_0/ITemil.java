package vendor.lge.hardware.automotive.telematics.geely.temil.V1_0;

import android.hardware.automotive.vehicle.V2_0.DiagnosticFloatSensorIndex;
import android.hidl.base.V1_0.DebugInfo;
import android.hidl.base.V1_0.IBase;
import android.os.HidlSupport;
import android.os.HwBinder;
import android.os.HwBlob;
import android.os.HwParcel;
import android.os.IHwBinder;
import android.os.IHwInterface;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public interface ITemil extends IBase {
    public static final String kInterfaceName = "vendor.lge.hardware.automotive.telematics.geely.temil@1.0::ITemil";

    void PushLMData(_SimpleVehiclePosition _simplevehicleposition, _DRVehiclePosition _drvehicleposition, _GNSSData _gnssdata) throws RemoteException;

    void PushUartStatus(boolean z) throws RemoteException;

    void RequestConnectivityInhibition() throws RemoteException;

    void RequestFOTADownloadStatus() throws RemoteException;

    void RequestFOTAInstallResult() throws RemoteException;

    void RequestFOTASWInfo() throws RemoteException;

    void RequestInternetGateway() throws RemoteException;

    void RequestMQTTConnectionStatus() throws RemoteException;

    void RequestPositionData() throws RemoteException;

    void RequestProvisioningStatus() throws RemoteException;

    void RequestRVDCAuthStatus() throws RemoteException;

    void RequestRVDCAuthStatusUserUpdate() throws RemoteException;

    void RequestRescueStatus() throws RemoteException;

    void RequestRescueStatusSubInfo() throws RemoteException;

    void RequestSIMConnectionStatus() throws RemoteException;

    void RequestSOSStatus() throws RemoteException;

    void RequestSubscriptionActivation() throws RemoteException;

    void RequestTEM2Identification() throws RemoteException;

    void RequestTelematicSettings() throws RemoteException;

    void RequestUserPrivacySettings(_UserPrivacySettings _userprivacysettings) throws RemoteException;

    void RequestVersionInformation() throws RemoteException;

    void SendNotificationLanguageSetting(int i) throws RemoteException;

    void SendNotificationUserOTASettings(_UserOTASettings _userotasettings) throws RemoteException;

    void SendNotificationVersionInformation() throws RemoteException;

    void SetRequestCallHandling(_CallHandling _callhandling) throws RemoteException;

    void SetRequestConnectivityInhibition(_ConnectivityInhibition _connectivityinhibition) throws RemoteException;

    void SetRequestFOTAUserConfirmation(_FOTAUserConfirmation _fotauserconfirmation) throws RemoteException;

    void SetRequestFactoryDefaultRestore(_FactoryDefaultRestore _factorydefaultrestore) throws RemoteException;

    void SetRequestInternetGateway(_InternetGateway _internetgateway) throws RemoteException;

    void SetRequestRVDCAuthStatusUserUpdate(_RVDCAuthorizationStatus _rvdcauthorizationstatus) throws RemoteException;

    void SetRequestServiceActivation(_ServiceActivation _serviceactivation) throws RemoteException;

    void SetRequestTelematicSettings(_telemSetting _telemsetting) throws RemoteException;

    void SetRequestUserPrivacySettings(_UserPrivacySettings _userprivacysettings) throws RemoteException;

    @Override // android.hidl.base.V1_0.IBase, android.os.IHwInterface
    IHwBinder asBinder();

    boolean enabledCallLoopbackMode() throws RemoteException;

    boolean enabledLoopbackMode() throws RemoteException;

    void getCarLocatorValue() throws RemoteException;

    @Override // android.hidl.base.V1_0.IBase
    DebugInfo getDebugInfo() throws RemoteException;

    @Override // android.hidl.base.V1_0.IBase
    ArrayList<byte[]> getHashChain() throws RemoteException;

    void getJournalLogValue() throws RemoteException;

    void getKeylockValue() throws RemoteException;

    void getProvisioningStatus() throws RemoteException;

    void getSettingValues() throws RemoteException;

    @Override // android.hidl.base.V1_0.IBase
    ArrayList<String> interfaceChain() throws RemoteException;

    @Override // android.hidl.base.V1_0.IBase
    String interfaceDescriptor() throws RemoteException;

    @Override // android.hidl.base.V1_0.IBase
    boolean linkToDeath(IHwBinder.DeathRecipient deathRecipient, long j) throws RemoteException;

    @Override // android.hidl.base.V1_0.IBase
    void notifySyspropsChanged() throws RemoteException;

    @Override // android.hidl.base.V1_0.IBase
    void ping() throws RemoteException;

    boolean registerTemilCallback(ITemilCallback iTemilCallback) throws RemoteException;

    boolean registerTemilCommonAllServiceCallback(ITemilCommonAllServiceCallback iTemilCommonAllServiceCallback) throws RemoteException;

    boolean registerTemilCommonAllServiceNotification(ITemilCommonAllServiceNotification iTemilCommonAllServiceNotification) throws RemoteException;

    boolean registerTemilCommonPhoneServiceCallback(ITemilCommonPhoneServiceCallback iTemilCommonPhoneServiceCallback) throws RemoteException;

    boolean registerTemilConnectivityServiceCallback(ITemilConnectivityServiceCallback iTemilConnectivityServiceCallback) throws RemoteException;

    boolean registerTemilConnectivityServiceNotification(ITemilConnectivityServiceNotification iTemilConnectivityServiceNotification) throws RemoteException;

    boolean registerTemilOTASoftwareDownloadServiceCallback(ITemilOTASoftwareDownloadServiceCallback iTemilOTASoftwareDownloadServiceCallback) throws RemoteException;

    boolean registerTemilOTASoftwareDownloadServiceNotification(ITemilOTASoftwareDownloadServiceNotification iTemilOTASoftwareDownloadServiceNotification) throws RemoteException;

    boolean registerTemilRVDCServiceCallback(ITemilRVDCServiceCallback iTemilRVDCServiceCallback) throws RemoteException;

    boolean registerTemilRVDCServiceNotification(ITemilRVDCServiceNotification iTemilRVDCServiceNotification) throws RemoteException;

    boolean registerTemilTelematicsServiceCallback(ITemilTelematicsServiceCallback iTemilTelematicsServiceCallback) throws RemoteException;

    boolean registerTemilTelematicsServiceNotification(ITemilTelematicsServiceNotification iTemilTelematicsServiceNotification) throws RemoteException;

    boolean registerTemmanagerCallback(ITemmanagerCallback iTemmanagerCallback) throws RemoteException;

    boolean registerTemmanagerNotification(ITemmanagerNotification iTemmanagerNotification) throws RemoteException;

    void registerXCallServiceCallbackForCallLoopback() throws RemoteException;

    void serviceAlive(String str) throws RemoteException;

    void setCarLocatorValue(int i) throws RemoteException;

    void setEnabledCallLoopbackMode(boolean z) throws RemoteException;

    void setEnabledLoopbackMode(boolean z) throws RemoteException;

    @Override // android.hidl.base.V1_0.IBase
    void setHALInstrumentation() throws RemoteException;

    void setIsShowLynkAndCoServiceMenu(boolean z) throws RemoteException;

    void setJournalLogValue(int i) throws RemoteException;

    void setKeylockValue(int i) throws RemoteException;

    void setXCallStatusForCallLoopbackMode(_CallStatus _callstatus, _CallStatus _callstatus2, _CallStatus _callstatus3, _CallStatus _callstatus4) throws RemoteException;

    boolean startTemilService() throws RemoteException;

    @Override // android.hidl.base.V1_0.IBase
    boolean unlinkToDeath(IHwBinder.DeathRecipient deathRecipient) throws RemoteException;

    boolean unregisterTemilCallback(ITemilCallback iTemilCallback) throws RemoteException;

    boolean unregisterTemilCommonAllServiceCallback(ITemilCommonAllServiceCallback iTemilCommonAllServiceCallback) throws RemoteException;

    boolean unregisterTemilCommonAllServiceNotification(ITemilCommonAllServiceNotification iTemilCommonAllServiceNotification) throws RemoteException;

    boolean unregisterTemilCommonPhoneServiceCallback(ITemilCommonPhoneServiceCallback iTemilCommonPhoneServiceCallback) throws RemoteException;

    boolean unregisterTemilConnectivityServiceCallback(ITemilConnectivityServiceCallback iTemilConnectivityServiceCallback) throws RemoteException;

    boolean unregisterTemilConnectivityServiceNotification(ITemilConnectivityServiceNotification iTemilConnectivityServiceNotification) throws RemoteException;

    boolean unregisterTemilOTASoftwareDownloadServiceCallback(ITemilOTASoftwareDownloadServiceCallback iTemilOTASoftwareDownloadServiceCallback) throws RemoteException;

    boolean unregisterTemilOTASoftwareDownloadServiceNotification(ITemilOTASoftwareDownloadServiceNotification iTemilOTASoftwareDownloadServiceNotification) throws RemoteException;

    boolean unregisterTemilRVDCServiceCallback(ITemilRVDCServiceCallback iTemilRVDCServiceCallback) throws RemoteException;

    boolean unregisterTemilRVDCServiceNotification(ITemilRVDCServiceNotification iTemilRVDCServiceNotification) throws RemoteException;

    boolean unregisterTemilTelematicsServiceCallback(ITemilTelematicsServiceCallback iTemilTelematicsServiceCallback) throws RemoteException;

    boolean unregisterTemilTelematicsServiceNotification(ITemilTelematicsServiceNotification iTemilTelematicsServiceNotification) throws RemoteException;

    boolean unregisterTemmanagerCallback(ITemmanagerCallback iTemmanagerCallback) throws RemoteException;

    boolean unregisterTemmanagerNotification(ITemmanagerNotification iTemmanagerNotification) throws RemoteException;

    void unregisterXCallServiceCallbackForCallLoopback() throws RemoteException;

    static ITemil asInterface(IHwBinder binder) {
        if (binder == null) {
            return null;
        }
        IHwInterface iface = binder.queryLocalInterface(kInterfaceName);
        if (iface != null && (iface instanceof ITemil)) {
            return (ITemil) iface;
        }
        ITemil proxy = new Proxy(binder);
        try {
            for (String descriptor : proxy.interfaceChain()) {
                if (descriptor.equals(kInterfaceName)) {
                    return proxy;
                }
            }
        } catch (RemoteException e) {
        }
        return null;
    }

    static ITemil castFrom(IHwInterface iface) {
        if (iface == null) {
            return null;
        }
        return asInterface(iface.asBinder());
    }

    static ITemil getService(String serviceName, boolean retry) throws RemoteException {
        return asInterface(HwBinder.getService(kInterfaceName, serviceName, retry));
    }

    static ITemil getService(boolean retry) throws RemoteException {
        return getService("default", retry);
    }

    static ITemil getService(String serviceName) throws RemoteException {
        return asInterface(HwBinder.getService(kInterfaceName, serviceName));
    }

    static ITemil getService() throws RemoteException {
        return getService("default");
    }

    public static final class Proxy implements ITemil {
        private IHwBinder mRemote;

        public Proxy(IHwBinder remote) {
            this.mRemote = (IHwBinder) Objects.requireNonNull(remote);
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil, android.hidl.base.V1_0.IBase, android.os.IHwInterface
        public IHwBinder asBinder() {
            return this.mRemote;
        }

        public String toString() {
            try {
                return interfaceDescriptor() + "@Proxy";
            } catch (RemoteException e) {
                return "[class or subclass of vendor.lge.hardware.automotive.telematics.geely.temil@1.0::ITemil]@Proxy";
            }
        }

        public final boolean equals(Object other) {
            return HidlSupport.interfacesEqual(this, other);
        }

        public final int hashCode() {
            return asBinder().hashCode();
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public boolean startTemilService() throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(1, _hidl_request, _hidl_reply, 0);
                _hidl_reply.verifySuccess();
                _hidl_request.releaseTemporaryStorage();
                boolean _hidl_out_success = _hidl_reply.readBool();
                return _hidl_out_success;
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public void serviceAlive(String service) throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            _hidl_request.writeString(service);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(2, _hidl_request, _hidl_reply, 1);
                _hidl_request.releaseTemporaryStorage();
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public boolean registerTemilCallback(ITemilCallback cb) throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            _hidl_request.writeStrongBinder(cb == null ? null : cb.asBinder());
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(3, _hidl_request, _hidl_reply, 0);
                _hidl_reply.verifySuccess();
                _hidl_request.releaseTemporaryStorage();
                boolean _hidl_out_result = _hidl_reply.readBool();
                return _hidl_out_result;
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public boolean unregisterTemilCallback(ITemilCallback cb) throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            _hidl_request.writeStrongBinder(cb == null ? null : cb.asBinder());
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(4, _hidl_request, _hidl_reply, 0);
                _hidl_reply.verifySuccess();
                _hidl_request.releaseTemporaryStorage();
                boolean _hidl_out_result = _hidl_reply.readBool();
                return _hidl_out_result;
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public boolean registerTemilCommonAllServiceCallback(ITemilCommonAllServiceCallback cb) throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            _hidl_request.writeStrongBinder(cb == null ? null : cb.asBinder());
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(5, _hidl_request, _hidl_reply, 0);
                _hidl_reply.verifySuccess();
                _hidl_request.releaseTemporaryStorage();
                boolean _hidl_out_result = _hidl_reply.readBool();
                return _hidl_out_result;
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public boolean unregisterTemilCommonAllServiceCallback(ITemilCommonAllServiceCallback cb) throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            _hidl_request.writeStrongBinder(cb == null ? null : cb.asBinder());
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(6, _hidl_request, _hidl_reply, 0);
                _hidl_reply.verifySuccess();
                _hidl_request.releaseTemporaryStorage();
                boolean _hidl_out_result = _hidl_reply.readBool();
                return _hidl_out_result;
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public boolean registerTemilCommonAllServiceNotification(ITemilCommonAllServiceNotification noti) throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            _hidl_request.writeStrongBinder(noti == null ? null : noti.asBinder());
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(7, _hidl_request, _hidl_reply, 0);
                _hidl_reply.verifySuccess();
                _hidl_request.releaseTemporaryStorage();
                boolean _hidl_out_result = _hidl_reply.readBool();
                return _hidl_out_result;
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public boolean unregisterTemilCommonAllServiceNotification(ITemilCommonAllServiceNotification noti) throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            _hidl_request.writeStrongBinder(noti == null ? null : noti.asBinder());
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(8, _hidl_request, _hidl_reply, 0);
                _hidl_reply.verifySuccess();
                _hidl_request.releaseTemporaryStorage();
                boolean _hidl_out_result = _hidl_reply.readBool();
                return _hidl_out_result;
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public boolean registerTemilCommonPhoneServiceCallback(ITemilCommonPhoneServiceCallback cb) throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            _hidl_request.writeStrongBinder(cb == null ? null : cb.asBinder());
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(9, _hidl_request, _hidl_reply, 0);
                _hidl_reply.verifySuccess();
                _hidl_request.releaseTemporaryStorage();
                boolean _hidl_out_result = _hidl_reply.readBool();
                return _hidl_out_result;
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public boolean unregisterTemilCommonPhoneServiceCallback(ITemilCommonPhoneServiceCallback cb) throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            _hidl_request.writeStrongBinder(cb == null ? null : cb.asBinder());
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(10, _hidl_request, _hidl_reply, 0);
                _hidl_reply.verifySuccess();
                _hidl_request.releaseTemporaryStorage();
                boolean _hidl_out_result = _hidl_reply.readBool();
                return _hidl_out_result;
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public boolean registerTemilConnectivityServiceCallback(ITemilConnectivityServiceCallback cb) throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            _hidl_request.writeStrongBinder(cb == null ? null : cb.asBinder());
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(11, _hidl_request, _hidl_reply, 0);
                _hidl_reply.verifySuccess();
                _hidl_request.releaseTemporaryStorage();
                boolean _hidl_out_result = _hidl_reply.readBool();
                return _hidl_out_result;
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public boolean unregisterTemilConnectivityServiceCallback(ITemilConnectivityServiceCallback cb) throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            _hidl_request.writeStrongBinder(cb == null ? null : cb.asBinder());
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(12, _hidl_request, _hidl_reply, 0);
                _hidl_reply.verifySuccess();
                _hidl_request.releaseTemporaryStorage();
                boolean _hidl_out_result = _hidl_reply.readBool();
                return _hidl_out_result;
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public boolean registerTemilConnectivityServiceNotification(ITemilConnectivityServiceNotification cb) throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            _hidl_request.writeStrongBinder(cb == null ? null : cb.asBinder());
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(13, _hidl_request, _hidl_reply, 0);
                _hidl_reply.verifySuccess();
                _hidl_request.releaseTemporaryStorage();
                boolean _hidl_out_result = _hidl_reply.readBool();
                return _hidl_out_result;
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public boolean unregisterTemilConnectivityServiceNotification(ITemilConnectivityServiceNotification cb) throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            _hidl_request.writeStrongBinder(cb == null ? null : cb.asBinder());
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(14, _hidl_request, _hidl_reply, 0);
                _hidl_reply.verifySuccess();
                _hidl_request.releaseTemporaryStorage();
                boolean _hidl_out_result = _hidl_reply.readBool();
                return _hidl_out_result;
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public boolean registerTemilTelematicsServiceCallback(ITemilTelematicsServiceCallback cb) throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            _hidl_request.writeStrongBinder(cb == null ? null : cb.asBinder());
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(15, _hidl_request, _hidl_reply, 0);
                _hidl_reply.verifySuccess();
                _hidl_request.releaseTemporaryStorage();
                boolean _hidl_out_result = _hidl_reply.readBool();
                return _hidl_out_result;
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public boolean unregisterTemilTelematicsServiceCallback(ITemilTelematicsServiceCallback cb) throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            _hidl_request.writeStrongBinder(cb == null ? null : cb.asBinder());
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(16, _hidl_request, _hidl_reply, 0);
                _hidl_reply.verifySuccess();
                _hidl_request.releaseTemporaryStorage();
                boolean _hidl_out_result = _hidl_reply.readBool();
                return _hidl_out_result;
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public boolean registerTemilTelematicsServiceNotification(ITemilTelematicsServiceNotification cb) throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            _hidl_request.writeStrongBinder(cb == null ? null : cb.asBinder());
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(17, _hidl_request, _hidl_reply, 0);
                _hidl_reply.verifySuccess();
                _hidl_request.releaseTemporaryStorage();
                boolean _hidl_out_result = _hidl_reply.readBool();
                return _hidl_out_result;
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public boolean unregisterTemilTelematicsServiceNotification(ITemilTelematicsServiceNotification cb) throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            _hidl_request.writeStrongBinder(cb == null ? null : cb.asBinder());
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(18, _hidl_request, _hidl_reply, 0);
                _hidl_reply.verifySuccess();
                _hidl_request.releaseTemporaryStorage();
                boolean _hidl_out_result = _hidl_reply.readBool();
                return _hidl_out_result;
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public boolean registerTemilOTASoftwareDownloadServiceCallback(ITemilOTASoftwareDownloadServiceCallback cb) throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            _hidl_request.writeStrongBinder(cb == null ? null : cb.asBinder());
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(19, _hidl_request, _hidl_reply, 0);
                _hidl_reply.verifySuccess();
                _hidl_request.releaseTemporaryStorage();
                boolean _hidl_out_result = _hidl_reply.readBool();
                return _hidl_out_result;
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public boolean unregisterTemilOTASoftwareDownloadServiceCallback(ITemilOTASoftwareDownloadServiceCallback cb) throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            _hidl_request.writeStrongBinder(cb == null ? null : cb.asBinder());
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(20, _hidl_request, _hidl_reply, 0);
                _hidl_reply.verifySuccess();
                _hidl_request.releaseTemporaryStorage();
                boolean _hidl_out_result = _hidl_reply.readBool();
                return _hidl_out_result;
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public boolean registerTemilOTASoftwareDownloadServiceNotification(ITemilOTASoftwareDownloadServiceNotification cb) throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            _hidl_request.writeStrongBinder(cb == null ? null : cb.asBinder());
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(21, _hidl_request, _hidl_reply, 0);
                _hidl_reply.verifySuccess();
                _hidl_request.releaseTemporaryStorage();
                boolean _hidl_out_result = _hidl_reply.readBool();
                return _hidl_out_result;
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public boolean unregisterTemilOTASoftwareDownloadServiceNotification(ITemilOTASoftwareDownloadServiceNotification cb) throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            _hidl_request.writeStrongBinder(cb == null ? null : cb.asBinder());
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(22, _hidl_request, _hidl_reply, 0);
                _hidl_reply.verifySuccess();
                _hidl_request.releaseTemporaryStorage();
                boolean _hidl_out_result = _hidl_reply.readBool();
                return _hidl_out_result;
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public boolean registerTemilRVDCServiceCallback(ITemilRVDCServiceCallback cb) throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            _hidl_request.writeStrongBinder(cb == null ? null : cb.asBinder());
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(23, _hidl_request, _hidl_reply, 0);
                _hidl_reply.verifySuccess();
                _hidl_request.releaseTemporaryStorage();
                boolean _hidl_out_result = _hidl_reply.readBool();
                return _hidl_out_result;
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public boolean unregisterTemilRVDCServiceCallback(ITemilRVDCServiceCallback cb) throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            _hidl_request.writeStrongBinder(cb == null ? null : cb.asBinder());
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(24, _hidl_request, _hidl_reply, 0);
                _hidl_reply.verifySuccess();
                _hidl_request.releaseTemporaryStorage();
                boolean _hidl_out_result = _hidl_reply.readBool();
                return _hidl_out_result;
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public boolean registerTemilRVDCServiceNotification(ITemilRVDCServiceNotification cb) throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            _hidl_request.writeStrongBinder(cb == null ? null : cb.asBinder());
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(25, _hidl_request, _hidl_reply, 0);
                _hidl_reply.verifySuccess();
                _hidl_request.releaseTemporaryStorage();
                boolean _hidl_out_result = _hidl_reply.readBool();
                return _hidl_out_result;
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public boolean unregisterTemilRVDCServiceNotification(ITemilRVDCServiceNotification cb) throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            _hidl_request.writeStrongBinder(cb == null ? null : cb.asBinder());
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(26, _hidl_request, _hidl_reply, 0);
                _hidl_reply.verifySuccess();
                _hidl_request.releaseTemporaryStorage();
                boolean _hidl_out_result = _hidl_reply.readBool();
                return _hidl_out_result;
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public boolean registerTemmanagerCallback(ITemmanagerCallback cb) throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            _hidl_request.writeStrongBinder(cb == null ? null : cb.asBinder());
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(27, _hidl_request, _hidl_reply, 0);
                _hidl_reply.verifySuccess();
                _hidl_request.releaseTemporaryStorage();
                boolean _hidl_out_result = _hidl_reply.readBool();
                return _hidl_out_result;
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public boolean unregisterTemmanagerCallback(ITemmanagerCallback cb) throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            _hidl_request.writeStrongBinder(cb == null ? null : cb.asBinder());
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(28, _hidl_request, _hidl_reply, 0);
                _hidl_reply.verifySuccess();
                _hidl_request.releaseTemporaryStorage();
                boolean _hidl_out_result = _hidl_reply.readBool();
                return _hidl_out_result;
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public boolean registerTemmanagerNotification(ITemmanagerNotification cb) throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            _hidl_request.writeStrongBinder(cb == null ? null : cb.asBinder());
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(29, _hidl_request, _hidl_reply, 0);
                _hidl_reply.verifySuccess();
                _hidl_request.releaseTemporaryStorage();
                boolean _hidl_out_result = _hidl_reply.readBool();
                return _hidl_out_result;
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public boolean unregisterTemmanagerNotification(ITemmanagerNotification cb) throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            _hidl_request.writeStrongBinder(cb == null ? null : cb.asBinder());
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(30, _hidl_request, _hidl_reply, 0);
                _hidl_reply.verifySuccess();
                _hidl_request.releaseTemporaryStorage();
                boolean _hidl_out_result = _hidl_reply.readBool();
                return _hidl_out_result;
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public void RequestFOTADownloadStatus() throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(31, _hidl_request, _hidl_reply, 1);
                _hidl_request.releaseTemporaryStorage();
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public void RequestFOTAInstallResult() throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(32, _hidl_request, _hidl_reply, 1);
                _hidl_request.releaseTemporaryStorage();
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public void RequestFOTASWInfo() throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(33, _hidl_request, _hidl_reply, 1);
                _hidl_request.releaseTemporaryStorage();
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public void SetRequestFOTAUserConfirmation(_FOTAUserConfirmation confirm) throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            confirm.writeToParcel(_hidl_request);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(34, _hidl_request, _hidl_reply, 1);
                _hidl_request.releaseTemporaryStorage();
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public void RequestTEM2Identification() throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(35, _hidl_request, _hidl_reply, 1);
                _hidl_request.releaseTemporaryStorage();
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public void RequestVersionInformation() throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(36, _hidl_request, _hidl_reply, 1);
                _hidl_request.releaseTemporaryStorage();
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public void SendNotificationVersionInformation() throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(37, _hidl_request, _hidl_reply, 1);
                _hidl_request.releaseTemporaryStorage();
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public void SetRequestCallHandling(_CallHandling handling) throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            handling.writeToParcel(_hidl_request);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(38, _hidl_request, _hidl_reply, 1);
                _hidl_request.releaseTemporaryStorage();
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public void SetRequestFactoryDefaultRestore(_FactoryDefaultRestore factory) throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            factory.writeToParcel(_hidl_request);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(39, _hidl_request, _hidl_reply, 1);
                _hidl_request.releaseTemporaryStorage();
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public void RequestConnectivityInhibition() throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(40, _hidl_request, _hidl_reply, 1);
                _hidl_request.releaseTemporaryStorage();
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public void SetRequestConnectivityInhibition(_ConnectivityInhibition inhibition) throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            inhibition.writeToParcel(_hidl_request);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(41, _hidl_request, _hidl_reply, 1);
                _hidl_request.releaseTemporaryStorage();
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public void RequestInternetGateway() throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(42, _hidl_request, _hidl_reply, 1);
                _hidl_request.releaseTemporaryStorage();
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public void SetRequestInternetGateway(_InternetGateway gateway) throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            gateway.writeToParcel(_hidl_request);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(43, _hidl_request, _hidl_reply, 1);
                _hidl_request.releaseTemporaryStorage();
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public void RequestMQTTConnectionStatus() throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(44, _hidl_request, _hidl_reply, 1);
                _hidl_request.releaseTemporaryStorage();
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public void RequestSIMConnectionStatus() throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(45, _hidl_request, _hidl_reply, 1);
                _hidl_request.releaseTemporaryStorage();
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public void RequestSOSStatus() throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(46, _hidl_request, _hidl_reply, 1);
                _hidl_request.releaseTemporaryStorage();
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public void RequestPositionData() throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(47, _hidl_request, _hidl_reply, 1);
                _hidl_request.releaseTemporaryStorage();
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public void RequestProvisioningStatus() throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(48, _hidl_request, _hidl_reply, 1);
                _hidl_request.releaseTemporaryStorage();
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public void RequestRescueStatus() throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(49, _hidl_request, _hidl_reply, 1);
                _hidl_request.releaseTemporaryStorage();
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public void RequestRescueStatusSubInfo() throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(50, _hidl_request, _hidl_reply, 1);
                _hidl_request.releaseTemporaryStorage();
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public void SetRequestServiceActivation(_ServiceActivation activation) throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            activation.writeToParcel(_hidl_request);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(51, _hidl_request, _hidl_reply, 1);
                _hidl_request.releaseTemporaryStorage();
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public void RequestSubscriptionActivation() throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(52, _hidl_request, _hidl_reply, 1);
                _hidl_request.releaseTemporaryStorage();
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public void RequestTelematicSettings() throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(53, _hidl_request, _hidl_reply, 1);
                _hidl_request.releaseTemporaryStorage();
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public void SetRequestTelematicSettings(_telemSetting telemSetting) throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            telemSetting.writeToParcel(_hidl_request);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(54, _hidl_request, _hidl_reply, 1);
                _hidl_request.releaseTemporaryStorage();
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public void RequestUserPrivacySettings(_UserPrivacySettings userPrivacySettings) throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            userPrivacySettings.writeToParcel(_hidl_request);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(55, _hidl_request, _hidl_reply, 1);
                _hidl_request.releaseTemporaryStorage();
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public void SetRequestUserPrivacySettings(_UserPrivacySettings userPrivacySettings) throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            userPrivacySettings.writeToParcel(_hidl_request);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(56, _hidl_request, _hidl_reply, 1);
                _hidl_request.releaseTemporaryStorage();
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public void SendNotificationLanguageSetting(int languageSetting) throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            _hidl_request.writeInt32(languageSetting);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(57, _hidl_request, _hidl_reply, 1);
                _hidl_request.releaseTemporaryStorage();
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public void SendNotificationUserOTASettings(_UserOTASettings UserOTASettings) throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            UserOTASettings.writeToParcel(_hidl_request);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(58, _hidl_request, _hidl_reply, 1);
                _hidl_request.releaseTemporaryStorage();
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public void RequestRVDCAuthStatus() throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(59, _hidl_request, _hidl_reply, 1);
                _hidl_request.releaseTemporaryStorage();
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public void RequestRVDCAuthStatusUserUpdate() throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(60, _hidl_request, _hidl_reply, 1);
                _hidl_request.releaseTemporaryStorage();
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public void SetRequestRVDCAuthStatusUserUpdate(_RVDCAuthorizationStatus rvdcAuthStatus) throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            rvdcAuthStatus.writeToParcel(_hidl_request);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(61, _hidl_request, _hidl_reply, 1);
                _hidl_request.releaseTemporaryStorage();
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public void setEnabledLoopbackMode(boolean enabled) throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            _hidl_request.writeBool(enabled);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(62, _hidl_request, _hidl_reply, 1);
                _hidl_request.releaseTemporaryStorage();
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public boolean enabledLoopbackMode() throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(63, _hidl_request, _hidl_reply, 0);
                _hidl_reply.verifySuccess();
                _hidl_request.releaseTemporaryStorage();
                boolean _hidl_out_result = _hidl_reply.readBool();
                return _hidl_out_result;
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public void setEnabledCallLoopbackMode(boolean enabled) throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            _hidl_request.writeBool(enabled);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(64, _hidl_request, _hidl_reply, 1);
                _hidl_request.releaseTemporaryStorage();
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public boolean enabledCallLoopbackMode() throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(65, _hidl_request, _hidl_reply, 0);
                _hidl_reply.verifySuccess();
                _hidl_request.releaseTemporaryStorage();
                boolean _hidl_out_result = _hidl_reply.readBool();
                return _hidl_out_result;
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public void setXCallStatusForCallLoopbackMode(_CallStatus eCallStatus, _CallStatus bCallStatus, _CallStatus iCallStatus, _CallStatus sdnCallStatus) throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            eCallStatus.writeToParcel(_hidl_request);
            bCallStatus.writeToParcel(_hidl_request);
            iCallStatus.writeToParcel(_hidl_request);
            sdnCallStatus.writeToParcel(_hidl_request);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(66, _hidl_request, _hidl_reply, 1);
                _hidl_request.releaseTemporaryStorage();
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public void registerXCallServiceCallbackForCallLoopback() throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(67, _hidl_request, _hidl_reply, 1);
                _hidl_request.releaseTemporaryStorage();
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public void unregisterXCallServiceCallbackForCallLoopback() throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(68, _hidl_request, _hidl_reply, 1);
                _hidl_request.releaseTemporaryStorage();
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public void PushLMData(_SimpleVehiclePosition simpleVehiclePosition, _DRVehiclePosition drVehiclePosition, _GNSSData gnssData) throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            simpleVehiclePosition.writeToParcel(_hidl_request);
            drVehiclePosition.writeToParcel(_hidl_request);
            gnssData.writeToParcel(_hidl_request);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(69, _hidl_request, _hidl_reply, 1);
                _hidl_request.releaseTemporaryStorage();
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public void PushUartStatus(boolean uartEnabled) throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            _hidl_request.writeBool(uartEnabled);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(70, _hidl_request, _hidl_reply, 1);
                _hidl_request.releaseTemporaryStorage();
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public void setCarLocatorValue(int arg_CarLocatorStatUploadEn) throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            _hidl_request.writeInt32(arg_CarLocatorStatUploadEn);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(71, _hidl_request, _hidl_reply, 1);
                _hidl_request.releaseTemporaryStorage();
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public void getCarLocatorValue() throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(72, _hidl_request, _hidl_reply, 1);
                _hidl_request.releaseTemporaryStorage();
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public void setKeylockValue(int arg_KeylockEn) throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            _hidl_request.writeInt32(arg_KeylockEn);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(73, _hidl_request, _hidl_reply, 1);
                _hidl_request.releaseTemporaryStorage();
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public void getKeylockValue() throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(74, _hidl_request, _hidl_reply, 1);
                _hidl_request.releaseTemporaryStorage();
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public void setJournalLogValue(int arg_JournalLogUploadEn) throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            _hidl_request.writeInt32(arg_JournalLogUploadEn);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(75, _hidl_request, _hidl_reply, 1);
                _hidl_request.releaseTemporaryStorage();
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public void getJournalLogValue() throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(76, _hidl_request, _hidl_reply, 1);
                _hidl_request.releaseTemporaryStorage();
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public void setIsShowLynkAndCoServiceMenu(boolean MenuEn) throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            _hidl_request.writeBool(MenuEn);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(77, _hidl_request, _hidl_reply, 1);
                _hidl_request.releaseTemporaryStorage();
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public void getSettingValues() throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(78, _hidl_request, _hidl_reply, 1);
                _hidl_request.releaseTemporaryStorage();
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil
        public void getProvisioningStatus() throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ITemil.kInterfaceName);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(79, _hidl_request, _hidl_reply, 1);
                _hidl_request.releaseTemporaryStorage();
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil, android.hidl.base.V1_0.IBase
        public ArrayList<String> interfaceChain() throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(IBase.kInterfaceName);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(256067662, _hidl_request, _hidl_reply, 0);
                _hidl_reply.verifySuccess();
                _hidl_request.releaseTemporaryStorage();
                ArrayList<String> _hidl_out_descriptors = _hidl_reply.readStringVector();
                return _hidl_out_descriptors;
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil, android.hidl.base.V1_0.IBase
        public String interfaceDescriptor() throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(IBase.kInterfaceName);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(256136003, _hidl_request, _hidl_reply, 0);
                _hidl_reply.verifySuccess();
                _hidl_request.releaseTemporaryStorage();
                String _hidl_out_descriptor = _hidl_reply.readString();
                return _hidl_out_descriptor;
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil, android.hidl.base.V1_0.IBase
        public ArrayList<byte[]> getHashChain() throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(IBase.kInterfaceName);
            HwParcel _hidl_reply = new HwParcel();
            try {
                int _hidl_index_0 = 0;
                this.mRemote.transact(256398152, _hidl_request, _hidl_reply, 0);
                _hidl_reply.verifySuccess();
                _hidl_request.releaseTemporaryStorage();
                ArrayList<byte[]> _hidl_out_hashchain = new ArrayList<>();
                HwBlob _hidl_blob = _hidl_reply.readBuffer(16L);
                int _hidl_vec_size = _hidl_blob.getInt32(8L);
                HwBlob childBlob = _hidl_reply.readEmbeddedBuffer(_hidl_vec_size * 32, _hidl_blob.handle(), 0L, true);
                _hidl_out_hashchain.clear();
                while (true) {
                    int _hidl_index_02 = _hidl_index_0;
                    if (_hidl_index_02 >= _hidl_vec_size) {
                        return _hidl_out_hashchain;
                    }
                    byte[] _hidl_vec_element = new byte[32];
                    long _hidl_array_offset_1 = _hidl_index_02 * 32;
                    childBlob.copyToInt8Array(_hidl_array_offset_1, _hidl_vec_element, 32);
                    _hidl_out_hashchain.add(_hidl_vec_element);
                    _hidl_index_0 = _hidl_index_02 + 1;
                }
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil, android.hidl.base.V1_0.IBase
        public void setHALInstrumentation() throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(IBase.kInterfaceName);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(256462420, _hidl_request, _hidl_reply, 1);
                _hidl_request.releaseTemporaryStorage();
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil, android.hidl.base.V1_0.IBase
        public boolean linkToDeath(IHwBinder.DeathRecipient recipient, long cookie) throws RemoteException {
            return this.mRemote.linkToDeath(recipient, cookie);
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil, android.hidl.base.V1_0.IBase
        public void ping() throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(IBase.kInterfaceName);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(256921159, _hidl_request, _hidl_reply, 0);
                _hidl_reply.verifySuccess();
                _hidl_request.releaseTemporaryStorage();
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil, android.hidl.base.V1_0.IBase
        public DebugInfo getDebugInfo() throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(IBase.kInterfaceName);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(257049926, _hidl_request, _hidl_reply, 0);
                _hidl_reply.verifySuccess();
                _hidl_request.releaseTemporaryStorage();
                DebugInfo _hidl_out_info = new DebugInfo();
                _hidl_out_info.readFromParcel(_hidl_reply);
                return _hidl_out_info;
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil, android.hidl.base.V1_0.IBase
        public void notifySyspropsChanged() throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(IBase.kInterfaceName);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(257120595, _hidl_request, _hidl_reply, 1);
                _hidl_request.releaseTemporaryStorage();
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil, android.hidl.base.V1_0.IBase
        public boolean unlinkToDeath(IHwBinder.DeathRecipient recipient) throws RemoteException {
            return this.mRemote.unlinkToDeath(recipient);
        }
    }

    public static abstract class Stub extends HwBinder implements ITemil {
        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil, android.hidl.base.V1_0.IBase, android.os.IHwInterface
        public IHwBinder asBinder() {
            return this;
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil, android.hidl.base.V1_0.IBase
        public final ArrayList<String> interfaceChain() {
            return new ArrayList<>(Arrays.asList(ITemil.kInterfaceName, IBase.kInterfaceName));
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil, android.hidl.base.V1_0.IBase
        public final String interfaceDescriptor() {
            return ITemil.kInterfaceName;
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil, android.hidl.base.V1_0.IBase
        public final ArrayList<byte[]> getHashChain() {
            return new ArrayList<>(Arrays.asList(new byte[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new byte[]{-67, -38, -74, 24, 77, 122, 52, 109, -90, -96, 125, -64, -126, -116, -15, -102, 105, 111, 76, -86, 54, 17, -59, 31, 46, 20, 86, 90, 20, -76, 15, -39}));
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil, android.hidl.base.V1_0.IBase
        public final void setHALInstrumentation() {
        }

        @Override // android.os.IHwBinder, android.hardware.automotive.vehicle.V2_0.IVehicle, android.hidl.base.V1_0.IBase
        public final boolean linkToDeath(IHwBinder.DeathRecipient recipient, long cookie) {
            return true;
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil, android.hidl.base.V1_0.IBase
        public final void ping() {
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil, android.hidl.base.V1_0.IBase
        public final DebugInfo getDebugInfo() {
            DebugInfo info = new DebugInfo();
            info.pid = HidlSupport.getPidIfSharable();
            info.ptr = 0L;
            info.arch = 0;
            return info;
        }

        @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil, android.hidl.base.V1_0.IBase
        public final void notifySyspropsChanged() {
            HwBinder.enableInstrumentation();
        }

        @Override // android.os.IHwBinder, android.hardware.automotive.vehicle.V2_0.IVehicle, android.hidl.base.V1_0.IBase
        public final boolean unlinkToDeath(IHwBinder.DeathRecipient recipient) {
            return true;
        }

        @Override // android.os.IHwBinder
        public IHwInterface queryLocalInterface(String descriptor) {
            if (ITemil.kInterfaceName.equals(descriptor)) {
                return this;
            }
            return null;
        }

        public void registerAsService(String serviceName) throws RemoteException {
            registerService(serviceName);
        }

        public String toString() {
            return interfaceDescriptor() + "@Stub";
        }

        @Override // android.os.HwBinder
        public void onTransact(int _hidl_code, HwParcel _hidl_request, HwParcel _hidl_reply, int _hidl_flags) throws RemoteException {
            boolean _hidl_is_oneway;
            switch (_hidl_code) {
                case 1:
                    _hidl_is_oneway = (_hidl_flags & 1) != 0;
                    if (_hidl_is_oneway) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        boolean _hidl_out_success = startTemilService();
                        _hidl_reply.writeStatus(0);
                        _hidl_reply.writeBool(_hidl_out_success);
                        _hidl_reply.send();
                    }
                    break;
                case 2:
                    _hidl_index_0 = (_hidl_flags & 1) != 0 ? 1 : 0;
                    if (_hidl_index_0 != 1) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        String service = _hidl_request.readString();
                        serviceAlive(service);
                    }
                    break;
                case 3:
                    _hidl_is_oneway = (_hidl_flags & 1) != 0;
                    if (_hidl_is_oneway) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        ITemilCallback cb = ITemilCallback.asInterface(_hidl_request.readStrongBinder());
                        boolean _hidl_out_result = registerTemilCallback(cb);
                        _hidl_reply.writeStatus(0);
                        _hidl_reply.writeBool(_hidl_out_result);
                        _hidl_reply.send();
                    }
                    break;
                case 4:
                    _hidl_is_oneway = (_hidl_flags & 1) != 0;
                    if (_hidl_is_oneway) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        ITemilCallback cb2 = ITemilCallback.asInterface(_hidl_request.readStrongBinder());
                        boolean _hidl_out_result2 = unregisterTemilCallback(cb2);
                        _hidl_reply.writeStatus(0);
                        _hidl_reply.writeBool(_hidl_out_result2);
                        _hidl_reply.send();
                    }
                    break;
                case 5:
                    _hidl_is_oneway = (_hidl_flags & 1) != 0;
                    if (_hidl_is_oneway) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        ITemilCommonAllServiceCallback cb3 = ITemilCommonAllServiceCallback.asInterface(_hidl_request.readStrongBinder());
                        boolean _hidl_out_result3 = registerTemilCommonAllServiceCallback(cb3);
                        _hidl_reply.writeStatus(0);
                        _hidl_reply.writeBool(_hidl_out_result3);
                        _hidl_reply.send();
                    }
                    break;
                case 6:
                    _hidl_is_oneway = (_hidl_flags & 1) != 0;
                    if (_hidl_is_oneway) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        ITemilCommonAllServiceCallback cb4 = ITemilCommonAllServiceCallback.asInterface(_hidl_request.readStrongBinder());
                        boolean _hidl_out_result4 = unregisterTemilCommonAllServiceCallback(cb4);
                        _hidl_reply.writeStatus(0);
                        _hidl_reply.writeBool(_hidl_out_result4);
                        _hidl_reply.send();
                    }
                    break;
                case 7:
                    _hidl_is_oneway = (_hidl_flags & 1) != 0;
                    if (_hidl_is_oneway) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        ITemilCommonAllServiceNotification noti = ITemilCommonAllServiceNotification.asInterface(_hidl_request.readStrongBinder());
                        boolean _hidl_out_result5 = registerTemilCommonAllServiceNotification(noti);
                        _hidl_reply.writeStatus(0);
                        _hidl_reply.writeBool(_hidl_out_result5);
                        _hidl_reply.send();
                    }
                    break;
                case 8:
                    _hidl_is_oneway = (_hidl_flags & 1) != 0;
                    if (_hidl_is_oneway) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        ITemilCommonAllServiceNotification noti2 = ITemilCommonAllServiceNotification.asInterface(_hidl_request.readStrongBinder());
                        boolean _hidl_out_result6 = unregisterTemilCommonAllServiceNotification(noti2);
                        _hidl_reply.writeStatus(0);
                        _hidl_reply.writeBool(_hidl_out_result6);
                        _hidl_reply.send();
                    }
                    break;
                case 9:
                    _hidl_is_oneway = (_hidl_flags & 1) != 0;
                    if (_hidl_is_oneway) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        ITemilCommonPhoneServiceCallback cb5 = ITemilCommonPhoneServiceCallback.asInterface(_hidl_request.readStrongBinder());
                        boolean _hidl_out_result7 = registerTemilCommonPhoneServiceCallback(cb5);
                        _hidl_reply.writeStatus(0);
                        _hidl_reply.writeBool(_hidl_out_result7);
                        _hidl_reply.send();
                    }
                    break;
                case 10:
                    _hidl_is_oneway = (_hidl_flags & 1) != 0;
                    if (_hidl_is_oneway) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        ITemilCommonPhoneServiceCallback cb6 = ITemilCommonPhoneServiceCallback.asInterface(_hidl_request.readStrongBinder());
                        boolean _hidl_out_result8 = unregisterTemilCommonPhoneServiceCallback(cb6);
                        _hidl_reply.writeStatus(0);
                        _hidl_reply.writeBool(_hidl_out_result8);
                        _hidl_reply.send();
                    }
                    break;
                case 11:
                    _hidl_is_oneway = (_hidl_flags & 1) != 0;
                    if (_hidl_is_oneway) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        ITemilConnectivityServiceCallback cb7 = ITemilConnectivityServiceCallback.asInterface(_hidl_request.readStrongBinder());
                        boolean _hidl_out_result9 = registerTemilConnectivityServiceCallback(cb7);
                        _hidl_reply.writeStatus(0);
                        _hidl_reply.writeBool(_hidl_out_result9);
                        _hidl_reply.send();
                    }
                    break;
                case 12:
                    _hidl_is_oneway = (_hidl_flags & 1) != 0;
                    if (_hidl_is_oneway) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        ITemilConnectivityServiceCallback cb8 = ITemilConnectivityServiceCallback.asInterface(_hidl_request.readStrongBinder());
                        boolean _hidl_out_result10 = unregisterTemilConnectivityServiceCallback(cb8);
                        _hidl_reply.writeStatus(0);
                        _hidl_reply.writeBool(_hidl_out_result10);
                        _hidl_reply.send();
                    }
                    break;
                case 13:
                    _hidl_is_oneway = (_hidl_flags & 1) != 0;
                    if (_hidl_is_oneway) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        ITemilConnectivityServiceNotification cb9 = ITemilConnectivityServiceNotification.asInterface(_hidl_request.readStrongBinder());
                        boolean _hidl_out_result11 = registerTemilConnectivityServiceNotification(cb9);
                        _hidl_reply.writeStatus(0);
                        _hidl_reply.writeBool(_hidl_out_result11);
                        _hidl_reply.send();
                    }
                    break;
                case 14:
                    _hidl_is_oneway = (_hidl_flags & 1) != 0;
                    if (_hidl_is_oneway) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        ITemilConnectivityServiceNotification cb10 = ITemilConnectivityServiceNotification.asInterface(_hidl_request.readStrongBinder());
                        boolean _hidl_out_result12 = unregisterTemilConnectivityServiceNotification(cb10);
                        _hidl_reply.writeStatus(0);
                        _hidl_reply.writeBool(_hidl_out_result12);
                        _hidl_reply.send();
                    }
                    break;
                case 15:
                    _hidl_is_oneway = (_hidl_flags & 1) != 0;
                    if (_hidl_is_oneway) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        ITemilTelematicsServiceCallback cb11 = ITemilTelematicsServiceCallback.asInterface(_hidl_request.readStrongBinder());
                        boolean _hidl_out_result13 = registerTemilTelematicsServiceCallback(cb11);
                        _hidl_reply.writeStatus(0);
                        _hidl_reply.writeBool(_hidl_out_result13);
                        _hidl_reply.send();
                    }
                    break;
                case 16:
                    _hidl_is_oneway = (_hidl_flags & 1) != 0;
                    if (_hidl_is_oneway) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        ITemilTelematicsServiceCallback cb12 = ITemilTelematicsServiceCallback.asInterface(_hidl_request.readStrongBinder());
                        boolean _hidl_out_result14 = unregisterTemilTelematicsServiceCallback(cb12);
                        _hidl_reply.writeStatus(0);
                        _hidl_reply.writeBool(_hidl_out_result14);
                        _hidl_reply.send();
                    }
                    break;
                case 17:
                    _hidl_is_oneway = (_hidl_flags & 1) != 0;
                    if (_hidl_is_oneway) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        ITemilTelematicsServiceNotification cb13 = ITemilTelematicsServiceNotification.asInterface(_hidl_request.readStrongBinder());
                        boolean _hidl_out_result15 = registerTemilTelematicsServiceNotification(cb13);
                        _hidl_reply.writeStatus(0);
                        _hidl_reply.writeBool(_hidl_out_result15);
                        _hidl_reply.send();
                    }
                    break;
                case 18:
                    _hidl_is_oneway = (_hidl_flags & 1) != 0;
                    if (_hidl_is_oneway) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        ITemilTelematicsServiceNotification cb14 = ITemilTelematicsServiceNotification.asInterface(_hidl_request.readStrongBinder());
                        boolean _hidl_out_result16 = unregisterTemilTelematicsServiceNotification(cb14);
                        _hidl_reply.writeStatus(0);
                        _hidl_reply.writeBool(_hidl_out_result16);
                        _hidl_reply.send();
                    }
                    break;
                case 19:
                    _hidl_is_oneway = (_hidl_flags & 1) != 0;
                    if (_hidl_is_oneway) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        ITemilOTASoftwareDownloadServiceCallback cb15 = ITemilOTASoftwareDownloadServiceCallback.asInterface(_hidl_request.readStrongBinder());
                        boolean _hidl_out_result17 = registerTemilOTASoftwareDownloadServiceCallback(cb15);
                        _hidl_reply.writeStatus(0);
                        _hidl_reply.writeBool(_hidl_out_result17);
                        _hidl_reply.send();
                    }
                    break;
                case 20:
                    _hidl_is_oneway = (_hidl_flags & 1) != 0;
                    if (_hidl_is_oneway) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        ITemilOTASoftwareDownloadServiceCallback cb16 = ITemilOTASoftwareDownloadServiceCallback.asInterface(_hidl_request.readStrongBinder());
                        boolean _hidl_out_result18 = unregisterTemilOTASoftwareDownloadServiceCallback(cb16);
                        _hidl_reply.writeStatus(0);
                        _hidl_reply.writeBool(_hidl_out_result18);
                        _hidl_reply.send();
                    }
                    break;
                case 21:
                    _hidl_is_oneway = (_hidl_flags & 1) != 0;
                    if (_hidl_is_oneway) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        ITemilOTASoftwareDownloadServiceNotification cb17 = ITemilOTASoftwareDownloadServiceNotification.asInterface(_hidl_request.readStrongBinder());
                        boolean _hidl_out_result19 = registerTemilOTASoftwareDownloadServiceNotification(cb17);
                        _hidl_reply.writeStatus(0);
                        _hidl_reply.writeBool(_hidl_out_result19);
                        _hidl_reply.send();
                    }
                    break;
                case 22:
                    _hidl_is_oneway = (_hidl_flags & 1) != 0;
                    if (_hidl_is_oneway) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        ITemilOTASoftwareDownloadServiceNotification cb18 = ITemilOTASoftwareDownloadServiceNotification.asInterface(_hidl_request.readStrongBinder());
                        boolean _hidl_out_result20 = unregisterTemilOTASoftwareDownloadServiceNotification(cb18);
                        _hidl_reply.writeStatus(0);
                        _hidl_reply.writeBool(_hidl_out_result20);
                        _hidl_reply.send();
                    }
                    break;
                case 23:
                    _hidl_is_oneway = (_hidl_flags & 1) != 0;
                    if (_hidl_is_oneway) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        ITemilRVDCServiceCallback cb19 = ITemilRVDCServiceCallback.asInterface(_hidl_request.readStrongBinder());
                        boolean _hidl_out_result21 = registerTemilRVDCServiceCallback(cb19);
                        _hidl_reply.writeStatus(0);
                        _hidl_reply.writeBool(_hidl_out_result21);
                        _hidl_reply.send();
                    }
                    break;
                case 24:
                    _hidl_is_oneway = (_hidl_flags & 1) != 0;
                    if (_hidl_is_oneway) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        ITemilRVDCServiceCallback cb20 = ITemilRVDCServiceCallback.asInterface(_hidl_request.readStrongBinder());
                        boolean _hidl_out_result22 = unregisterTemilRVDCServiceCallback(cb20);
                        _hidl_reply.writeStatus(0);
                        _hidl_reply.writeBool(_hidl_out_result22);
                        _hidl_reply.send();
                    }
                    break;
                case 25:
                    _hidl_is_oneway = (_hidl_flags & 1) != 0;
                    if (_hidl_is_oneway) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        ITemilRVDCServiceNotification cb21 = ITemilRVDCServiceNotification.asInterface(_hidl_request.readStrongBinder());
                        boolean _hidl_out_result23 = registerTemilRVDCServiceNotification(cb21);
                        _hidl_reply.writeStatus(0);
                        _hidl_reply.writeBool(_hidl_out_result23);
                        _hidl_reply.send();
                    }
                    break;
                case 26:
                    _hidl_is_oneway = (_hidl_flags & 1) != 0;
                    if (_hidl_is_oneway) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        ITemilRVDCServiceNotification cb22 = ITemilRVDCServiceNotification.asInterface(_hidl_request.readStrongBinder());
                        boolean _hidl_out_result24 = unregisterTemilRVDCServiceNotification(cb22);
                        _hidl_reply.writeStatus(0);
                        _hidl_reply.writeBool(_hidl_out_result24);
                        _hidl_reply.send();
                    }
                    break;
                case 27:
                    _hidl_is_oneway = (_hidl_flags & 1) != 0;
                    if (_hidl_is_oneway) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        ITemmanagerCallback cb23 = ITemmanagerCallback.asInterface(_hidl_request.readStrongBinder());
                        boolean _hidl_out_result25 = registerTemmanagerCallback(cb23);
                        _hidl_reply.writeStatus(0);
                        _hidl_reply.writeBool(_hidl_out_result25);
                        _hidl_reply.send();
                    }
                    break;
                case 28:
                    _hidl_is_oneway = (_hidl_flags & 1) != 0;
                    if (_hidl_is_oneway) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        ITemmanagerCallback cb24 = ITemmanagerCallback.asInterface(_hidl_request.readStrongBinder());
                        boolean _hidl_out_result26 = unregisterTemmanagerCallback(cb24);
                        _hidl_reply.writeStatus(0);
                        _hidl_reply.writeBool(_hidl_out_result26);
                        _hidl_reply.send();
                    }
                    break;
                case 29:
                    _hidl_is_oneway = (_hidl_flags & 1) != 0;
                    if (_hidl_is_oneway) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        ITemmanagerNotification cb25 = ITemmanagerNotification.asInterface(_hidl_request.readStrongBinder());
                        boolean _hidl_out_result27 = registerTemmanagerNotification(cb25);
                        _hidl_reply.writeStatus(0);
                        _hidl_reply.writeBool(_hidl_out_result27);
                        _hidl_reply.send();
                    }
                    break;
                case 30:
                    _hidl_is_oneway = (_hidl_flags & 1) != 0;
                    if (_hidl_is_oneway) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        ITemmanagerNotification cb26 = ITemmanagerNotification.asInterface(_hidl_request.readStrongBinder());
                        boolean _hidl_out_result28 = unregisterTemmanagerNotification(cb26);
                        _hidl_reply.writeStatus(0);
                        _hidl_reply.writeBool(_hidl_out_result28);
                        _hidl_reply.send();
                    }
                    break;
                case 31:
                    _hidl_index_0 = (_hidl_flags & 1) != 0 ? 1 : 0;
                    if (_hidl_index_0 != 1) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        RequestFOTADownloadStatus();
                    }
                    break;
                case 32:
                    _hidl_index_0 = (_hidl_flags & 1) != 0 ? 1 : 0;
                    if (_hidl_index_0 != 1) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        RequestFOTAInstallResult();
                    }
                    break;
                case 33:
                    _hidl_index_0 = (_hidl_flags & 1) != 0 ? 1 : 0;
                    if (_hidl_index_0 != 1) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        RequestFOTASWInfo();
                    }
                    break;
                case 34:
                    _hidl_index_0 = (_hidl_flags & 1) != 0 ? 1 : 0;
                    if (_hidl_index_0 != 1) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        _FOTAUserConfirmation confirm = new _FOTAUserConfirmation();
                        confirm.readFromParcel(_hidl_request);
                        SetRequestFOTAUserConfirmation(confirm);
                    }
                    break;
                case 35:
                    _hidl_index_0 = (_hidl_flags & 1) != 0 ? 1 : 0;
                    if (_hidl_index_0 != 1) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        RequestTEM2Identification();
                    }
                    break;
                case 36:
                    _hidl_index_0 = (_hidl_flags & 1) != 0 ? 1 : 0;
                    if (_hidl_index_0 != 1) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        RequestVersionInformation();
                    }
                    break;
                case 37:
                    _hidl_index_0 = (_hidl_flags & 1) != 0 ? 1 : 0;
                    if (_hidl_index_0 != 1) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        SendNotificationVersionInformation();
                    }
                    break;
                case 38:
                    _hidl_index_0 = (_hidl_flags & 1) != 0 ? 1 : 0;
                    if (_hidl_index_0 != 1) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        _CallHandling handling = new _CallHandling();
                        handling.readFromParcel(_hidl_request);
                        SetRequestCallHandling(handling);
                    }
                    break;
                case 39:
                    _hidl_index_0 = (_hidl_flags & 1) != 0 ? 1 : 0;
                    if (_hidl_index_0 != 1) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        _FactoryDefaultRestore factory = new _FactoryDefaultRestore();
                        factory.readFromParcel(_hidl_request);
                        SetRequestFactoryDefaultRestore(factory);
                    }
                    break;
                case 40:
                    _hidl_index_0 = (_hidl_flags & 1) != 0 ? 1 : 0;
                    if (_hidl_index_0 != 1) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        RequestConnectivityInhibition();
                    }
                    break;
                case 41:
                    _hidl_index_0 = (_hidl_flags & 1) != 0 ? 1 : 0;
                    if (_hidl_index_0 != 1) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        _ConnectivityInhibition inhibition = new _ConnectivityInhibition();
                        inhibition.readFromParcel(_hidl_request);
                        SetRequestConnectivityInhibition(inhibition);
                    }
                    break;
                case 42:
                    _hidl_index_0 = (_hidl_flags & 1) != 0 ? 1 : 0;
                    if (_hidl_index_0 != 1) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        RequestInternetGateway();
                    }
                    break;
                case 43:
                    _hidl_index_0 = (_hidl_flags & 1) != 0 ? 1 : 0;
                    if (_hidl_index_0 != 1) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        _InternetGateway gateway = new _InternetGateway();
                        gateway.readFromParcel(_hidl_request);
                        SetRequestInternetGateway(gateway);
                    }
                    break;
                case 44:
                    _hidl_index_0 = (_hidl_flags & 1) != 0 ? 1 : 0;
                    if (_hidl_index_0 != 1) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        RequestMQTTConnectionStatus();
                    }
                    break;
                case 45:
                    _hidl_index_0 = (_hidl_flags & 1) != 0 ? 1 : 0;
                    if (_hidl_index_0 != 1) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        RequestSIMConnectionStatus();
                    }
                    break;
                case 46:
                    _hidl_index_0 = (_hidl_flags & 1) != 0 ? 1 : 0;
                    if (_hidl_index_0 != 1) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        RequestSOSStatus();
                    }
                    break;
                case 47:
                    _hidl_index_0 = (_hidl_flags & 1) != 0 ? 1 : 0;
                    if (_hidl_index_0 != 1) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        RequestPositionData();
                    }
                    break;
                case 48:
                    _hidl_index_0 = (_hidl_flags & 1) != 0 ? 1 : 0;
                    if (_hidl_index_0 != 1) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        RequestProvisioningStatus();
                    }
                    break;
                case 49:
                    _hidl_index_0 = (_hidl_flags & 1) != 0 ? 1 : 0;
                    if (_hidl_index_0 != 1) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        RequestRescueStatus();
                    }
                    break;
                case 50:
                    _hidl_index_0 = (_hidl_flags & 1) != 0 ? 1 : 0;
                    if (_hidl_index_0 != 1) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        RequestRescueStatusSubInfo();
                    }
                    break;
                case 51:
                    _hidl_index_0 = (_hidl_flags & 1) != 0 ? 1 : 0;
                    if (_hidl_index_0 != 1) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        _ServiceActivation activation = new _ServiceActivation();
                        activation.readFromParcel(_hidl_request);
                        SetRequestServiceActivation(activation);
                    }
                    break;
                case DiagnosticFloatSensorIndex.ABSOLUTE_THROTTLE_POSITION_C /* 52 */:
                    _hidl_index_0 = (_hidl_flags & 1) != 0 ? 1 : 0;
                    if (_hidl_index_0 != 1) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        RequestSubscriptionActivation();
                    }
                    break;
                case DiagnosticFloatSensorIndex.ACCELERATOR_PEDAL_POSITION_D /* 53 */:
                    _hidl_index_0 = (_hidl_flags & 1) != 0 ? 1 : 0;
                    if (_hidl_index_0 != 1) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        RequestTelematicSettings();
                    }
                    break;
                case DiagnosticFloatSensorIndex.ACCELERATOR_PEDAL_POSITION_E /* 54 */:
                    _hidl_index_0 = (_hidl_flags & 1) != 0 ? 1 : 0;
                    if (_hidl_index_0 != 1) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        _telemSetting telemSetting = new _telemSetting();
                        telemSetting.readFromParcel(_hidl_request);
                        SetRequestTelematicSettings(telemSetting);
                    }
                    break;
                case DiagnosticFloatSensorIndex.ACCELERATOR_PEDAL_POSITION_F /* 55 */:
                    _hidl_index_0 = (_hidl_flags & 1) != 0 ? 1 : 0;
                    if (_hidl_index_0 != 1) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        _UserPrivacySettings userPrivacySettings = new _UserPrivacySettings();
                        userPrivacySettings.readFromParcel(_hidl_request);
                        RequestUserPrivacySettings(userPrivacySettings);
                    }
                    break;
                case DiagnosticFloatSensorIndex.COMMANDED_THROTTLE_ACTUATOR /* 56 */:
                    _hidl_index_0 = (_hidl_flags & 1) != 0 ? 1 : 0;
                    if (_hidl_index_0 != 1) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        _UserPrivacySettings userPrivacySettings2 = new _UserPrivacySettings();
                        userPrivacySettings2.readFromParcel(_hidl_request);
                        SetRequestUserPrivacySettings(userPrivacySettings2);
                    }
                    break;
                case DiagnosticFloatSensorIndex.ETHANOL_FUEL_PERCENTAGE /* 57 */:
                    _hidl_index_0 = (_hidl_flags & 1) != 0 ? 1 : 0;
                    if (_hidl_index_0 != 1) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        int languageSetting = _hidl_request.readInt32();
                        SendNotificationLanguageSetting(languageSetting);
                    }
                    break;
                case DiagnosticFloatSensorIndex.ABSOLUTE_EVAPORATION_SYSTEM_VAPOR_PRESSURE /* 58 */:
                    _hidl_index_0 = (_hidl_flags & 1) != 0 ? 1 : 0;
                    if (_hidl_index_0 != 1) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        _UserOTASettings UserOTASettings = new _UserOTASettings();
                        UserOTASettings.readFromParcel(_hidl_request);
                        SendNotificationUserOTASettings(UserOTASettings);
                    }
                    break;
                case DiagnosticFloatSensorIndex.SHORT_TERM_SECONDARY_OXYGEN_SENSOR_TRIM_BANK1 /* 59 */:
                    _hidl_index_0 = (_hidl_flags & 1) != 0 ? 1 : 0;
                    if (_hidl_index_0 != 1) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        RequestRVDCAuthStatus();
                    }
                    break;
                case DiagnosticFloatSensorIndex.SHORT_TERM_SECONDARY_OXYGEN_SENSOR_TRIM_BANK2 /* 60 */:
                    _hidl_index_0 = (_hidl_flags & 1) != 0 ? 1 : 0;
                    if (_hidl_index_0 != 1) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        RequestRVDCAuthStatusUserUpdate();
                    }
                    break;
                case DiagnosticFloatSensorIndex.SHORT_TERM_SECONDARY_OXYGEN_SENSOR_TRIM_BANK3 /* 61 */:
                    _hidl_index_0 = (_hidl_flags & 1) != 0 ? 1 : 0;
                    if (_hidl_index_0 != 1) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        _RVDCAuthorizationStatus rvdcAuthStatus = new _RVDCAuthorizationStatus();
                        rvdcAuthStatus.readFromParcel(_hidl_request);
                        SetRequestRVDCAuthStatusUserUpdate(rvdcAuthStatus);
                    }
                    break;
                case DiagnosticFloatSensorIndex.SHORT_TERM_SECONDARY_OXYGEN_SENSOR_TRIM_BANK4 /* 62 */:
                    _hidl_index_0 = (_hidl_flags & 1) != 0 ? 1 : 0;
                    if (_hidl_index_0 != 1) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        boolean enabled = _hidl_request.readBool();
                        setEnabledLoopbackMode(enabled);
                    }
                    break;
                case DiagnosticFloatSensorIndex.LONG_TERM_SECONDARY_OXYGEN_SENSOR_TRIM_BANK1 /* 63 */:
                    _hidl_is_oneway = (_hidl_flags & 1) != 0;
                    if (_hidl_is_oneway) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        boolean _hidl_out_result29 = enabledLoopbackMode();
                        _hidl_reply.writeStatus(0);
                        _hidl_reply.writeBool(_hidl_out_result29);
                        _hidl_reply.send();
                    }
                    break;
                case 64:
                    _hidl_index_0 = (_hidl_flags & 1) != 0 ? 1 : 0;
                    if (_hidl_index_0 != 1) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        boolean enabled2 = _hidl_request.readBool();
                        setEnabledCallLoopbackMode(enabled2);
                    }
                    break;
                case DiagnosticFloatSensorIndex.LONG_TERM_SECONDARY_OXYGEN_SENSOR_TRIM_BANK3 /* 65 */:
                    _hidl_is_oneway = (_hidl_flags & 1) != 0;
                    if (_hidl_is_oneway) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        boolean _hidl_out_result30 = enabledCallLoopbackMode();
                        _hidl_reply.writeStatus(0);
                        _hidl_reply.writeBool(_hidl_out_result30);
                        _hidl_reply.send();
                    }
                    break;
                case DiagnosticFloatSensorIndex.LONG_TERM_SECONDARY_OXYGEN_SENSOR_TRIM_BANK4 /* 66 */:
                    _hidl_index_0 = (_hidl_flags & 1) != 0 ? 1 : 0;
                    if (_hidl_index_0 != 1) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        _CallStatus eCallStatus = new _CallStatus();
                        eCallStatus.readFromParcel(_hidl_request);
                        _CallStatus bCallStatus = new _CallStatus();
                        bCallStatus.readFromParcel(_hidl_request);
                        _CallStatus iCallStatus = new _CallStatus();
                        iCallStatus.readFromParcel(_hidl_request);
                        _CallStatus sdnCallStatus = new _CallStatus();
                        sdnCallStatus.readFromParcel(_hidl_request);
                        setXCallStatusForCallLoopbackMode(eCallStatus, bCallStatus, iCallStatus, sdnCallStatus);
                    }
                    break;
                case DiagnosticFloatSensorIndex.RELATIVE_ACCELERATOR_PEDAL_POSITION /* 67 */:
                    _hidl_index_0 = (_hidl_flags & 1) != 0 ? 1 : 0;
                    if (_hidl_index_0 != 1) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        registerXCallServiceCallbackForCallLoopback();
                    }
                    break;
                case DiagnosticFloatSensorIndex.HYBRID_BATTERY_PACK_REMAINING_LIFE /* 68 */:
                    _hidl_index_0 = (_hidl_flags & 1) != 0 ? 1 : 0;
                    if (_hidl_index_0 != 1) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        unregisterXCallServiceCallbackForCallLoopback();
                    }
                    break;
                case DiagnosticFloatSensorIndex.FUEL_INJECTION_TIMING /* 69 */:
                    _hidl_index_0 = (_hidl_flags & 1) != 0 ? 1 : 0;
                    if (_hidl_index_0 != 1) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        _SimpleVehiclePosition simpleVehiclePosition = new _SimpleVehiclePosition();
                        simpleVehiclePosition.readFromParcel(_hidl_request);
                        _DRVehiclePosition drVehiclePosition = new _DRVehiclePosition();
                        drVehiclePosition.readFromParcel(_hidl_request);
                        _GNSSData gnssData = new _GNSSData();
                        gnssData.readFromParcel(_hidl_request);
                        PushLMData(simpleVehiclePosition, drVehiclePosition, gnssData);
                    }
                    break;
                case 70:
                    _hidl_index_0 = (_hidl_flags & 1) != 0 ? 1 : 0;
                    if (_hidl_index_0 != 1) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        boolean uartEnabled = _hidl_request.readBool();
                        PushUartStatus(uartEnabled);
                    }
                    break;
                case 71:
                    _hidl_index_0 = (_hidl_flags & 1) != 0 ? 1 : 0;
                    if (_hidl_index_0 != 1) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        int arg_CarLocatorStatUploadEn = _hidl_request.readInt32();
                        setCarLocatorValue(arg_CarLocatorStatUploadEn);
                    }
                    break;
                case 72:
                    _hidl_index_0 = (_hidl_flags & 1) != 0 ? 1 : 0;
                    if (_hidl_index_0 != 1) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        getCarLocatorValue();
                    }
                    break;
                case 73:
                    _hidl_index_0 = (_hidl_flags & 1) != 0 ? 1 : 0;
                    if (_hidl_index_0 != 1) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        int arg_KeylockEn = _hidl_request.readInt32();
                        setKeylockValue(arg_KeylockEn);
                    }
                    break;
                case 74:
                    _hidl_index_0 = (_hidl_flags & 1) != 0 ? 1 : 0;
                    if (_hidl_index_0 != 1) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        getKeylockValue();
                    }
                    break;
                case 75:
                    _hidl_index_0 = (_hidl_flags & 1) != 0 ? 1 : 0;
                    if (_hidl_index_0 != 1) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        int arg_JournalLogUploadEn = _hidl_request.readInt32();
                        setJournalLogValue(arg_JournalLogUploadEn);
                    }
                    break;
                case 76:
                    _hidl_index_0 = (_hidl_flags & 1) != 0 ? 1 : 0;
                    if (_hidl_index_0 != 1) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        getJournalLogValue();
                    }
                    break;
                case 77:
                    _hidl_index_0 = (_hidl_flags & 1) != 0 ? 1 : 0;
                    if (_hidl_index_0 != 1) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        boolean MenuEn = _hidl_request.readBool();
                        setIsShowLynkAndCoServiceMenu(MenuEn);
                    }
                    break;
                case 78:
                    _hidl_index_0 = (_hidl_flags & 1) != 0 ? 1 : 0;
                    if (_hidl_index_0 != 1) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        getSettingValues();
                    }
                    break;
                case 79:
                    _hidl_index_0 = (_hidl_flags & 1) != 0 ? 1 : 0;
                    if (_hidl_index_0 != 1) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ITemil.kInterfaceName);
                        getProvisioningStatus();
                    }
                    break;
                default:
                    switch (_hidl_code) {
                        case 256067662:
                            _hidl_is_oneway = (_hidl_flags & 1) != 0;
                            if (_hidl_is_oneway) {
                                _hidl_reply.writeStatus(Integer.MIN_VALUE);
                                _hidl_reply.send();
                            } else {
                                _hidl_request.enforceInterface(IBase.kInterfaceName);
                                ArrayList<String> _hidl_out_descriptors = interfaceChain();
                                _hidl_reply.writeStatus(0);
                                _hidl_reply.writeStringVector(_hidl_out_descriptors);
                                _hidl_reply.send();
                            }
                            break;
                        case 256131655:
                            _hidl_is_oneway = (_hidl_flags & 1) != 0;
                            if (_hidl_is_oneway) {
                                _hidl_reply.writeStatus(Integer.MIN_VALUE);
                                _hidl_reply.send();
                            } else {
                                _hidl_request.enforceInterface(IBase.kInterfaceName);
                                _hidl_reply.writeStatus(0);
                                _hidl_reply.send();
                            }
                            break;
                        case 256136003:
                            _hidl_is_oneway = (_hidl_flags & 1) != 0;
                            if (_hidl_is_oneway) {
                                _hidl_reply.writeStatus(Integer.MIN_VALUE);
                                _hidl_reply.send();
                            } else {
                                _hidl_request.enforceInterface(IBase.kInterfaceName);
                                String _hidl_out_descriptor = interfaceDescriptor();
                                _hidl_reply.writeStatus(0);
                                _hidl_reply.writeString(_hidl_out_descriptor);
                                _hidl_reply.send();
                            }
                            break;
                        case 256398152:
                            _hidl_is_oneway = (_hidl_flags & 1) != 0;
                            if (_hidl_is_oneway) {
                                _hidl_reply.writeStatus(Integer.MIN_VALUE);
                                _hidl_reply.send();
                            } else {
                                _hidl_request.enforceInterface(IBase.kInterfaceName);
                                ArrayList<byte[]> _hidl_out_hashchain = getHashChain();
                                _hidl_reply.writeStatus(0);
                                HwBlob _hidl_blob = new HwBlob(16);
                                int _hidl_vec_size = _hidl_out_hashchain.size();
                                _hidl_blob.putInt32(8L, _hidl_vec_size);
                                _hidl_blob.putBool(12L, false);
                                HwBlob childBlob = new HwBlob(_hidl_vec_size * 32);
                                while (_hidl_index_0 < _hidl_vec_size) {
                                    long _hidl_array_offset_1 = _hidl_index_0 * 32;
                                    childBlob.putInt8Array(_hidl_array_offset_1, _hidl_out_hashchain.get(_hidl_index_0));
                                    _hidl_index_0++;
                                }
                                _hidl_blob.putBlob(0L, childBlob);
                                _hidl_reply.writeBuffer(_hidl_blob);
                                _hidl_reply.send();
                            }
                            break;
                        case 256462420:
                            _hidl_index_0 = (_hidl_flags & 1) != 0 ? 1 : 0;
                            if (_hidl_index_0 != 1) {
                                _hidl_reply.writeStatus(Integer.MIN_VALUE);
                                _hidl_reply.send();
                            } else {
                                _hidl_request.enforceInterface(IBase.kInterfaceName);
                                setHALInstrumentation();
                            }
                            break;
                        case 256660548:
                            _hidl_index_0 = (_hidl_flags & 1) != 0 ? 1 : 0;
                            if (_hidl_index_0 != 0) {
                                _hidl_reply.writeStatus(Integer.MIN_VALUE);
                                _hidl_reply.send();
                            }
                            break;
                        case 256921159:
                            _hidl_is_oneway = (_hidl_flags & 1) != 0;
                            if (_hidl_is_oneway) {
                                _hidl_reply.writeStatus(Integer.MIN_VALUE);
                                _hidl_reply.send();
                            } else {
                                _hidl_request.enforceInterface(IBase.kInterfaceName);
                                ping();
                                _hidl_reply.writeStatus(0);
                                _hidl_reply.send();
                            }
                            break;
                        case 257049926:
                            _hidl_is_oneway = (_hidl_flags & 1) != 0;
                            if (_hidl_is_oneway) {
                                _hidl_reply.writeStatus(Integer.MIN_VALUE);
                                _hidl_reply.send();
                            } else {
                                _hidl_request.enforceInterface(IBase.kInterfaceName);
                                DebugInfo _hidl_out_info = getDebugInfo();
                                _hidl_reply.writeStatus(0);
                                _hidl_out_info.writeToParcel(_hidl_reply);
                                _hidl_reply.send();
                            }
                            break;
                        case 257120595:
                            _hidl_index_0 = (_hidl_flags & 1) != 0 ? 1 : 0;
                            if (_hidl_index_0 != 1) {
                                _hidl_reply.writeStatus(Integer.MIN_VALUE);
                                _hidl_reply.send();
                            } else {
                                _hidl_request.enforceInterface(IBase.kInterfaceName);
                                notifySyspropsChanged();
                            }
                            break;
                        case 257250372:
                            _hidl_index_0 = (_hidl_flags & 1) != 0 ? 1 : 0;
                            if (_hidl_index_0 != 0) {
                                _hidl_reply.writeStatus(Integer.MIN_VALUE);
                                _hidl_reply.send();
                            }
                            break;
                    }
                    break;
            }
        }
    }
}
