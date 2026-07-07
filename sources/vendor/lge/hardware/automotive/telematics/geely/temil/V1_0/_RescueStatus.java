package vendor.lge.hardware.automotive.telematics.geely.temil.V1_0;

import android.os.HidlSupport;
import android.os.HwBlob;
import android.os.HwParcel;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class _RescueStatus {
    public int backupAudioStatus;
    public final _CallStatus eCallStatus = new _CallStatus();
    public final _CallStatus bCallStatus = new _CallStatus();
    public final _CallStatus iCallStatus = new _CallStatus();
    public final _CallStatus sdnCallStatus = new _CallStatus();

    public final boolean equals(Object otherObject) {
        if (this == otherObject) {
            return true;
        }
        if (otherObject == null || otherObject.getClass() != _RescueStatus.class) {
            return false;
        }
        _RescueStatus other = (_RescueStatus) otherObject;
        if (HidlSupport.deepEquals(this.eCallStatus, other.eCallStatus) && HidlSupport.deepEquals(this.bCallStatus, other.bCallStatus) && HidlSupport.deepEquals(this.iCallStatus, other.iCallStatus) && HidlSupport.deepEquals(this.sdnCallStatus, other.sdnCallStatus) && this.backupAudioStatus == other.backupAudioStatus) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(HidlSupport.deepHashCode(this.eCallStatus)), Integer.valueOf(HidlSupport.deepHashCode(this.bCallStatus)), Integer.valueOf(HidlSupport.deepHashCode(this.iCallStatus)), Integer.valueOf(HidlSupport.deepHashCode(this.sdnCallStatus)), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.backupAudioStatus))));
    }

    public final String toString() {
        return "{.eCallStatus = " + this.eCallStatus + ", .bCallStatus = " + this.bCallStatus + ", .iCallStatus = " + this.iCallStatus + ", .sdnCallStatus = " + this.sdnCallStatus + ", .backupAudioStatus = " + this.backupAudioStatus + "}";
    }

    public final void readFromParcel(HwParcel parcel) {
        HwBlob blob = parcel.readBuffer(148L);
        readEmbeddedFromParcel(parcel, blob, 0L);
    }

    public static final ArrayList<_RescueStatus> readVectorFromParcel(HwParcel parcel) {
        ArrayList<_RescueStatus> _hidl_vec = new ArrayList<>();
        HwBlob _hidl_blob = parcel.readBuffer(16L);
        int _hidl_vec_size = _hidl_blob.getInt32(8L);
        HwBlob childBlob = parcel.readEmbeddedBuffer(_hidl_vec_size * 148, _hidl_blob.handle(), 0L, true);
        _hidl_vec.clear();
        for (int _hidl_index_0 = 0; _hidl_index_0 < _hidl_vec_size; _hidl_index_0++) {
            _RescueStatus _hidl_vec_element = new _RescueStatus();
            _hidl_vec_element.readEmbeddedFromParcel(parcel, childBlob, _hidl_index_0 * 148);
            _hidl_vec.add(_hidl_vec_element);
        }
        return _hidl_vec;
    }

    public final void readEmbeddedFromParcel(HwParcel parcel, HwBlob _hidl_blob, long _hidl_offset) {
        this.eCallStatus.readEmbeddedFromParcel(parcel, _hidl_blob, 0 + _hidl_offset);
        this.bCallStatus.readEmbeddedFromParcel(parcel, _hidl_blob, 36 + _hidl_offset);
        this.iCallStatus.readEmbeddedFromParcel(parcel, _hidl_blob, 72 + _hidl_offset);
        this.sdnCallStatus.readEmbeddedFromParcel(parcel, _hidl_blob, 108 + _hidl_offset);
        this.backupAudioStatus = _hidl_blob.getInt32(144 + _hidl_offset);
    }

    public final void writeToParcel(HwParcel parcel) {
        HwBlob _hidl_blob = new HwBlob(148);
        writeEmbeddedToBlob(_hidl_blob, 0L);
        parcel.writeBuffer(_hidl_blob);
    }

    public static final void writeVectorToParcel(HwParcel parcel, ArrayList<_RescueStatus> _hidl_vec) {
        HwBlob _hidl_blob = new HwBlob(16);
        int _hidl_vec_size = _hidl_vec.size();
        _hidl_blob.putInt32(8L, _hidl_vec_size);
        _hidl_blob.putBool(12L, false);
        HwBlob childBlob = new HwBlob(_hidl_vec_size * 148);
        for (int _hidl_index_0 = 0; _hidl_index_0 < _hidl_vec_size; _hidl_index_0++) {
            _hidl_vec.get(_hidl_index_0).writeEmbeddedToBlob(childBlob, _hidl_index_0 * 148);
        }
        _hidl_blob.putBlob(0L, childBlob);
        parcel.writeBuffer(_hidl_blob);
    }

    public final void writeEmbeddedToBlob(HwBlob _hidl_blob, long _hidl_offset) {
        this.eCallStatus.writeEmbeddedToBlob(_hidl_blob, 0 + _hidl_offset);
        this.bCallStatus.writeEmbeddedToBlob(_hidl_blob, 36 + _hidl_offset);
        this.iCallStatus.writeEmbeddedToBlob(_hidl_blob, 72 + _hidl_offset);
        this.sdnCallStatus.writeEmbeddedToBlob(_hidl_blob, 108 + _hidl_offset);
        _hidl_blob.putInt32(144 + _hidl_offset, this.backupAudioStatus);
    }
}
