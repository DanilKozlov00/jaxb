package vendor.lge.hardware.automotive.persistence.geely.V1_0;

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
public interface ICarConfigDB extends IBase {
    public static final String kInterfaceName = "vendor.lge.hardware.automotive.persistence.geely@1.0::ICarConfigDB";

    @FunctionalInterface
    public interface getCallback {
        void onValues(int i, String str);
    }

    @Override // android.hidl.base.V1_0.IBase, android.os.IHwInterface
    IHwBinder asBinder();

    String debugDump() throws RemoteException;

    void get(String str, getCallback getcallback) throws RemoteException;

    @Override // android.hidl.base.V1_0.IBase
    DebugInfo getDebugInfo() throws RemoteException;

    @Override // android.hidl.base.V1_0.IBase
    ArrayList<byte[]> getHashChain() throws RemoteException;

    ArrayList<DBItem> getItems(ArrayList<String> arrayList) throws RemoteException;

    boolean hasValidDatabase() throws RemoteException;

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

    boolean set(String str, String str2) throws RemoteException;

    @Override // android.hidl.base.V1_0.IBase
    void setHALInstrumentation() throws RemoteException;

    ArrayList<KeyStatus> setItems(ArrayList<KeyValue> arrayList) throws RemoteException;

    @Override // android.hidl.base.V1_0.IBase
    boolean unlinkToDeath(IHwBinder.DeathRecipient deathRecipient) throws RemoteException;

