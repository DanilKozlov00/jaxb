package vendor.lge.hardware.automotive.telematics.geely.temil.V1_0;

import android.os.HidlSupport;
import android.os.HwBlob;
import android.os.HwParcel;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class _FOTAInstallInformation {
    public boolean result;
    public String fromVersion = new String();
    public String toVersion = new String();

    public final boolean equals(Object otherObject) {
        if (this == otherObject) {
            return true;
        }
        if (otherObject == null || otherObject.getClass() != _FOTAInstallInformation.class) {
            return false;
        }
        _FOTAInstallInformation other = (_FOTAInstallInformation) otherObject;
        if (this.result == other.result && HidlSupport.deepEquals(this.fromVersion, other.fromVersion) && HidlSupport.deepEquals(this.toVersion, other.toVersion)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(HidlSupport.deepHashCode(Boolean.valueOf(this.result))), Integer.valueOf(HidlSupport.deepHashCode(this.fromVersion)), Integer.valueOf(HidlSupport.deepHashCode(this.toVersion)));
    }

    public final String toString() {
        return "{.result = " + this.result + ", .fromVersion = " + this.fromVersion + ", .toVersion = " + this.toVersion + "}";
    }

    public final void readFromParcel(HwParcel parcel) {
        HwBlob blob = parcel.readBuffer(40L);
        readEmbeddedFromParcel(parcel, blob, 0L);
    }

    public static final ArrayList<_FOTAInstallInformation> readVectorFromParcel(HwParcel parcel) {
        ArrayList<_FOTAInstallInformation> _hidl_vec = new ArrayList<>();
        HwBlob _hidl_blob = parcel.readBuffer(16L);
        int _hidl_vec_size = _hidl_blob.getInt32(8L);
        HwBlob childBlob = parcel.readEmbeddedBuffer(_hidl_vec_size * 40, _hidl_blob.handle(), 0L, true);
        _hidl_vec.clear();
        for (int _hidl_index_0 = 0; _hidl_index_0 < _hidl_vec_size; _hidl_index_0++) {
            _FOTAInstallInformation _hidl_vec_element = new _FOTAInstallInformation();
            _hidl_vec_element.readEmbeddedFromParcel(parcel, childBlob, _hidl_index_0 * 40);
            _hidl_vec.add(_hidl_vec_element);
        }
        return _hidl_vec;
    }

    public final void readEmbeddedFromParcel(HwParcel parcel, HwBlob _hidl_blob, long _hidl_offset) {
        this.result = _hidl_blob.getBool(_hidl_offset + 0);
        this.fromVersion = _hidl_blob.getString(_hidl_offset + 8);
        parcel.readEmbeddedBuffer(this.fromVersion.getBytes().length + 1, _hidl_blob.handle(), _hidl_offset + 8 + 0, false);
        this.toVersion = _hidl_blob.getString(_hidl_offset + 24);
        parcel.readEmbeddedBuffer(this.toVersion.getBytes().length + 1, _hidl_blob.handle(), _hidl_offset + 24 + 0, false);
    }

    public final void writeToParcel(HwParcel parcel) {
        HwBlob _hidl_blob = new HwBlob(40);
        writeEmbeddedToBlob(_hidl_blob, 0L);
        parcel.writeBuffer(_hidl_blob);
    }

    public static final void writeVectorToParcel(HwParcel parcel, ArrayList<_FOTAInstallInformation> _hidl_vec) {
        HwBlob _hidl_blob = new HwBlob(16);
        int _hidl_vec_size = _hidl_vec.size();
        _hidl_blob.putInt32(8L, _hidl_vec_size);
        _hidl_blob.putBool(12L, false);
        HwBlob childBlob = new HwBlob(_hidl_vec_size * 40);
        for (int _hidl_index_0 = 0; _hidl_index_0 < _hidl_vec_size; _hidl_index_0++) {
            _hidl_vec.get(_hidl_index_0).writeEmbeddedToBlob(childBlob, _hidl_index_0 * 40);
        }
        _hidl_blob.putBlob(0L, childBlob);
        parcel.writeBuffer(_hidl_blob);
    }

    public final void writeEmbeddedToBlob(HwBlob _hidl_blob, long _hidl_offset) {
        _hidl_blob.putBool(0 + _hidl_offset, this.result);
        _hidl_blob.putString(8 + _hidl_offset, this.fromVersion);
        _hidl_blob.putString(24 + _hidl_offset, this.toVersion);
    }
}
