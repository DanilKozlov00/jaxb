package vendor.lge.hardware.automotive.telematics.geely.temil.V1_0;

import android.os.HidlSupport;
import android.os.HwBlob;
import android.os.HwParcel;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class _ProvisioningStatus {
    public boolean provisionStatusBcall;
    public boolean provisionStatusEcall;
    public boolean provisionStatusIcall;
    public boolean provisionStatusJournalLog;
    public boolean unprovisionedBcall;
    public boolean unprovisionedEcall;

    public final boolean equals(Object otherObject) {
        if (this == otherObject) {
            return true;
        }
        if (otherObject == null || otherObject.getClass() != _ProvisioningStatus.class) {
            return false;
        }
        _ProvisioningStatus other = (_ProvisioningStatus) otherObject;
        if (this.provisionStatusEcall == other.provisionStatusEcall && this.provisionStatusBcall == other.provisionStatusBcall && this.provisionStatusIcall == other.provisionStatusIcall && this.provisionStatusJournalLog == other.provisionStatusJournalLog && this.unprovisionedBcall == other.unprovisionedBcall && this.unprovisionedEcall == other.unprovisionedEcall) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(HidlSupport.deepHashCode(Boolean.valueOf(this.provisionStatusEcall))), Integer.valueOf(HidlSupport.deepHashCode(Boolean.valueOf(this.provisionStatusBcall))), Integer.valueOf(HidlSupport.deepHashCode(Boolean.valueOf(this.provisionStatusIcall))), Integer.valueOf(HidlSupport.deepHashCode(Boolean.valueOf(this.provisionStatusJournalLog))), Integer.valueOf(HidlSupport.deepHashCode(Boolean.valueOf(this.unprovisionedBcall))), Integer.valueOf(HidlSupport.deepHashCode(Boolean.valueOf(this.unprovisionedEcall))));
    }

    public final String toString() {
        return "{.provisionStatusEcall = " + this.provisionStatusEcall + ", .provisionStatusBcall = " + this.provisionStatusBcall + ", .provisionStatusIcall = " + this.provisionStatusIcall + ", .provisionStatusJournalLog = " + this.provisionStatusJournalLog + ", .unprovisionedBcall = " + this.unprovisionedBcall + ", .unprovisionedEcall = " + this.unprovisionedEcall + "}";
    }

    public final void readFromParcel(HwParcel parcel) {
        HwBlob blob = parcel.readBuffer(6L);
        readEmbeddedFromParcel(parcel, blob, 0L);
    }

    public static final ArrayList<_ProvisioningStatus> readVectorFromParcel(HwParcel parcel) {
        ArrayList<_ProvisioningStatus> _hidl_vec = new ArrayList<>();
        HwBlob _hidl_blob = parcel.readBuffer(16L);
        int _hidl_vec_size = _hidl_blob.getInt32(8L);
        HwBlob childBlob = parcel.readEmbeddedBuffer(_hidl_vec_size * 6, _hidl_blob.handle(), 0L, true);
        _hidl_vec.clear();
        for (int _hidl_index_0 = 0; _hidl_index_0 < _hidl_vec_size; _hidl_index_0++) {
            _ProvisioningStatus _hidl_vec_element = new _ProvisioningStatus();
            _hidl_vec_element.readEmbeddedFromParcel(parcel, childBlob, _hidl_index_0 * 6);
            _hidl_vec.add(_hidl_vec_element);
        }
        return _hidl_vec;
    }

    public final void readEmbeddedFromParcel(HwParcel parcel, HwBlob _hidl_blob, long _hidl_offset) {
        this.provisionStatusEcall = _hidl_blob.getBool(0 + _hidl_offset);
        this.provisionStatusBcall = _hidl_blob.getBool(1 + _hidl_offset);
        this.provisionStatusIcall = _hidl_blob.getBool(2 + _hidl_offset);
        this.provisionStatusJournalLog = _hidl_blob.getBool(3 + _hidl_offset);
        this.unprovisionedBcall = _hidl_blob.getBool(4 + _hidl_offset);
        this.unprovisionedEcall = _hidl_blob.getBool(5 + _hidl_offset);
    }

    public final void writeToParcel(HwParcel parcel) {
        HwBlob _hidl_blob = new HwBlob(6);
        writeEmbeddedToBlob(_hidl_blob, 0L);
        parcel.writeBuffer(_hidl_blob);
    }

    public static final void writeVectorToParcel(HwParcel parcel, ArrayList<_ProvisioningStatus> _hidl_vec) {
        HwBlob _hidl_blob = new HwBlob(16);
        int _hidl_vec_size = _hidl_vec.size();
        _hidl_blob.putInt32(8L, _hidl_vec_size);
        _hidl_blob.putBool(12L, false);
        HwBlob childBlob = new HwBlob(_hidl_vec_size * 6);
        for (int _hidl_index_0 = 0; _hidl_index_0 < _hidl_vec_size; _hidl_index_0++) {
            _hidl_vec.get(_hidl_index_0).writeEmbeddedToBlob(childBlob, _hidl_index_0 * 6);
        }
        _hidl_blob.putBlob(0L, childBlob);
        parcel.writeBuffer(_hidl_blob);
    }

    public final void writeEmbeddedToBlob(HwBlob _hidl_blob, long _hidl_offset) {
        _hidl_blob.putBool(0 + _hidl_offset, this.provisionStatusEcall);
        _hidl_blob.putBool(1 + _hidl_offset, this.provisionStatusBcall);
        _hidl_blob.putBool(2 + _hidl_offset, this.provisionStatusIcall);
        _hidl_blob.putBool(3 + _hidl_offset, this.provisionStatusJournalLog);
        _hidl_blob.putBool(4 + _hidl_offset, this.unprovisionedBcall);
        _hidl_blob.putBool(5 + _hidl_offset, this.unprovisionedEcall);
    }
}
