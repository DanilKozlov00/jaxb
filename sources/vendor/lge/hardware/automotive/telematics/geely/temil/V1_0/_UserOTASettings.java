package vendor.lge.hardware.automotive.telematics.geely.temil.V1_0;

import android.os.HidlSupport;
import android.os.HwBlob;
import android.os.HwParcel;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class _UserOTASettings {
    public boolean autoDownload;
    public boolean autoInstallation;
    public boolean autoSync;
    public boolean otaSetting;

    public final boolean equals(Object otherObject) {
        if (this == otherObject) {
            return true;
        }
        if (otherObject == null || otherObject.getClass() != _UserOTASettings.class) {
            return false;
        }
        _UserOTASettings other = (_UserOTASettings) otherObject;
        if (this.otaSetting == other.otaSetting && this.autoSync == other.autoSync && this.autoDownload == other.autoDownload && this.autoInstallation == other.autoInstallation) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(HidlSupport.deepHashCode(Boolean.valueOf(this.otaSetting))), Integer.valueOf(HidlSupport.deepHashCode(Boolean.valueOf(this.autoSync))), Integer.valueOf(HidlSupport.deepHashCode(Boolean.valueOf(this.autoDownload))), Integer.valueOf(HidlSupport.deepHashCode(Boolean.valueOf(this.autoInstallation))));
    }

    public final String toString() {
        return "{.otaSetting = " + this.otaSetting + ", .autoSync = " + this.autoSync + ", .autoDownload = " + this.autoDownload + ", .autoInstallation = " + this.autoInstallation + "}";
    }

    public final void readFromParcel(HwParcel parcel) {
        HwBlob blob = parcel.readBuffer(4L);
        readEmbeddedFromParcel(parcel, blob, 0L);
    }

    public static final ArrayList<_UserOTASettings> readVectorFromParcel(HwParcel parcel) {
        ArrayList<_UserOTASettings> _hidl_vec = new ArrayList<>();
        HwBlob _hidl_blob = parcel.readBuffer(16L);
        int _hidl_vec_size = _hidl_blob.getInt32(8L);
        HwBlob childBlob = parcel.readEmbeddedBuffer(_hidl_vec_size * 4, _hidl_blob.handle(), 0L, true);
        _hidl_vec.clear();
        for (int _hidl_index_0 = 0; _hidl_index_0 < _hidl_vec_size; _hidl_index_0++) {
            _UserOTASettings _hidl_vec_element = new _UserOTASettings();
            _hidl_vec_element.readEmbeddedFromParcel(parcel, childBlob, _hidl_index_0 * 4);
            _hidl_vec.add(_hidl_vec_element);
        }
        return _hidl_vec;
    }

    public final void readEmbeddedFromParcel(HwParcel parcel, HwBlob _hidl_blob, long _hidl_offset) {
        this.otaSetting = _hidl_blob.getBool(0 + _hidl_offset);
        this.autoSync = _hidl_blob.getBool(1 + _hidl_offset);
        this.autoDownload = _hidl_blob.getBool(2 + _hidl_offset);
        this.autoInstallation = _hidl_blob.getBool(3 + _hidl_offset);
    }

    public final void writeToParcel(HwParcel parcel) {
        HwBlob _hidl_blob = new HwBlob(4);
        writeEmbeddedToBlob(_hidl_blob, 0L);
        parcel.writeBuffer(_hidl_blob);
    }

    public static final void writeVectorToParcel(HwParcel parcel, ArrayList<_UserOTASettings> _hidl_vec) {
        HwBlob _hidl_blob = new HwBlob(16);
        int _hidl_vec_size = _hidl_vec.size();
        _hidl_blob.putInt32(8L, _hidl_vec_size);
        _hidl_blob.putBool(12L, false);
        HwBlob childBlob = new HwBlob(_hidl_vec_size * 4);
        for (int _hidl_index_0 = 0; _hidl_index_0 < _hidl_vec_size; _hidl_index_0++) {
            _hidl_vec.get(_hidl_index_0).writeEmbeddedToBlob(childBlob, _hidl_index_0 * 4);
        }
        _hidl_blob.putBlob(0L, childBlob);
        parcel.writeBuffer(_hidl_blob);
    }

    public final void writeEmbeddedToBlob(HwBlob _hidl_blob, long _hidl_offset) {
        _hidl_blob.putBool(0 + _hidl_offset, this.otaSetting);
        _hidl_blob.putBool(1 + _hidl_offset, this.autoSync);
        _hidl_blob.putBool(2 + _hidl_offset, this.autoDownload);
        _hidl_blob.putBool(3 + _hidl_offset, this.autoInstallation);
    }
}
