package vendor.lge.hardware.automotive.telematics.geely.temil.V1_0;

import android.os.HidlSupport;
import android.os.HwBlob;
import android.os.HwParcel;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class _GNSSPositionData {
    public int altitude;
    public int azimuthAngle;
    public int day;
    public boolean dgpsIsUsed;
    public int elevationAngle;
    public int fixType;
    public boolean galileoIsUsed;
    public int galileoUsed;
    public int galileoVisible;
    public boolean glonassIsUsed;
    public int glonassUsed;
    public int glonassVisible;
    public boolean gpsIsUsed;
    public int gpsUsed;
    public int gpsVisible;
    public int hdop;
    public int heading;
    public int horizontalVelocity;
    public int hour;
    public int latitude;
    public int longitude;
    public int minute;
    public int month;
    public int notSupported;
    public int pdop;
    public int prn;
    public int pseudoRangeCorrectionData;
    public int pseudoRangeMetres;
    public int pseudoRangeMillimetres;
    public boolean qzssL1IsUsed;
    public boolean qzssL1SAIFIsUsed;
    public int qzssL1SAIFUsed;
    public int qzssL1SAIFVisible;
    public int qzssL1Used;
    public int qzssL1Visible;
    public int rangeRate;
    public boolean sbasIsUsed;
    public int sbasUsed;
    public int sbasVisible;
    public int second;
    public boolean selfEphemerisDataUsage;
    public int selfEphemerisPredictionTime;
    public int snr;
    public int speed;
    public int svacc;
    public int tdop;
    public int timeOfWeek;
    public int trackingStatus;
    public int vdop;
    public int verticalVelocity;
    public int weekNumber;
    public int year;

    public final boolean equals(Object otherObject) {
        if (this == otherObject) {
            return true;
        }
        if (otherObject == null || otherObject.getClass() != _GNSSPositionData.class) {
            return false;
        }
        _GNSSPositionData other = (_GNSSPositionData) otherObject;
        if (this.year == other.year && this.month == other.month && this.day == other.day && this.hour == other.hour && this.minute == other.minute && this.second == other.second && this.weekNumber == other.weekNumber && this.timeOfWeek == other.timeOfWeek && this.longitude == other.longitude && this.latitude == other.latitude && this.altitude == other.altitude && this.speed == other.speed && this.horizontalVelocity == other.horizontalVelocity && this.verticalVelocity == other.verticalVelocity && this.heading == other.heading && this.gpsIsUsed == other.gpsIsUsed && this.glonassIsUsed == other.glonassIsUsed && this.galileoIsUsed == other.galileoIsUsed && this.sbasIsUsed == other.sbasIsUsed && this.qzssL1IsUsed == other.qzssL1IsUsed && this.qzssL1SAIFIsUsed == other.qzssL1SAIFIsUsed && this.fixType == other.fixType && this.dgpsIsUsed == other.dgpsIsUsed && this.selfEphemerisDataUsage == other.selfEphemerisDataUsage && this.gpsVisible == other.gpsVisible && this.glonassVisible == other.glonassVisible && this.galileoVisible == other.galileoVisible && this.sbasVisible == other.sbasVisible && this.qzssL1Visible == other.qzssL1Visible && this.qzssL1SAIFVisible == other.qzssL1SAIFVisible && this.gpsUsed == other.gpsUsed && this.glonassUsed == other.glonassUsed && this.galileoUsed == other.galileoUsed && this.sbasUsed == other.sbasUsed && this.qzssL1Used == other.qzssL1Used && this.qzssL1SAIFUsed == other.qzssL1SAIFUsed && this.hdop == other.hdop && this.vdop == other.vdop && this.pdop == other.pdop && this.tdop == other.tdop && this.prn == other.prn && this.trackingStatus == other.trackingStatus && this.svacc == other.svacc && this.snr == other.snr && this.azimuthAngle == other.azimuthAngle && this.elevationAngle == other.elevationAngle && this.notSupported == other.notSupported && this.pseudoRangeMetres == other.pseudoRangeMetres && this.pseudoRangeMillimetres == other.pseudoRangeMillimetres && this.rangeRate == other.rangeRate && this.pseudoRangeCorrectionData == other.pseudoRangeCorrectionData && this.selfEphemerisPredictionTime == other.selfEphemerisPredictionTime) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.year))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.month))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.day))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.hour))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.minute))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.second))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.weekNumber))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.timeOfWeek))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.longitude))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.latitude))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.altitude))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.speed))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.horizontalVelocity))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.verticalVelocity))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.heading))), Integer.valueOf(HidlSupport.deepHashCode(Boolean.valueOf(this.gpsIsUsed))), Integer.valueOf(HidlSupport.deepHashCode(Boolean.valueOf(this.glonassIsUsed))), Integer.valueOf(HidlSupport.deepHashCode(Boolean.valueOf(this.galileoIsUsed))), Integer.valueOf(HidlSupport.deepHashCode(Boolean.valueOf(this.sbasIsUsed))), Integer.valueOf(HidlSupport.deepHashCode(Boolean.valueOf(this.qzssL1IsUsed))), Integer.valueOf(HidlSupport.deepHashCode(Boolean.valueOf(this.qzssL1SAIFIsUsed))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.fixType))), Integer.valueOf(HidlSupport.deepHashCode(Boolean.valueOf(this.dgpsIsUsed))), Integer.valueOf(HidlSupport.deepHashCode(Boolean.valueOf(this.selfEphemerisDataUsage))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.gpsVisible))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.glonassVisible))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.galileoVisible))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.sbasVisible))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.qzssL1Visible))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.qzssL1SAIFVisible))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.gpsUsed))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.glonassUsed))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.galileoUsed))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.sbasUsed))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.qzssL1Used))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.qzssL1SAIFUsed))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.hdop))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.vdop))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.pdop))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.tdop))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.prn))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.trackingStatus))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.svacc))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.snr))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.azimuthAngle))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.elevationAngle))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.notSupported))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.pseudoRangeMetres))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.pseudoRangeMillimetres))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.rangeRate))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.pseudoRangeCorrectionData))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.selfEphemerisPredictionTime))));
    }

    public final String toString() {
        return "{.year = " + this.year + ", .month = " + this.month + ", .day = " + this.day + ", .hour = " + this.hour + ", .minute = " + this.minute + ", .second = " + this.second + ", .weekNumber = " + this.weekNumber + ", .timeOfWeek = " + this.timeOfWeek + ", .longitude = " + this.longitude + ", .latitude = " + this.latitude + ", .altitude = " + this.altitude + ", .speed = " + this.speed + ", .horizontalVelocity = " + this.horizontalVelocity + ", .verticalVelocity = " + this.verticalVelocity + ", .heading = " + this.heading + ", .gpsIsUsed = " + this.gpsIsUsed + ", .glonassIsUsed = " + this.glonassIsUsed + ", .galileoIsUsed = " + this.galileoIsUsed + ", .sbasIsUsed = " + this.sbasIsUsed + ", .qzssL1IsUsed = " + this.qzssL1IsUsed + ", .qzssL1SAIFIsUsed = " + this.qzssL1SAIFIsUsed + ", .fixType = " + this.fixType + ", .dgpsIsUsed = " + this.dgpsIsUsed + ", .selfEphemerisDataUsage = " + this.selfEphemerisDataUsage + ", .gpsVisible = " + this.gpsVisible + ", .glonassVisible = " + this.glonassVisible + ", .galileoVisible = " + this.galileoVisible + ", .sbasVisible = " + this.sbasVisible + ", .qzssL1Visible = " + this.qzssL1Visible + ", .qzssL1SAIFVisible = " + this.qzssL1SAIFVisible + ", .gpsUsed = " + this.gpsUsed + ", .glonassUsed = " + this.glonassUsed + ", .galileoUsed = " + this.galileoUsed + ", .sbasUsed = " + this.sbasUsed + ", .qzssL1Used = " + this.qzssL1Used + ", .qzssL1SAIFUsed = " + this.qzssL1SAIFUsed + ", .hdop = " + this.hdop + ", .vdop = " + this.vdop + ", .pdop = " + this.pdop + ", .tdop = " + this.tdop + ", .prn = " + this.prn + ", .trackingStatus = " + this.trackingStatus + ", .svacc = " + this.svacc + ", .snr = " + this.snr + ", .azimuthAngle = " + this.azimuthAngle + ", .elevationAngle = " + this.elevationAngle + ", .notSupported = " + this.notSupported + ", .pseudoRangeMetres = " + this.pseudoRangeMetres + ", .pseudoRangeMillimetres = " + this.pseudoRangeMillimetres + ", .rangeRate = " + this.rangeRate + ", .pseudoRangeCorrectionData = " + this.pseudoRangeCorrectionData + ", .selfEphemerisPredictionTime = " + this.selfEphemerisPredictionTime + "}";
    }

    public final void readFromParcel(HwParcel parcel) {
        HwBlob blob = parcel.readBuffer(188L);
        readEmbeddedFromParcel(parcel, blob, 0L);
    }

    public static final ArrayList<_GNSSPositionData> readVectorFromParcel(HwParcel parcel) {
        ArrayList<_GNSSPositionData> _hidl_vec = new ArrayList<>();
        HwBlob _hidl_blob = parcel.readBuffer(16L);
        int _hidl_vec_size = _hidl_blob.getInt32(8L);
        HwBlob childBlob = parcel.readEmbeddedBuffer(_hidl_vec_size * 188, _hidl_blob.handle(), 0L, true);
        _hidl_vec.clear();
        for (int _hidl_index_0 = 0; _hidl_index_0 < _hidl_vec_size; _hidl_index_0++) {
            _GNSSPositionData _hidl_vec_element = new _GNSSPositionData();
            _hidl_vec_element.readEmbeddedFromParcel(parcel, childBlob, _hidl_index_0 * 188);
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
        this.longitude = _hidl_blob.getInt32(32 + _hidl_offset);
        this.latitude = _hidl_blob.getInt32(36 + _hidl_offset);
        this.altitude = _hidl_blob.getInt32(40 + _hidl_offset);
        this.speed = _hidl_blob.getInt32(44 + _hidl_offset);
        this.horizontalVelocity = _hidl_blob.getInt32(48 + _hidl_offset);
        this.verticalVelocity = _hidl_blob.getInt32(52 + _hidl_offset);
        this.heading = _hidl_blob.getInt32(56 + _hidl_offset);
        this.gpsIsUsed = _hidl_blob.getBool(60 + _hidl_offset);
        this.glonassIsUsed = _hidl_blob.getBool(61 + _hidl_offset);
        this.galileoIsUsed = _hidl_blob.getBool(62 + _hidl_offset);
        this.sbasIsUsed = _hidl_blob.getBool(63 + _hidl_offset);
        this.qzssL1IsUsed = _hidl_blob.getBool(64 + _hidl_offset);
        this.qzssL1SAIFIsUsed = _hidl_blob.getBool(65 + _hidl_offset);
        this.fixType = _hidl_blob.getInt32(68 + _hidl_offset);
        this.dgpsIsUsed = _hidl_blob.getBool(72 + _hidl_offset);
        this.selfEphemerisDataUsage = _hidl_blob.getBool(73 + _hidl_offset);
        this.gpsVisible = _hidl_blob.getInt32(76 + _hidl_offset);
        this.glonassVisible = _hidl_blob.getInt32(80 + _hidl_offset);
        this.galileoVisible = _hidl_blob.getInt32(84 + _hidl_offset);
        this.sbasVisible = _hidl_blob.getInt32(88 + _hidl_offset);
        this.qzssL1Visible = _hidl_blob.getInt32(92 + _hidl_offset);
        this.qzssL1SAIFVisible = _hidl_blob.getInt32(96 + _hidl_offset);
        this.gpsUsed = _hidl_blob.getInt32(100 + _hidl_offset);
        this.glonassUsed = _hidl_blob.getInt32(104 + _hidl_offset);
        this.galileoUsed = _hidl_blob.getInt32(108 + _hidl_offset);
        this.sbasUsed = _hidl_blob.getInt32(112 + _hidl_offset);
        this.qzssL1Used = _hidl_blob.getInt32(116 + _hidl_offset);
        this.qzssL1SAIFUsed = _hidl_blob.getInt32(120 + _hidl_offset);
        this.hdop = _hidl_blob.getInt32(124 + _hidl_offset);
        this.vdop = _hidl_blob.getInt32(128 + _hidl_offset);
        this.pdop = _hidl_blob.getInt32(132 + _hidl_offset);
        this.tdop = _hidl_blob.getInt32(136 + _hidl_offset);
        this.prn = _hidl_blob.getInt32(140 + _hidl_offset);
        this.trackingStatus = _hidl_blob.getInt32(144 + _hidl_offset);
        this.svacc = _hidl_blob.getInt32(148 + _hidl_offset);
        this.snr = _hidl_blob.getInt32(152 + _hidl_offset);
        this.azimuthAngle = _hidl_blob.getInt32(156 + _hidl_offset);
        this.elevationAngle = _hidl_blob.getInt32(160 + _hidl_offset);
        this.notSupported = _hidl_blob.getInt32(164 + _hidl_offset);
        this.pseudoRangeMetres = _hidl_blob.getInt32(168 + _hidl_offset);
        this.pseudoRangeMillimetres = _hidl_blob.getInt32(172 + _hidl_offset);
        this.rangeRate = _hidl_blob.getInt32(176 + _hidl_offset);
        this.pseudoRangeCorrectionData = _hidl_blob.getInt32(180 + _hidl_offset);
        this.selfEphemerisPredictionTime = _hidl_blob.getInt32(184 + _hidl_offset);
    }

    public final void writeToParcel(HwParcel parcel) {
        HwBlob _hidl_blob = new HwBlob(188);
        writeEmbeddedToBlob(_hidl_blob, 0L);
        parcel.writeBuffer(_hidl_blob);
    }

    public static final void writeVectorToParcel(HwParcel parcel, ArrayList<_GNSSPositionData> _hidl_vec) {
        HwBlob _hidl_blob = new HwBlob(16);
        int _hidl_vec_size = _hidl_vec.size();
        _hidl_blob.putInt32(8L, _hidl_vec_size);
        _hidl_blob.putBool(12L, false);
        HwBlob childBlob = new HwBlob(_hidl_vec_size * 188);
        for (int _hidl_index_0 = 0; _hidl_index_0 < _hidl_vec_size; _hidl_index_0++) {
            _hidl_vec.get(_hidl_index_0).writeEmbeddedToBlob(childBlob, _hidl_index_0 * 188);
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
        _hidl_blob.putInt32(32 + _hidl_offset, this.longitude);
        _hidl_blob.putInt32(36 + _hidl_offset, this.latitude);
        _hidl_blob.putInt32(40 + _hidl_offset, this.altitude);
        _hidl_blob.putInt32(44 + _hidl_offset, this.speed);
        _hidl_blob.putInt32(48 + _hidl_offset, this.horizontalVelocity);
        _hidl_blob.putInt32(52 + _hidl_offset, this.verticalVelocity);
        _hidl_blob.putInt32(56 + _hidl_offset, this.heading);
        _hidl_blob.putBool(60 + _hidl_offset, this.gpsIsUsed);
        _hidl_blob.putBool(61 + _hidl_offset, this.glonassIsUsed);
        _hidl_blob.putBool(62 + _hidl_offset, this.galileoIsUsed);
        _hidl_blob.putBool(63 + _hidl_offset, this.sbasIsUsed);
        _hidl_blob.putBool(64 + _hidl_offset, this.qzssL1IsUsed);
        _hidl_blob.putBool(65 + _hidl_offset, this.qzssL1SAIFIsUsed);
        _hidl_blob.putInt32(68 + _hidl_offset, this.fixType);
        _hidl_blob.putBool(72 + _hidl_offset, this.dgpsIsUsed);
        _hidl_blob.putBool(73 + _hidl_offset, this.selfEphemerisDataUsage);
        _hidl_blob.putInt32(76 + _hidl_offset, this.gpsVisible);
        _hidl_blob.putInt32(80 + _hidl_offset, this.glonassVisible);
        _hidl_blob.putInt32(84 + _hidl_offset, this.galileoVisible);
        _hidl_blob.putInt32(88 + _hidl_offset, this.sbasVisible);
        _hidl_blob.putInt32(92 + _hidl_offset, this.qzssL1Visible);
        _hidl_blob.putInt32(96 + _hidl_offset, this.qzssL1SAIFVisible);
        _hidl_blob.putInt32(100 + _hidl_offset, this.gpsUsed);
        _hidl_blob.putInt32(104 + _hidl_offset, this.glonassUsed);
        _hidl_blob.putInt32(108 + _hidl_offset, this.galileoUsed);
        _hidl_blob.putInt32(112 + _hidl_offset, this.sbasUsed);
        _hidl_blob.putInt32(116 + _hidl_offset, this.qzssL1Used);
        _hidl_blob.putInt32(120 + _hidl_offset, this.qzssL1SAIFUsed);
        _hidl_blob.putInt32(124 + _hidl_offset, this.hdop);
        _hidl_blob.putInt32(128 + _hidl_offset, this.vdop);
        _hidl_blob.putInt32(132 + _hidl_offset, this.pdop);
        _hidl_blob.putInt32(136 + _hidl_offset, this.tdop);
        _hidl_blob.putInt32(140 + _hidl_offset, this.prn);
        _hidl_blob.putInt32(144 + _hidl_offset, this.trackingStatus);
        _hidl_blob.putInt32(148 + _hidl_offset, this.svacc);
        _hidl_blob.putInt32(152 + _hidl_offset, this.snr);
        _hidl_blob.putInt32(156 + _hidl_offset, this.azimuthAngle);
        _hidl_blob.putInt32(160 + _hidl_offset, this.elevationAngle);
        _hidl_blob.putInt32(164 + _hidl_offset, this.notSupported);
        _hidl_blob.putInt32(168 + _hidl_offset, this.pseudoRangeMetres);
        _hidl_blob.putInt32(172 + _hidl_offset, this.pseudoRangeMillimetres);
        _hidl_blob.putInt32(176 + _hidl_offset, this.rangeRate);
        _hidl_blob.putInt32(180 + _hidl_offset, this.pseudoRangeCorrectionData);
        _hidl_blob.putInt32(184 + _hidl_offset, this.selfEphemerisPredictionTime);
    }
}
