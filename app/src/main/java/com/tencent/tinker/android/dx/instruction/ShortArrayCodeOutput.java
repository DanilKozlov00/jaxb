package com.tencent.tinker.android.dx.instruction;

/* JADX INFO: loaded from: classes.dex */
public final class ShortArrayCodeOutput extends CodeCursor {
    private short[] array;

    public ShortArrayCodeOutput(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("initSize < 0");
        }
        this.array = new short[i];
    }

    public ShortArrayCodeOutput(short[] sArr) {
        if (sArr == null) {
            throw new IllegalArgumentException("array is null.");
        }
        this.array = sArr;
    }

    public short[] getArray() {
        int iCursor = cursor();
        if (iCursor == this.array.length) {
            return this.array;
        }
        short[] sArr = new short[iCursor];
        System.arraycopy(this.array, 0, sArr, 0, iCursor);
        return sArr;
    }

    public void write(short s) {
        ensureArrayLength(1);
        this.array[cursor()] = s;
        advance(1);
    }

    public void write(short s, short s2) {
        write(s);
        write(s2);
    }

    public void write(short s, short s2, short s3) {
        write(s);
        write(s2);
        write(s3);
    }

    public void write(short s, short s2, short s3, short s4) {
        write(s);
        write(s2);
        write(s3);
        write(s4);
    }

    public void write(short s, short s2, short s3, short s4, short s5) {
        write(s);
        write(s2);
        write(s3);
        write(s4);
        write(s5);
    }

    public void writeInt(int i) {
        write((short) i);
        write((short) (i >> 16));
    }

    public void writeLong(long j) {
        write((short) j);
        write((short) (j >> 16));
        write((short) (j >> 32));
        write((short) (j >> 48));
    }

    public void write(byte[] bArr) {
        boolean z = true;
        int i = 0;
        for (byte b : bArr) {
            if (z) {
                i = b & 255;
                z = false;
            } else {
                i |= b << 8;
                write((short) i);
                z = true;
            }
        }
        if (!z) {
            write((short) i);
        }
    }

    public void write(short[] sArr) {
        for (short s : sArr) {
            write(s);
        }
    }

    public void write(int[] iArr) {
        for (int i : iArr) {
            writeInt(i);
        }
    }

    public void write(long[] jArr) {
        for (long j : jArr) {
            writeLong(j);
        }
    }

    private void ensureArrayLength(int i) {
        int iCursor = cursor();
        if (this.array.length - iCursor < i) {
            short[] sArr = new short[this.array.length + (this.array.length >> 1)];
            System.arraycopy(this.array, 0, sArr, 0, iCursor);
            this.array = sArr;
        }
    }
}
