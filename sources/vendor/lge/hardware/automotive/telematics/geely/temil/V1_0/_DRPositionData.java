package vendor.lge.hardware.automotive.telematics.geely.temil.V1_0;

import android.os.HidlSupport;
import android.os.HwBlob;
import android.os.HwParcel;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class _DRPositionData {
    public int day;
    public int drDistance;
    public int drType;
    public int fixType;
    public int hdopX10;
    public int heading;
    public int hour;
    public int latitude;
    public int longitude;
    public int minute;
    public int month;
    public int noValidData;
    public int numSat;
    public int second;
    public int speedKmph;
    public int year;

    public final boolean equals(Object otherObject) {
        if (this == otherObject) {
            return true;
        }
        if (otherObject == null || otherObject.getClass() != _DRPositionData.class) {
            return false;
        }
        _DRPositionData other = (_DRPositionData) otherObject;
        if (this.noValidData == other.noValidData && this.longitude == other.longitude && this.latitude == other.latitude && this.heading == other.heading && this.speedKmph == other.speedKmph && this.hdopX10 == other.hdopX10 && this.numSat == other.numSat && this.year == other.year && this.month == other.month && this.day == other.day && this.hour == other.hour && this.minute == other.minute && this.second == other.second && this.fixType == other.fixType && this.drType == other.drType && this.drDistance == other.drDistance) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.noValidData))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.longitude))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.latitude))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.heading))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.speedKmph))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.hdopX10))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.numSat))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.year))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.month))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.day))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.hour))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.minute))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.second))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.fixType))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.drType))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.drDistance))));
    }

    public final String toString() {
        return "{.noValidData = " + this.noValidData + ", .longitude = " + this.longitude + ", .latitude = " + this.latitude + ", .heading = " + this.heading + ", .speedKmph = " + this.speedKmph + ", .hdopX10 = " + this.hdopX10 + ", .numSat = " + this.numSat + ", .year = " + this.year + ", .month = " + this.month + ", .day = " + this.day + ", .hour = " + this.hour + ", .minute = " + this.minute + ", .second = " + this.second + ", .fixType = " + this.fixType + ", .drType = " + this.drType + ", .drDistance = " + this.drDistance + "}";
    }

    public final void readFromParcel(HwParcel parcel) {
        HwBlob blob = parcel.readBuffer(64L);
        readEmbeddedFromParcel(parcel, blob, 0L);
    }

    public static final ArrayList<_DRPositionData> readVectorFromParcel(HwParcel parcel) {
        ArrayList<_DRPositionData> _hidl_vec = new ArrayList<>();
        HwBlob _hidl_blob = parcel.readBuffer(16L);
        int _hidl_vec_size = _hidl_blob.getInt32(8L);
        HwBlob childBlob = parcel.readEmbeddedBuffer(_hidl_vec_size * 64, _hidl_blob.handle(), 0L, true);
        _hidl_vec.clear();
        for (int _hidl_index_0 = 0; _hidl_index_0 < _hidl_vec_size; _hidl_index_0++) {
            _DRPositionData _hidl_vec_element = new _DRPositionData();
            _hidl_vec_element.readEmbeddedFromParcel(parcel, childBlob, _hidl_index_0 * 64);
            _hidl_vec.add(_hidl_vec_element);
        }
        return _hidl_vec;
    }

    public final void readEmbeddedFromParcel(HwParcel parcel, HwBlob _hidl_blob, long _hidl_offset) {
        this.noValidData = _hidl_blob.getInt32(0 + _hidl_offset);
        this.longitude = _hidl_blob.getInt32(4 + _hidl_offset);
        this.latitude = _hidl_blob.getInt32(8 + _hidl_offset);
        this.heading = _hidl_blob.getInt32(12 + _hidl_offset);
        this.speedKmph = _hidl_blob.getInt32(16 + _hidl_offset);
        this.hdopX10 = _hidl_blob.getInt32(20 + _hidl_offset);
        this.numSat = _hidl_blob.getInt32(24 + _hidl_offset);
        this.year = _hidl_blob.getInt32(28 + _hidl_offset);
        this.month = _hidl_blob.getInt32(32 + _hidl_offset);
        this.day = _hidl_blob.getInt32(36 + _hidl_offset);
        this.hour = _hidl_blob.getInt32(40 + _hidl_offset);
        this.minute = _hidl_blob.getInt32(44 + _hidl_offset);
        this.second = _hidl_blob.getInt32(48 + _hidl_offset);
        this.fixType = _hidl_blob.getInt32(52 + _hidl_offset);
        this.drType = _hidl_blob.getInt32(56 + _hidl_offset);
        this.drDistance = _hidl_blob.getInt32(60 + _hidl_offset);
    }

    public final void writeToParcel(HwParcel parcel) {
        HwBlob _hidl_blob = new HwBlob(64);
        writeEmbeddedToBlob(_hidl_blob, 0L);
        parcel.writeBuffer(_hidl_blob);
    }

    public static final void writeVectorToParcel(HwParcel parcel, ArrayList<_DRPositionData> _hidl_vec) {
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
        _hidl_blob.putInt32(0 + _hidl_offset, this.noValidData);
        _hidl_blob.putInt32(4 + _hidl_offset, this.longitude);
        _hidl_blob.putInt32(8 + _hidl_offset, this.latitude);
        _hidl_blob.putInt32(12 + _hidl_offset, this.heading);
        _hidl_blob.putInt32(16 + _hidl_offset, this.speedKmph);
        _hidl_blob.putInt32(20 + _hidl_offset, this.hdopX10);
        _hidl_blob.putInt32(24 + _hidl_offset, this.numSat);
        _hidl_blob.putInt32(28 + _hidl_offset, this.year);
        _hidl_blob.putInt32(32 + _hidl_offset, this.month);
        _hidl_blob.putInt32(36 + _hidl_offset, this.day);
        _hidl_blob.putInt32(40 + _hidl_offset, this.hour);
        _hidl_blob.putInt32(44 + _hidl_offset, this.minute);
        _hidl_blob.putInt32(48 + _hidl_offset, this.second);
        _hidl_blob.putInt32(52 + _hidl_offset, this.fixType);
        _hidl_blob.putInt32(56 + _hidl_offset, this.drType);
        _hidl_blob.putInt32(60 + _hidl_offset, this.drDistance);
    }
}
