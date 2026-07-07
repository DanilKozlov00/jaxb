package vendor.lge.hardware.automotive.telematics.geely.temil.V1_0;

import android.os.HidlSupport;
import android.os.HwBlob;
import android.os.HwParcel;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class _DRRawData {
    public int aLat1;
    public int aLat1Qf1;
    public int aLgt1;
    public int aLgt1Qf1;
    public int day;
    public int gearIndcn;
    public int hour;
    public int minute;
    public int month;
    public int second;
    public int timeOfWeek;
    public int weekNumber;
    public int whlCircum;
    public int whlRotToothCntrFrntLe;
    public int whlRotToothCntrFrntRi;
    public int whlRotToothCntrReLe;
    public int whlRotToothCntrReRi;
    public int year;

    public final boolean equals(Object otherObject) {
        if (this == otherObject) {
            return true;
        }
        if (otherObject == null || otherObject.getClass() != _DRRawData.class) {
            return false;
        }
        _DRRawData other = (_DRRawData) otherObject;
        if (this.year == other.year && this.month == other.month && this.day == other.day && this.hour == other.hour && this.minute == other.minute && this.second == other.second && this.weekNumber == other.weekNumber && this.timeOfWeek == other.timeOfWeek && this.whlRotToothCntrFrntLe == other.whlRotToothCntrFrntLe && this.whlRotToothCntrFrntRi == other.whlRotToothCntrFrntRi && this.whlRotToothCntrReLe == other.whlRotToothCntrReLe && this.whlRotToothCntrReRi == other.whlRotToothCntrReRi && this.whlCircum == other.whlCircum && this.aLat1 == other.aLat1 && this.aLat1Qf1 == other.aLat1Qf1 && this.aLgt1 == other.aLgt1 && this.aLgt1Qf1 == other.aLgt1Qf1 && this.gearIndcn == other.gearIndcn) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.year))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.month))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.day))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.hour))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.minute))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.second))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.weekNumber))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.timeOfWeek))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.whlRotToothCntrFrntLe))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.whlRotToothCntrFrntRi))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.whlRotToothCntrReLe))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.whlRotToothCntrReRi))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.whlCircum))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.aLat1))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.aLat1Qf1))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.aLgt1))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.aLgt1Qf1))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.gearIndcn))));
    }

    public final String toString() {
        return "{.year = " + this.year + ", .month = " + this.month + ", .day = " + this.day + ", .hour = " + this.hour + ", .minute = " + this.minute + ", .second = " + this.second + ", .weekNumber = " + this.weekNumber + ", .timeOfWeek = " + this.timeOfWeek + ", .whlRotToothCntrFrntLe = " + this.whlRotToothCntrFrntLe + ", .whlRotToothCntrFrntRi = " + this.whlRotToothCntrFrntRi + ", .whlRotToothCntrReLe = " + this.whlRotToothCntrReLe + ", .whlRotToothCntrReRi = " + this.whlRotToothCntrReRi + ", .whlCircum = " + this.whlCircum + ", .aLat1 = " + this.aLat1 + ", .aLat1Qf1 = " + this.aLat1Qf1 + ", .aLgt1 = " + this.aLgt1 + ", .aLgt1Qf1 = " + this.aLgt1Qf1 + ", .gearIndcn = " + this.gearIndcn + "}";
    }

    public final void readFromParcel(HwParcel parcel) {
        HwBlob blob = parcel.readBuffer(72L);
        readEmbeddedFromParcel(parcel, blob, 0L);
    }

    public static final ArrayList<_DRRawData> readVectorFromParcel(HwParcel parcel) {
        ArrayList<_DRRawData> _hidl_vec = new ArrayList<>();
        HwBlob _hidl_blob = parcel.readBuffer(16L);
        int _hidl_vec_size = _hidl_blob.getInt32(8L);
        HwBlob childBlob = parcel.readEmbeddedBuffer(_hidl_vec_size * 72, _hidl_blob.handle(), 0L, true);
        _hidl_vec.clear();
        for (int _hidl_index_0 = 0; _hidl_index_0 < _hidl_vec_size; _hidl_index_0++) {
            _DRRawData _hidl_vec_element = new _DRRawData();
            _hidl_vec_element.readEmbeddedFromParcel(parcel, childBlob, _hidl_index_0 * 72);
            _hidl_vec.add(_hidl_vec_element);
        }
        return _hidl_vec;
    }

    public final void readEmbeddedFromParcel(HwParcel parcel, HwBlob _hidl_blob, long _hidl_offset) {
        this.year = _hidl_blob.getInt32(0 + _hidl_offset);
        this.month = _hidl_blob.getInt32(4 + _hidl_offset);
        this.day = _hidl_blob.getInt32(8 + _hidl_offset);
        this.hour = _hidl_blob.getInt32(12 + _hidl_offset);
        this.minute = _hidl_blob.getInt32(16 + _hidl_offset);
        this.second = _hidl_blob.getInt32(20 + _hidl_offset);
        this.weekNumber = _hidl_blob.getInt32(24 + _hidl_offset);
        this.timeOfWeek = _hidl_blob.getInt32(28 + _hidl_offset);
        this.whlRotToothCntrFrntLe = _hidl_blob.getInt32(32 + _hidl_offset);
        this.whlRotToothCntrFrntRi = _hidl_blob.getInt32(36 + _hidl_offset);
        this.whlRotToothCntrReLe = _hidl_blob.getInt32(40 + _hidl_offset);
        this.whlRotToothCntrReRi = _hidl_blob.getInt32(44 + _hidl_offset);
        this.whlCircum = _hidl_blob.getInt32(48 + _hidl_offset);
        this.aLat1 = _hidl_blob.getInt32(52 + _hidl_offset);
        this.aLat1Qf1 = _hidl_blob.getInt32(56 + _hidl_offset);
        this.aLgt1 = _hidl_blob.getInt32(60 + _hidl_offset);
        this.aLgt1Qf1 = _hidl_blob.getInt32(64 + _hidl_offset);
        this.gearIndcn = _hidl_blob.getInt32(68 + _hidl_offset);
    }

    public final void writeToParcel(HwParcel parcel) {
        HwBlob _hidl_blob = new HwBlob(72);
        writeEmbeddedToBlob(_hidl_blob, 0L);
        parcel.writeBuffer(_hidl_blob);
    }

    public static final void writeVectorToParcel(HwParcel parcel, ArrayList<_DRRawData> _hidl_vec) {
        HwBlob _hidl_blob = new HwBlob(16);
        int _hidl_vec_size = _hidl_vec.size();
        _hidl_blob.putInt32(8L, _hidl_vec_size);
        _hidl_blob.putBool(12L, false);
        HwBlob childBlob = new HwBlob(_hidl_vec_size * 72);
        for (int _hidl_index_0 = 0; _hidl_index_0 < _hidl_vec_size; _hidl_index_0++) {
            _hidl_vec.get(_hidl_index_0).writeEmbeddedToBlob(childBlob, _hidl_index_0 * 72);
        }
        _hidl_blob.putBlob(0L, childBlob);
        parcel.writeBuffer(_hidl_blob);
    }

    public final void writeEmbeddedToBlob(HwBlob _hidl_blob, long _hidl_offset) {
        _hidl_blob.putInt32(0 + _hidl_offset, this.year);
        _hidl_blob.putInt32(4 + _hidl_offset, this.month);
        _hidl_blob.putInt32(8 + _hidl_offset, this.day);
        _hidl_blob.putInt32(12 + _hidl_offset, this.hour);
        _hidl_blob.putInt32(16 + _hidl_offset, this.minute);
        _hidl_blob.putInt32(20 + _hidl_offset, this.second);
        _hidl_blob.putInt32(24 + _hidl_offset, this.weekNumber);
        _hidl_blob.putInt32(28 + _hidl_offset, this.timeOfWeek);
        _hidl_blob.putInt32(32 + _hidl_offset, this.whlRotToothCntrFrntLe);
        _hidl_blob.putInt32(36 + _hidl_offset, this.whlRotToothCntrFrntRi);
        _hidl_blob.putInt32(40 + _hidl_offset, this.whlRotToothCntrReLe);
        _hidl_blob.putInt32(44 + _hidl_offset, this.whlRotToothCntrReRi);
        _hidl_blob.putInt32(48 + _hidl_offset, this.whlCircum);
        _hidl_blob.putInt32(52 + _hidl_offset, this.aLat1);
        _hidl_blob.putInt32(56 + _hidl_offset, this.aLat1Qf1);
        _hidl_blob.putInt32(60 + _hidl_offset, this.aLgt1);
        _hidl_blob.putInt32(64 + _hidl_offset, this.aLgt1Qf1);
        _hidl_blob.putInt32(68 + _hidl_offset, this.gearIndcn);
    }
}
