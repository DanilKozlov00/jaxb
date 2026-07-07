package com.tencent.tinker.android.dex;

import com.tencent.tinker.android.dex.util.ByteInput;
import com.tencent.tinker.android.dex.util.ByteOutput;
import com.tencent.tinker.android.dx.instruction.Opcodes;

/* JADX INFO: loaded from: classes.dex */
public final class Leb128 {
    private Leb128() {
    }

    public static int unsignedLeb128Size(int i) {
        int i2 = i >>> 7;
        int i3 = 0;
        while (i2 != 0) {
            i2 >>>= 7;
            i3++;
        }
        return i3 + 1;
    }

    public static int unsignedLeb128p1Size(int i) {
        return unsignedLeb128Size(i + 1);
    }

    public static int signedLeb128Size(int i) {
        int i2 = i >> 7;
        int i3 = (Integer.MIN_VALUE & i) == 0 ? 0 : -1;
        boolean z = true;
        int i4 = 0;
        while (z) {
            z = (i2 == i3 && (i2 & 1) == ((i >> 6) & 1)) ? false : true;
            i4++;
            i = i2;
            i2 >>= 7;
        }
        return i4;
    }

    public static int readSignedLeb128(ByteInput byteInput) {
        int i;
        int i2 = 0;
        int i3 = -1;
        int i4 = 0;
        do {
            i = byteInput.readByte() & 255;
            i2 = ((i & Opcodes.NEG_FLOAT) << (i4 * 7)) | i2;
            i3 <<= 7;
            i4++;
            if ((i & 128) != 128) {
                break;
            }
        } while (i4 < 5);
        if ((i & 128) == 128) {
            throw new DexException("invalid LEB128 sequence");
        }
        if (((i3 >> 1) & i2) != 0) {
            return i2 | i3;
        }
        return i2;
    }

    public static int readUnsignedLeb128(ByteInput byteInput) {
        int i;
        int i2 = 0;
        int i3 = 0;
        do {
            i = byteInput.readByte() & 255;
            i2 = ((i & Opcodes.NEG_FLOAT) << (i3 * 7)) | i2;
            i3++;
            if ((i & 128) != 128) {
                break;
            }
        } while (i3 < 5);
        if ((i & 128) == 128) {
            throw new DexException("invalid LEB128 sequence");
        }
        return i2;
    }

    public static int readUnsignedLeb128p1(ByteInput byteInput) {
        return readUnsignedLeb128(byteInput) - 1;
    }

    public static int writeUnsignedLeb128(ByteOutput byteOutput, int i) {
        int i2 = 0;
        for (int i3 = i >>> 7; i3 != 0; i3 >>>= 7) {
            byteOutput.writeByte((byte) ((i & Opcodes.NEG_FLOAT) | 128));
            i2++;
            i = i3;
        }
        byteOutput.writeByte((byte) (i & Opcodes.NEG_FLOAT));
        return i2 + 1;
    }

    public static int writeUnsignedLeb128p1(ByteOutput byteOutput, int i) {
        return writeUnsignedLeb128(byteOutput, i + 1);
    }

    public static int writeSignedLeb128(ByteOutput byteOutput, int i) {
        int i2 = i >> 7;
        int i3 = (Integer.MIN_VALUE & i) == 0 ? 0 : -1;
        int i4 = 0;
        boolean z = true;
        int i5 = i2;
        while (z) {
            z = (i5 == i3 && (i5 & 1) == ((i >> 6) & 1)) ? false : true;
            byteOutput.writeByte((byte) ((z ? 128 : 0) | (i & Opcodes.NEG_FLOAT)));
            i4++;
            i = i5;
            i5 >>= 7;
        }
        return i4;
    }
}
