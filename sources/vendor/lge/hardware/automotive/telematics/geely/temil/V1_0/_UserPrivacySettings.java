package vendor.lge.hardware.automotive.telematics.geely.temil.V1_0;

import android.os.HidlSupport;
import android.os.HwBlob;
import android.os.HwParcel;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class _UserPrivacySettings {
    public boolean carLocatorStatUploadEn;
    public boolean carStatUploadEn;
    public boolean journalLogUploadEn;
    public boolean locationServicesEn;
    public boolean remoteStatusUploadEn;
    public int settingIndex;
    public boolean simConnectEn;

    public final boolean equals(Object otherObject) {
        if (this == otherObject) {
            return true;
        }
        if (otherObject == null || otherObject.getClass() != _UserPrivacySettings.class) {
            return false;
        }
        _UserPrivacySettings other = (_UserPrivacySettings) otherObject;
        if (this.carStatUploadEn == other.carStatUploadEn && this.locationServicesEn == other.locationServicesEn && this.carLocatorStatUploadEn == other.carLocatorStatUploadEn && this.journalLogUploadEn == other.journalLogUploadEn && this.simConnectEn == other.simConnectEn && this.remoteStatusUploadEn == other.remoteStatusUploadEn && this.settingIndex == other.settingIndex) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(HidlSupport.deepHashCode(Boolean.valueOf(this.carStatUploadEn))), Integer.valueOf(HidlSupport.deepHashCode(Boolean.valueOf(this.locationServicesEn))), Integer.valueOf(HidlSupport.deepHashCode(Boolean.valueOf(this.carLocatorStatUploadEn))), Integer.valueOf(HidlSupport.deepHashCode(Boolean.valueOf(this.journalLogUploadEn))), Integer.valueOf(HidlSupport.deepHashCode(Boolean.valueOf(this.simConnectEn))), Integer.valueOf(HidlSupport.deepHashCode(Boolean.valueOf(this.remoteStatusUploadEn))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.settingIndex))));
    }

    public final String toString() {
        return "{.carStatUploadEn = " + this.carStatUploadEn + ", .locationServicesEn = " + this.locationServicesEn + ", .carLocatorStatUploadEn = " + this.carLocatorStatUploadEn + ", .journalLogUploadEn = " + this.journalLogUploadEn + ", .simConnectEn = " + this.simConnectEn + ", .remoteStatusUploadEn = " + this.remoteStatusUploadEn + ", .settingIndex = " + this.settingIndex + "}";
    }

    public final void readFromParcel(HwParcel parcel) {
        HwBlob blob = parcel.readBuffer(12L);
        readEmbeddedFromParcel(parcel, blob, 0L);
    }

    public static final ArrayList<_UserPrivacySettings> readVectorFromParcel(HwParcel parcel) {
        ArrayList<_UserPrivacySettings> _hidl_vec = new ArrayList<>();
        HwBlob _hidl_blob = parcel.readBuffer(16L);
        int _hidl_vec_size = _hidl_blob.getInt32(8L);
        HwBlob childBlob = parcel.readEmbeddedBuffer(_hidl_vec_size * 12, _hidl_blob.handle(), 0L, true);
        _hidl_vec.clear();
        for (int _hidl_index_0 = 0; _hidl_index_0 < _hidl_vec_size; _hidl_index_0++) {
            _UserPrivacySettings _hidl_vec_element = new _UserPrivacySettings();
            _hidl_vec_element.readEmbeddedFromParcel(parcel, childBlob, _hidl_index_0 * 12);
            _hidl_vec.add(_hidl_vec_element);
        }
        return _hidl_vec;
    }

    public final void readEmbeddedFromParcel(HwParcel parcel, HwBlob _hidl_blob, long _hidl_offset) {
        this.carStatUploadEn = _hidl_blob.getBool(0 + _hidl_offset);
        this.locationServicesEn = _hidl_blob.getBool(1 + _hidl_offset);
        this.carLocatorStatUploadEn = _hidl_blob.getBool(2 + _hidl_offset);
        this.journalLogUploadEn = _hidl_blob.getBool(3 + _hidl_offset);
        this.simConnectEn = _hidl_blob.getBool(4 + _hidl_offset);
        this.remoteStatusUploadEn = _hidl_blob.getBool(5 + _hidl_offset);
        this.settingIndex = _hidl_blob.getInt32(8 + _hidl_offset);
    }

    public final void writeToParcel(HwParcel parcel) {
        HwBlob _hidl_blob = new HwBlob(12);
        writeEmbeddedToBlob(_hidl_blob, 0L);
        parcel.writeBuffer(_hidl_blob);
    }

    public static final void writeVectorToParcel(HwParcel parcel, ArrayList<_UserPrivacySettings> _hidl_vec) {
        HwBlob _hidl_blob = new HwBlob(16);
        int _hidl_vec_size = _hidl_vec.size();
        _hidl_blob.putInt32(8L, _hidl_vec_size);
        _hidl_blob.putBool(12L, false);
        HwBlob childBlob = new HwBlob(_hidl_vec_size * 12);
        for (int _hidl_index_0 = 0; _hidl_index_0 < _hidl_vec_size; _hidl_index_0++) {
            _hidl_vec.get(_hidl_index_0).writeEmbeddedToBlob(childBlob, _hidl_index_0 * 12);
        }
        _hidl_blob.putBlob(0L, childBlob);
        parcel.writeBuffer(_hidl_blob);
    }

    public final void writeEmbeddedToBlob(HwBlob _hidl_blob, long _hidl_offset) {
        _hidl_blob.putBool(0 + _hidl_offset, this.carStatUploadEn);
        _hidl_blob.putBool(1 + _hidl_offset, this.locationServicesEn);
        _hidl_blob.putBool(2 + _hidl_offset, this.carLocatorStatUploadEn);
        _hidl_blob.putBool(3 + _hidl_offset, this.journalLogUploadEn);
        _hidl_blob.putBool(4 + _hidl_offset, this.simConnectEn);
        _hidl_blob.putBool(5 + _hidl_offset, this.remoteStatusUploadEn);
        _hidl_blob.putInt32(8 + _hidl_offset, this.settingIndex);
    }
}
