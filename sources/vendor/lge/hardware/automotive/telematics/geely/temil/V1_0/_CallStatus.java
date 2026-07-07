package vendor.lge.hardware.automotive.telematics.geely.temil.V1_0;

import android.os.HidlSupport;
import android.os.HwBlob;
import android.os.HwParcel;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class _CallStatus {
    public int buttonStatus;
    public int callId;
    public int callType;
    public int messageStatus;
    public int psapConfirmStatus;
    public int sbStatus;
    public int status;
    public int voiceSource;
    public int voiceStatus;

    public final boolean equals(Object otherObject) {
        if (this == otherObject) {
            return true;
        }
        if (otherObject == null || otherObject.getClass() != _CallStatus.class) {
            return false;
        }
        _CallStatus other = (_CallStatus) otherObject;
        if (this.status == other.status && this.callType == other.callType && this.callId == other.callId && this.voiceStatus == other.voiceStatus && this.voiceSource == other.voiceSource && this.messageStatus == other.messageStatus && this.buttonStatus == other.buttonStatus && this.psapConfirmStatus == other.psapConfirmStatus && this.sbStatus == other.sbStatus) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.status))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.callType))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.callId))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.voiceStatus))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.voiceSource))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.messageStatus))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.buttonStatus))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.psapConfirmStatus))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.sbStatus))));
    }

    public final String toString() {
        return "{.status = " + this.status + ", .callType = " + this.callType + ", .callId = " + this.callId + ", .voiceStatus = " + this.voiceStatus + ", .voiceSource = " + this.voiceSource + ", .messageStatus = " + this.messageStatus + ", .buttonStatus = " + this.buttonStatus + ", .psapConfirmStatus = " + this.psapConfirmStatus + ", .sbStatus = " + this.sbStatus + "}";
    }

    public final void readFromParcel(HwParcel parcel) {
        HwBlob blob = parcel.readBuffer(36L);
        readEmbeddedFromParcel(parcel, blob, 0L);
    }

    public static final ArrayList<_CallStatus> readVectorFromParcel(HwParcel parcel) {
        ArrayList<_CallStatus> _hidl_vec = new ArrayList<>();
        HwBlob _hidl_blob = parcel.readBuffer(16L);
        int _hidl_vec_size = _hidl_blob.getInt32(8L);
        HwBlob childBlob = parcel.readEmbeddedBuffer(_hidl_vec_size * 36, _hidl_blob.handle(), 0L, true);
        _hidl_vec.clear();
        for (int _hidl_index_0 = 0; _hidl_index_0 < _hidl_vec_size; _hidl_index_0++) {
            _CallStatus _hidl_vec_element = new _CallStatus();
            _hidl_vec_element.readEmbeddedFromParcel(parcel, childBlob, _hidl_index_0 * 36);
            _hidl_vec.add(_hidl_vec_element);
        }
        return _hidl_vec;
    }

    public final void readEmbeddedFromParcel(HwParcel parcel, HwBlob _hidl_blob, long _hidl_offset) {
        this.status = _hidl_blob.getInt32(0 + _hidl_offset);
        this.callType = _hidl_blob.getInt32(4 + _hidl_offset);
        this.callId = _hidl_blob.getInt32(8 + _hidl_offset);
        this.voiceStatus = _hidl_blob.getInt32(12 + _hidl_offset);
        this.voiceSource = _hidl_blob.getInt32(16 + _hidl_offset);
        this.messageStatus = _hidl_blob.getInt32(20 + _hidl_offset);
        this.buttonStatus = _hidl_blob.getInt32(24 + _hidl_offset);
        this.psapConfirmStatus = _hidl_blob.getInt32(28 + _hidl_offset);
        this.sbStatus = _hidl_blob.getInt32(32 + _hidl_offset);
    }

    public final void writeToParcel(HwParcel parcel) {
        HwBlob _hidl_blob = new HwBlob(36);
        writeEmbeddedToBlob(_hidl_blob, 0L);
        parcel.writeBuffer(_hidl_blob);
    }

    public static final void writeVectorToParcel(HwParcel parcel, ArrayList<_CallStatus> _hidl_vec) {
        HwBlob _hidl_blob = new HwBlob(16);
        int _hidl_vec_size = _hidl_vec.size();
        _hidl_blob.putInt32(8L, _hidl_vec_size);
        _hidl_blob.putBool(12L, false);
        HwBlob childBlob = new HwBlob(_hidl_vec_size * 36);
        for (int _hidl_index_0 = 0; _hidl_index_0 < _hidl_vec_size; _hidl_index_0++) {
            _hidl_vec.get(_hidl_index_0).writeEmbeddedToBlob(childBlob, _hidl_index_0 * 36);
        }
        _hidl_blob.putBlob(0L, childBlob);
        parcel.writeBuffer(_hidl_blob);
    }

    public final void writeEmbeddedToBlob(HwBlob _hidl_blob, long _hidl_offset) {
        _hidl_blob.putInt32(0 + _hidl_offset, this.status);
        _hidl_blob.putInt32(4 + _hidl_offset, this.callType);
        _hidl_blob.putInt32(8 + _hidl_offset, this.callId);
        _hidl_blob.putInt32(12 + _hidl_offset, this.voiceStatus);
        _hidl_blob.putInt32(16 + _hidl_offset, this.voiceSource);
        _hidl_blob.putInt32(20 + _hidl_offset, this.messageStatus);
        _hidl_blob.putInt32(24 + _hidl_offset, this.buttonStatus);
        _hidl_blob.putInt32(28 + _hidl_offset, this.psapConfirmStatus);
        _hidl_blob.putInt32(32 + _hidl_offset, this.sbStatus);
    }
}
