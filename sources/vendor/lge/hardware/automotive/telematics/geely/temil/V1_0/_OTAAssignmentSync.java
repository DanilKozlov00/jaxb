package vendor.lge.hardware.automotive.telematics.geely.temil.V1_0;

import android.os.HidlSupport;
import android.os.HwBlob;
import android.os.HwParcel;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class _OTAAssignmentSync {
    public boolean newAssignment;
    public String installationOrder = new String();
    public String assignmentInformation = new String();

    public final boolean equals(Object otherObject) {
        if (this == otherObject) {
            return true;
        }
        if (otherObject == null || otherObject.getClass() != _OTAAssignmentSync.class) {
            return false;
        }
        _OTAAssignmentSync other = (_OTAAssignmentSync) otherObject;
        if (this.newAssignment == other.newAssignment && HidlSupport.deepEquals(this.installationOrder, other.installationOrder) && HidlSupport.deepEquals(this.assignmentInformation, other.assignmentInformation)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(HidlSupport.deepHashCode(Boolean.valueOf(this.newAssignment))), Integer.valueOf(HidlSupport.deepHashCode(this.installationOrder)), Integer.valueOf(HidlSupport.deepHashCode(this.assignmentInformation)));
    }

    public final String toString() {
        return "{.newAssignment = " + this.newAssignment + ", .installationOrder = " + this.installationOrder + ", .assignmentInformation = " + this.assignmentInformation + "}";
    }

    public final void readFromParcel(HwParcel parcel) {
        HwBlob blob = parcel.readBuffer(40L);
        readEmbeddedFromParcel(parcel, blob, 0L);
    }

    public static final ArrayList<_OTAAssignmentSync> readVectorFromParcel(HwParcel parcel) {
        ArrayList<_OTAAssignmentSync> _hidl_vec = new ArrayList<>();
        HwBlob _hidl_blob = parcel.readBuffer(16L);
        int _hidl_vec_size = _hidl_blob.getInt32(8L);
        HwBlob childBlob = parcel.readEmbeddedBuffer(_hidl_vec_size * 40, _hidl_blob.handle(), 0L, true);
        _hidl_vec.clear();
        for (int _hidl_index_0 = 0; _hidl_index_0 < _hidl_vec_size; _hidl_index_0++) {
            _OTAAssignmentSync _hidl_vec_element = new _OTAAssignmentSync();
            _hidl_vec_element.readEmbeddedFromParcel(parcel, childBlob, _hidl_index_0 * 40);
            _hidl_vec.add(_hidl_vec_element);
        }
        return _hidl_vec;
    }

    public final void readEmbeddedFromParcel(HwParcel parcel, HwBlob _hidl_blob, long _hidl_offset) {
        this.newAssignment = _hidl_blob.getBool(_hidl_offset + 0);
        this.installationOrder = _hidl_blob.getString(_hidl_offset + 8);
        parcel.readEmbeddedBuffer(this.installationOrder.getBytes().length + 1, _hidl_blob.handle(), _hidl_offset + 8 + 0, false);
        this.assignmentInformation = _hidl_blob.getString(_hidl_offset + 24);
        parcel.readEmbeddedBuffer(this.assignmentInformation.getBytes().length + 1, _hidl_blob.handle(), _hidl_offset + 24 + 0, false);
    }

    public final void writeToParcel(HwParcel parcel) {
        HwBlob _hidl_blob = new HwBlob(40);
        writeEmbeddedToBlob(_hidl_blob, 0L);
        parcel.writeBuffer(_hidl_blob);
    }

    public static final void writeVectorToParcel(HwParcel parcel, ArrayList<_OTAAssignmentSync> _hidl_vec) {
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
        _hidl_blob.putBool(0 + _hidl_offset, this.newAssignment);
        _hidl_blob.putString(8 + _hidl_offset, this.installationOrder);
        _hidl_blob.putString(24 + _hidl_offset, this.assignmentInformation);
    }
}
