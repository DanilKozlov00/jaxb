package vendor.lge.hardware.automotive.telematics.geely.temil.V1_0;

import android.os.HidlSupport;
import android.os.HwBlob;
import android.os.HwParcel;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class _TEM2Identification {
    public String imei = new String();
    public String wifiMac = new String();
    public String serialNr = new String();
    public String tem2IccId = new String();

    public final boolean equals(Object otherObject) {
        if (this == otherObject) {
            return true;
        }
        if (otherObject == null || otherObject.getClass() != _TEM2Identification.class) {
            return false;
        }
        _TEM2Identification other = (_TEM2Identification) otherObject;
        if (HidlSupport.deepEquals(this.imei, other.imei) && HidlSupport.deepEquals(this.wifiMac, other.wifiMac) && HidlSupport.deepEquals(this.serialNr, other.serialNr) && HidlSupport.deepEquals(this.tem2IccId, other.tem2IccId)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(HidlSupport.deepHashCode(this.imei)), Integer.valueOf(HidlSupport.deepHashCode(this.wifiMac)), Integer.valueOf(HidlSupport.deepHashCode(this.serialNr)), Integer.valueOf(HidlSupport.deepHashCode(this.tem2IccId)));
    }

    public final String toString() {
        return "{.imei = " + this.imei + ", .wifiMac = " + this.wifiMac + ", .serialNr = " + this.serialNr + ", .tem2IccId = " + this.tem2IccId + "}";
    }

    public final void readFromParcel(HwParcel parcel) {
        HwBlob blob = parcel.readBuffer(64L);
        readEmbeddedFromParcel(parcel, blob, 0L);
    }

    public static final ArrayList<_TEM2Identification> readVectorFromParcel(HwParcel parcel) {
        ArrayList<_TEM2Identification> _hidl_vec = new ArrayList<>();
        HwBlob _hidl_blob = parcel.readBuffer(16L);
        int _hidl_vec_size = _hidl_blob.getInt32(8L);
        HwBlob childBlob = parcel.readEmbeddedBuffer(_hidl_vec_size * 64, _hidl_blob.handle(), 0L, true);
        _hidl_vec.clear();
        for (int _hidl_index_0 = 0; _hidl_index_0 < _hidl_vec_size; _hidl_index_0++) {
            _TEM2Identification _hidl_vec_element = new _TEM2Identification();
            _hidl_vec_element.readEmbeddedFromParcel(parcel, childBlob, _hidl_index_0 * 64);
            _hidl_vec.add(_hidl_vec_element);
        }
        return _hidl_vec;
    }

    public final void readEmbeddedFromParcel(HwParcel parcel, HwBlob _hidl_blob, long _hidl_offset) {
        this.imei = _hidl_blob.getString(_hidl_offset + 0);
        parcel.readEmbeddedBuffer(this.imei.getBytes().length + 1, _hidl_blob.handle(), _hidl_offset + 0 + 0, false);
        this.wifiMac = _hidl_blob.getString(_hidl_offset + 16);
        parcel.readEmbeddedBuffer(this.wifiMac.getBytes().length + 1, _hidl_blob.handle(), _hidl_offset + 16 + 0, false);
        this.serialNr = _hidl_blob.getString(_hidl_offset + 32);
        parcel.readEmbeddedBuffer(this.serialNr.getBytes().length + 1, _hidl_blob.handle(), _hidl_offset + 32 + 0, false);
        this.tem2IccId = _hidl_blob.getString(_hidl_offset + 48);
        parcel.readEmbeddedBuffer(this.tem2IccId.getBytes().length + 1, _hidl_blob.handle(), _hidl_offset + 48 + 0, false);
    }

    public final void writeToParcel(HwParcel parcel) {
        HwBlob _hidl_blob = new HwBlob(64);
        writeEmbeddedToBlob(_hidl_blob, 0L);
        parcel.writeBuffer(_hidl_blob);
    }

    public static final void writeVectorToParcel(HwParcel parcel, ArrayList<_TEM2Identification> _hidl_vec) {
        HwBlob _hidl_blob = new HwBlob(16);
        int _hidl_vec_size = _hidl_vec.size();
        _hidl_blob.putInt32(8L, _hidl_vec_size);
        _hidl_blob.putBool(12L, false);
        HwBlob childBlob = new HwBlob(_hidl_vec_size * 64);
        for (int _hidl_index_0 = 0; _hidl_index_0 < _hidl_vec_size; _hidl_index_0++) {
            _hidl_vec.get(_hidl_index_0).writeEmbeddedToBlob(childBlob, _hidl_index_0 * 64);
        }
        _hidl_blob.putBlob(0L, childBlob);
        parcel.writeBuffer(_hidl_blob);
    }

    public final void writeEmbeddedToBlob(HwBlob _hidl_blob, long _hidl_offset) {
        _hidl_blob.putString(0 + _hidl_offset, this.imei);
        _hidl_blob.putString(16 + _hidl_offset, this.wifiMac);
        _hidl_blob.putString(32 + _hidl_offset, this.serialNr);
        _hidl_blob.putString(48 + _hidl_offset, this.tem2IccId);
    }
}
