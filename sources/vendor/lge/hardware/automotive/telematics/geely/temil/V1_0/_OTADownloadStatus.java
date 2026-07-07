package vendor.lge.hardware.automotive.telematics.geely.temil.V1_0;

import android.os.HidlSupport;
import android.os.HwBlob;
import android.os.HwParcel;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class _OTADownloadStatus {
    public String installationOrder = new String();
    public int statusId;
    public int statusType;

    public final boolean equals(Object otherObject) {
        if (this == otherObject) {
            return true;
        }
        if (otherObject == null || otherObject.getClass() != _OTADownloadStatus.class) {
            return false;
        }
        _OTADownloadStatus other = (_OTADownloadStatus) otherObject;
        if (this.statusId == other.statusId && this.statusType == other.statusType && HidlSupport.deepEquals(this.installationOrder, other.installationOrder)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.statusId))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.statusType))), Integer.valueOf(HidlSupport.deepHashCode(this.installationOrder)));
    }

    public final String toString() {
        return "{.statusId = " + this.statusId + ", .statusType = " + this.statusType + ", .installationOrder = " + this.installationOrder + "}";
    }

    public final void readFromParcel(HwParcel parcel) {
        HwBlob blob = parcel.readBuffer(24L);
        readEmbeddedFromParcel(parcel, blob, 0L);
    }

    public static final ArrayList<_OTADownloadStatus> readVectorFromParcel(HwParcel parcel) {
        ArrayList<_OTADownloadStatus> _hidl_vec = new ArrayList<>();
        HwBlob _hidl_blob = parcel.readBuffer(16L);
        int _hidl_vec_size = _hidl_blob.getInt32(8L);
        HwBlob childBlob = parcel.readEmbeddedBuffer(_hidl_vec_size * 24, _hidl_blob.handle(), 0L, true);
        _hidl_vec.clear();
        for (int _hidl_index_0 = 0; _hidl_index_0 < _hidl_vec_size; _hidl_index_0++) {
            _OTADownloadStatus _hidl_vec_element = new _OTADownloadStatus();
            _hidl_vec_element.readEmbeddedFromParcel(parcel, childBlob, _hidl_index_0 * 24);
            _hidl_vec.add(_hidl_vec_element);
        }
        return _hidl_vec;
    }

    public final void readEmbeddedFromParcel(HwParcel parcel, HwBlob _hidl_blob, long _hidl_offset) {
        this.statusId = _hidl_blob.getInt32(_hidl_offset + 0);
        this.statusType = _hidl_blob.getInt32(_hidl_offset + 4);
        this.installationOrder = _hidl_blob.getString(_hidl_offset + 8);
        parcel.readEmbeddedBuffer(this.installationOrder.getBytes().length + 1, _hidl_blob.handle(), _hidl_offset + 8 + 0, false);
    }

    public final void writeToParcel(HwParcel parcel) {
        HwBlob _hidl_blob = new HwBlob(24);
        writeEmbeddedToBlob(_hidl_blob, 0L);
        parcel.writeBuffer(_hidl_blob);
    }

    public static final void writeVectorToParcel(HwParcel parcel, ArrayList<_OTADownloadStatus> _hidl_vec) {
        HwBlob _hidl_blob = new HwBlob(16);
        int _hidl_vec_size = _hidl_vec.size();
        _hidl_blob.putInt32(8L, _hidl_vec_size);
        _hidl_blob.putBool(12L, false);
        HwBlob childBlob = new HwBlob(_hidl_vec_size * 24);
        for (int _hidl_index_0 = 0; _hidl_index_0 < _hidl_vec_size; _hidl_index_0++) {
            _hidl_vec.get(_hidl_index_0).writeEmbeddedToBlob(childBlob, _hidl_index_0 * 24);
        }
        _hidl_blob.putBlob(0L, childBlob);
        parcel.writeBuffer(_hidl_blob);
    }

    public final void writeEmbeddedToBlob(HwBlob _hidl_blob, long _hidl_offset) {
        _hidl_blob.putInt32(0 + _hidl_offset, this.statusId);
        _hidl_blob.putInt32(4 + _hidl_offset, this.statusType);
        _hidl_blob.putString(8 + _hidl_offset, this.installationOrder);
    }
}