    static ICarConfigDB asInterface(IHwBinder binder) {
        if (binder == null) {
            return null;
        }
        IHwInterface iface = binder.queryLocalInterface(kInterfaceName);
        if (iface != null && (iface instanceof ICarConfigDB)) {
            return (ICarConfigDB) iface;
        }
        ICarConfigDB proxy = new Proxy(binder);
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

    static ICarConfigDB castFrom(IHwInterface iface) {
        if (iface == null) {
            return null;
        }
        return asInterface(iface.asBinder());
    }

    static ICarConfigDB getService(String serviceName, boolean retry) throws RemoteException {
        return asInterface(HwBinder.getService(kInterfaceName, serviceName, retry));
    }

    static ICarConfigDB getService(boolean retry) throws RemoteException {
        return getService("default", retry);
    }

    static ICarConfigDB getService(String serviceName) throws RemoteException {
        return asInterface(HwBinder.getService(kInterfaceName, serviceName));
    }

    static ICarConfigDB getService() throws RemoteException {
        return getService("default");
    }

    public static final class Proxy implements ICarConfigDB {
        private IHwBinder mRemote;

        public Proxy(IHwBinder remote) {
            this.mRemote = (IHwBinder) Objects.requireNonNull(remote);
        }

        @Override // vendor.lge.hardware.automotive.persistence.geely.V1_0.ICarConfigDB, android.hidl.base.V1_0.IBase, android.os.IHwInterface
        public IHwBinder asBinder() {
            return this.mRemote;
        }

        public String toString() {
            try {
                return interfaceDescriptor() + "@Proxy";
            } catch (RemoteException e) {
                return "[class or subclass of vendor.lge.hardware.automotive.persistence.geely@1.0::ICarConfigDB]@Proxy";
            }
        }

        public final boolean equals(Object other) {
            return HidlSupport.interfacesEqual(this, other);
        }

        public final int hashCode() {
            return asBinder().hashCode();
        }

        @Override // vendor.lge.hardware.automotive.persistence.geely.V1_0.ICarConfigDB
        public boolean hasValidDatabase() throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ICarConfigDB.kInterfaceName);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(1, _hidl_request, _hidl_reply, 0);
                _hidl_reply.verifySuccess();
                _hidl_request.releaseTemporaryStorage();
                boolean _hidl_out_valid = _hidl_reply.readBool();
                return _hidl_out_valid;
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.persistence.geely.V1_0.ICarConfigDB
        public void get(String itemName, getCallback _hidl_cb) throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ICarConfigDB.kInterfaceName);
            _hidl_request.writeString(itemName);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(2, _hidl_request, _hidl_reply, 0);
                _hidl_reply.verifySuccess();
                _hidl_request.releaseTemporaryStorage();
                int _hidl_out_status = _hidl_reply.readInt32();
                String _hidl_out_value = _hidl_reply.readString();
                _hidl_cb.onValues(_hidl_out_status, _hidl_out_value);
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.persistence.geely.V1_0.ICarConfigDB
        public ArrayList<DBItem> getItems(ArrayList<String> itemNames) throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ICarConfigDB.kInterfaceName);
            _hidl_request.writeStringVector(itemNames);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(3, _hidl_request, _hidl_reply, 0);
                _hidl_reply.verifySuccess();
                _hidl_request.releaseTemporaryStorage();
                ArrayList<DBItem> _hidl_out_values = DBItem.readVectorFromParcel(_hidl_reply);
                return _hidl_out_values;
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.persistence.geely.V1_0.ICarConfigDB
        public boolean set(String itemName, String value) throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ICarConfigDB.kInterfaceName);
            _hidl_request.writeString(itemName);
            _hidl_request.writeString(value);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(4, _hidl_request, _hidl_reply, 0);
                _hidl_reply.verifySuccess();
                _hidl_request.releaseTemporaryStorage();
                boolean _hidl_out_valid = _hidl_reply.readBool();
                return _hidl_out_valid;
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.persistence.geely.V1_0.ICarConfigDB
        public ArrayList<KeyStatus> setItems(ArrayList<KeyValue> items) throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ICarConfigDB.kInterfaceName);
            KeyValue.writeVectorToParcel(_hidl_request, items);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(5, _hidl_request, _hidl_reply, 0);
                _hidl_reply.verifySuccess();
                _hidl_request.releaseTemporaryStorage();
                ArrayList<KeyStatus> _hidl_out_status = KeyStatus.readVectorFromParcel(_hidl_reply);
                return _hidl_out_status;
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.persistence.geely.V1_0.ICarConfigDB
        public String debugDump() throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ICarConfigDB.kInterfaceName);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(6, _hidl_request, _hidl_reply, 0);
                _hidl_reply.verifySuccess();
                _hidl_request.releaseTemporaryStorage();
                String _hidl_out_s = _hidl_reply.readString();
                return _hidl_out_s;
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.lge.hardware.automotive.persistence.geely.V1_0.ICarConfigDB, android.hidl.base.V1_0.IBase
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

        @Override // vendor.lge.hardware.automotive.persistence.geely.V1_0.ICarConfigDB, android.hidl.base.V1_0.IBase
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

        @Override // vendor.lge.hardware.automotive.persistence.geely.V1_0.ICarConfigDB, android.hidl.base.V1_0.IBase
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

        @Override // vendor.lge.hardware.automotive.persistence.geely.V1_0.ICarConfigDB, android.hidl.base.V1_0.IBase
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

        @Override // vendor.lge.hardware.automotive.persistence.geely.V1_0.ICarConfigDB, android.hidl.base.V1_0.IBase
        public boolean linkToDeath(IHwBinder.DeathRecipient recipient, long cookie) throws RemoteException {
            return this.mRemote.linkToDeath(recipient, cookie);
        }

        @Override // vendor.lge.hardware.automotive.persistence.geely.V1_0.ICarConfigDB, android.hidl.base.V1_0.IBase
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

        @Override // vendor.lge.hardware.automotive.persistence.geely.V1_0.ICarConfigDB, android.hidl.base.V1_0.IBase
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

        @Override // vendor.lge.hardware.automotive.persistence.geely.V1_0.ICarConfigDB, android.hidl.base.V1_0.IBase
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

        @Override // vendor.lge.hardware.automotive.persistence.geely.V1_0.ICarConfigDB, android.hidl.base.V1_0.IBase
        public boolean unlinkToDeath(IHwBinder.DeathRecipient recipient) throws RemoteException {
            return this.mRemote.unlinkToDeath(recipient);
        }
    }

    public static abstract class Stub extends HwBinder implements ICarConfigDB {
        @Override // vendor.lge.hardware.automotive.persistence.geely.V1_0.ICarConfigDB, android.hidl.base.V1_0.IBase, android.os.IHwInterface
        public IHwBinder asBinder() {
            return this;
        }

        @Override // vendor.lge.hardware.automotive.persistence.geely.V1_0.ICarConfigDB, android.hidl.base.V1_0.IBase
        public final ArrayList<String> interfaceChain() {
            return new ArrayList<>(Arrays.asList(ICarConfigDB.kInterfaceName, IBase.kInterfaceName));
        }

        @Override // vendor.lge.hardware.automotive.persistence.geely.V1_0.ICarConfigDB, android.hidl.base.V1_0.IBase
        public final String interfaceDescriptor() {
            return ICarConfigDB.kInterfaceName;
        }

        @Override // vendor.lge.hardware.automotive.persistence.geely.V1_0.ICarConfigDB, android.hidl.base.V1_0.IBase
        public final ArrayList<byte[]> getHashChain() {
            return new ArrayList<>(Arrays.asList(new byte[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new byte[]{-67, -38, -74, 24, 77, 122, 52, 109, -90, -96, 125, -64, -126, -116, -15, -102, 105, 111, 76, -86, 54, 17, -59, 31, 46, 20, 86, 90, 20, -76, 15, -39}));
        }

        @Override // vendor.lge.hardware.automotive.persistence.geely.V1_0.ICarConfigDB, android.hidl.base.V1_0.IBase
        public final void setHALInstrumentation() {
        }

        @Override // android.os.IHwBinder, android.hardware.automotive.vehicle.V2_0.IVehicle, android.hidl.base.V1_0.IBase
        public final boolean linkToDeath(IHwBinder.DeathRecipient recipient, long cookie) {
            return true;
        }

        @Override // vendor.lge.hardware.automotive.persistence.geely.V1_0.ICarConfigDB, android.hidl.base.V1_0.IBase
        public final void ping() {
        }

        @Override // vendor.lge.hardware.automotive.persistence.geely.V1_0.ICarConfigDB, android.hidl.base.V1_0.IBase
        public final DebugInfo getDebugInfo() {
            DebugInfo info = new DebugInfo();
            info.pid = HidlSupport.getPidIfSharable();
            info.ptr = 0L;
            info.arch = 0;
            return info;
        }

        @Override // vendor.lge.hardware.automotive.persistence.geely.V1_0.ICarConfigDB, android.hidl.base.V1_0.IBase
        public final void notifySyspropsChanged() {
            HwBinder.enableInstrumentation();
        }

        @Override // android.os.IHwBinder, android.hardware.automotive.vehicle.V2_0.IVehicle, android.hidl.base.V1_0.IBase
        public final boolean unlinkToDeath(IHwBinder.DeathRecipient recipient) {
            return true;
        }

        @Override // android.os.IHwBinder
        public IHwInterface queryLocalInterface(String descriptor) {
            if (ICarConfigDB.kInterfaceName.equals(descriptor)) {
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
        public void onTransact(int _hidl_code, HwParcel _hidl_request, final HwParcel _hidl_reply, int _hidl_flags) throws RemoteException {
            boolean _hidl_is_oneway;
            switch (_hidl_code) {
                case 1:
                    _hidl_is_oneway = (_hidl_flags & 1) != 0;
                    if (_hidl_is_oneway) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ICarConfigDB.kInterfaceName);
                        boolean _hidl_out_valid = hasValidDatabase();
                        _hidl_reply.writeStatus(0);
                        _hidl_reply.writeBool(_hidl_out_valid);
                        _hidl_reply.send();
                    }
                    break;
                case 2:
                    _hidl_index_0 = (_hidl_flags & 1) != 0 ? 1 : 0;
                    if (_hidl_index_0 != 0) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ICarConfigDB.kInterfaceName);
                        String itemName = _hidl_request.readString();
                        get(itemName, new getCallback() { // from class: vendor.lge.hardware.automotive.persistence.geely.V1_0.ICarConfigDB.Stub.1
                            @Override // vendor.lge.hardware.automotive.persistence.geely.V1_0.ICarConfigDB.getCallback
                            public void onValues(int status, String value) {
                                _hidl_reply.writeStatus(0);
                                _hidl_reply.writeInt32(status);
                                _hidl_reply.writeString(value);
                                _hidl_reply.send();
                            }
                        });
                    }
                    break;
                case 3:
                    _hidl_is_oneway = (_hidl_flags & 1) != 0;
                    if (_hidl_is_oneway) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ICarConfigDB.kInterfaceName);
                        ArrayList<String> itemNames = _hidl_request.readStringVector();
                        ArrayList<DBItem> _hidl_out_values = getItems(itemNames);
                        _hidl_reply.writeStatus(0);
                        DBItem.writeVectorToParcel(_hidl_reply, _hidl_out_values);
                        _hidl_reply.send();
                    }
                    break;
                case 4:
                    _hidl_is_oneway = (_hidl_flags & 1) != 0;
                    if (_hidl_is_oneway) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ICarConfigDB.kInterfaceName);
                        String itemName2 = _hidl_request.readString();
                        String value = _hidl_request.readString();
                        boolean _hidl_out_valid2 = set(itemName2, value);
                        _hidl_reply.writeStatus(0);
                        _hidl_reply.writeBool(_hidl_out_valid2);
                        _hidl_reply.send();
                    }
                    break;
                case 5:
                    _hidl_is_oneway = (_hidl_flags & 1) != 0;
                    if (_hidl_is_oneway) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ICarConfigDB.kInterfaceName);
                        ArrayList<KeyValue> items = KeyValue.readVectorFromParcel(_hidl_request);
                        ArrayList<KeyStatus> _hidl_out_status = setItems(items);
                        _hidl_reply.writeStatus(0);
                        KeyStatus.writeVectorToParcel(_hidl_reply, _hidl_out_status);
                        _hidl_reply.send();
                    }
                    break;
                case 6:
                    _hidl_is_oneway = (_hidl_flags & 1) != 0;
                    if (_hidl_is_oneway) {
                        _hidl_reply.writeStatus(Integer.MIN_VALUE);
                        _hidl_reply.send();
                    } else {
                        _hidl_request.enforceInterface(ICarConfigDB.kInterfaceName);
                        String _hidl_out_s = debugDump();
                        _hidl_reply.writeStatus(0);
                        _hidl_reply.writeString(_hidl_out_s);
                        _hidl_reply.send();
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
