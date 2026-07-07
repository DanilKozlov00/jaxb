package com.tencent.tinker.bsdiff;

import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: classes.dex */
public class BSDiff {
    private static final byte[] MAGIC_BYTES = {77, 105, 99, 114, 111, 77, 115, 103};

    private static void split(int[] iArr, int[] iArr2, int i, int i2, int i3) {
        int i4;
        if (i2 < 16) {
            for (int i5 = i; i5 < i + i2; i5 += i4) {
                int i6 = iArr2[iArr[i5] + i3];
                i4 = 1;
                for (int i7 = 1; i5 + i7 < i + i2; i7++) {
                    if (iArr2[iArr[i5 + i7] + i3] < i6) {
                        i6 = iArr2[iArr[i5 + i7] + i3];
                        i4 = 0;
                    }
                    if (iArr2[iArr[i5 + i7] + i3] == i6) {
                        int i8 = iArr[i5 + i4];
                        iArr[i5 + i4] = iArr[i5 + i7];
                        iArr[i5 + i7] = i8;
                        i4++;
                    }
                }
                for (int i9 = 0; i9 < i4; i9++) {
                    iArr2[iArr[i5 + i9]] = (i5 + i4) - 1;
                }
                if (i4 == 1) {
                    iArr[i5] = -1;
                }
            }
            return;
        }
        int i10 = iArr2[iArr[(i2 / 2) + i] + i3];
        int i11 = 0;
        int i12 = 0;
        for (int i13 = i; i13 < i + i2; i13++) {
            if (iArr2[iArr[i13] + i3] < i10) {
                i12++;
            }
            if (iArr2[iArr[i13] + i3] == i10) {
                i11++;
            }
        }
        int i14 = i12 + i;
        int i15 = i11 + i14;
        int i16 = 0;
        int i17 = 0;
        int i18 = i;
        while (i18 < i14) {
            if (iArr2[iArr[i18] + i3] < i10) {
                i18++;
            } else if (iArr2[iArr[i18] + i3] == i10) {
                int i19 = iArr[i18];
                iArr[i18] = iArr[i14 + i17];
                iArr[i14 + i17] = i19;
                i17++;
            } else {
                int i20 = iArr[i18];
                iArr[i18] = iArr[i15 + i16];
                iArr[i15 + i16] = i20;
                i16++;
            }
        }
        while (i14 + i17 < i15) {
            if (iArr2[iArr[i14 + i17] + i3] == i10) {
                i17++;
            } else {
                int i21 = iArr[i14 + i17];
                iArr[i14 + i17] = iArr[i15 + i16];
                iArr[i15 + i16] = i21;
                i16++;
            }
        }
        if (i14 > i) {
            split(iArr, iArr2, i, i14 - i, i3);
        }
        for (int i22 = 0; i22 < i15 - i14; i22++) {
            iArr2[iArr[i14 + i22]] = i15 - 1;
        }
        if (i14 == i15 - 1) {
            iArr[i14] = -1;
        }
        if (i + i2 > i15) {
            split(iArr, iArr2, i15, (i + i2) - i15, i3);
        }
    }

    private static void qsufsort(int[] iArr, int[] iArr2, byte[] bArr, int i) {
        int i2 = 1;
        int[] iArr3 = new int[256];
        for (int i3 = 0; i3 < i; i3++) {
            int i4 = bArr[i3] & 255;
            iArr3[i4] = iArr3[i4] + 1;
        }
        for (int i5 = 1; i5 < 256; i5++) {
            iArr3[i5] = iArr3[i5] + iArr3[i5 - 1];
        }
        for (int i6 = 255; i6 > 0; i6--) {
            iArr3[i6] = iArr3[i6 - 1];
        }
        iArr3[0] = 0;
        for (int i7 = 0; i7 < i; i7++) {
            int i8 = bArr[i7] & 255;
            int i9 = iArr3[i8] + 1;
            iArr3[i8] = i9;
            iArr[i9] = i7;
        }
        iArr[0] = i;
        for (int i10 = 0; i10 < i; i10++) {
            iArr2[i10] = iArr3[bArr[i10] & 255];
        }
        iArr2[i] = 0;
        for (int i11 = 1; i11 < 256; i11++) {
            if (iArr3[i11] == iArr3[i11 - 1] + 1) {
                iArr[iArr3[i11]] = -1;
            }
        }
        iArr[0] = -1;
        while (iArr[0] != (-(i + 1))) {
            int i12 = 0;
            int i13 = 0;
            while (i12 < i + 1) {
                if (iArr[i12] < 0) {
                    i13 -= iArr[i12];
                    i12 -= iArr[i12];
                } else {
                    if (i13 != 0) {
                        iArr[i12 - i13] = -i13;
                    }
                    int i14 = (iArr2[iArr[i12]] + 1) - i12;
                    split(iArr, iArr2, i12, i14, i2);
                    i12 += i14;
                    i13 = 0;
                }
            }
            if (i13 != 0) {
                iArr[i12 - i13] = -i13;
            }
            i2 += i2;
        }
        for (int i15 = 0; i15 < i + 1; i15++) {
            iArr[iArr2[i15]] = i15;
        }
    }

    private static int search(int[] iArr, byte[] bArr, int i, byte[] bArr2, int i2, int i3, int i4, int i5, IntByRef intByRef) {
        if (i5 - i4 < 2) {
            int iMatchlen = matchlen(bArr, i, iArr[i4], bArr2, i2, i3);
            int iMatchlen2 = matchlen(bArr, i, iArr[i5], bArr2, i2, i3);
            if (iMatchlen > iMatchlen2) {
                intByRef.value = iArr[i4];
                return iMatchlen;
            }
            intByRef.value = iArr[i5];
            return iMatchlen2;
        }
        int i6 = i4 + ((i5 - i4) / 2);
        if (memcmp(bArr, i, iArr[i6], bArr2, i2, i3) < 0) {
            return search(iArr, bArr, i, bArr2, i2, i3, i6, i5, intByRef);
        }
        return search(iArr, bArr, i, bArr2, i2, i3, i4, i6, intByRef);
    }

    private static int matchlen(byte[] bArr, int i, int i2, byte[] bArr2, int i3, int i4) {
        int iMin = Math.min(i - i2, i3 - i4);
        for (int i5 = 0; i5 < iMin; i5++) {
            if (bArr[i2 + i5] != bArr2[i4 + i5]) {
                return i5;
            }
        }
        return iMin;
    }

    private static int memcmp(byte[] bArr, int i, int i2, byte[] bArr2, int i3, int i4) {
        int i5 = i - i2;
        if (i5 > i3 - i4) {
            i5 = i3 - i4;
        }
        for (int i6 = 0; i6 < i5; i6++) {
            if (bArr[i6 + i2] != bArr2[i6 + i4]) {
                return bArr[i6 + i2] < bArr2[i6 + i4] ? -1 : 1;
            }
        }
        return 0;
    }

    public static void bsdiff(File file, File file2, File file3) throws IOException {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
        BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(file2));
        FileOutputStream fileOutputStream = new FileOutputStream(file3);
        try {
            fileOutputStream.write(bsdiff(bufferedInputStream, (int) file.length(), bufferedInputStream2, (int) file2.length()));
        } finally {
            fileOutputStream.close();
        }
    }

    public static byte[] bsdiff(InputStream inputStream, int i, InputStream inputStream2, int i2) throws IOException {
        byte[] bArr = new byte[i];
        BSUtil.readFromStream(inputStream, bArr, 0, i);
        inputStream.close();
        byte[] bArr2 = new byte[i2];
        BSUtil.readFromStream(inputStream2, bArr2, 0, i2);
        inputStream2.close();
        return bsdiff(bArr, i, bArr2, i2);
    }

    public static byte[] bsdiff(byte[] bArr, int i, byte[] bArr2, int i2) throws IOException {
        int i3;
        int i4;
        int i5;
        int i6;
        int[] iArr = new int[i + 1];
        qsufsort(iArr, new int[i + 1], bArr, i);
        byte[] bArr3 = new byte[i2];
        byte[] bArr4 = new byte[i2];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        dataOutputStream.write(MAGIC_BYTES);
        dataOutputStream.writeLong(-1L);
        dataOutputStream.writeLong(-1L);
        dataOutputStream.writeLong(i2);
        dataOutputStream.flush();
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(dataOutputStream);
        DataOutputStream dataOutputStream2 = new DataOutputStream(gZIPOutputStream);
        int i7 = 0;
        IntByRef intByRef = new IntByRef();
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        int iSearch = 0;
        int i11 = 0;
        int i12 = 0;
        while (i7 < i2) {
            int i13 = 0;
            int i14 = i7 + iSearch;
            i7 = i14;
            int i15 = i14;
            while (true) {
                if (i7 >= i2) {
                    i3 = iSearch;
                    i4 = i13;
                    break;
                }
                iSearch = search(iArr, bArr, i, bArr2, i2, i7, 0, i, intByRef);
                int i16 = i15;
                i4 = i13;
                while (i16 < i7 + iSearch) {
                    if (i16 + i8 < i && bArr[i16 + i8] == bArr2[i16]) {
                        i4++;
                    }
                    i16++;
                }
                if (iSearch == i4 && iSearch != 0) {
                    i3 = iSearch;
                    break;
                }
                if (iSearch > i4 + 8) {
                    i3 = iSearch;
                    break;
                }
                if (i7 + i8 < i && bArr[i7 + i8] == bArr2[i7]) {
                    i4--;
                }
                i7++;
                i15 = i16;
                i13 = i4;
            }
            if (i3 != i4 || i7 == i2) {
                int i17 = 0;
                int i18 = 0;
                int i19 = 0;
                int i20 = 0;
                while (true) {
                    int i21 = i19;
                    if (i10 + i21 >= i7 || i9 + i21 >= i) {
                        break;
                    }
                    int i22 = bArr[i9 + i21] == bArr2[i10 + i21] ? i17 + 1 : i17;
                    i19 = i21 + 1;
                    if ((i22 * 2) - i19 > (i20 * 2) - i18) {
                        i18 = i19;
                        i20 = i22;
                        i17 = i22;
                    } else {
                        i17 = i22;
                    }
                }
                int i23 = 0;
                if (i7 < i2) {
                    int i24 = 0;
                    int i25 = 0;
                    for (int i26 = 1; i7 >= i10 + i26 && intByRef.value >= i26; i26++) {
                        if (bArr[intByRef.value - i26] == bArr2[i7 - i26]) {
                            i24++;
                        }
                        if ((i24 * 2) - i26 > (i25 * 2) - i23) {
                            i25 = i24;
                            i23 = i26;
                        }
                    }
                }
                int i27 = i23;
                if (i10 + i18 > i7 - i27) {
                    int i28 = (i10 + i18) - (i7 - i27);
                    int i29 = 0;
                    int i30 = 0;
                    int i31 = 0;
                    int i32 = 0;
                    while (i32 < i28) {
                        if (bArr2[((i10 + i18) - i28) + i32] == bArr[((i9 + i18) - i28) + i32]) {
                            i29++;
                        }
                        int i33 = bArr2[(i7 - i27) + i32] == bArr[(intByRef.value - i27) + i32] ? i29 - 1 : i29;
                        if (i33 > i30) {
                            i31 = i32 + 1;
                            i30 = i33;
                        }
                        i32++;
                        i29 = i33;
                    }
                    i5 = i27 - i31;
                    i6 = i18 + (i31 - i28);
                } else {
                    i5 = i27;
                    i6 = i18;
                }
                for (int i34 = 0; i34 < i6; i34++) {
                    bArr3[i12 + i34] = (byte) (bArr2[i10 + i34] - bArr[i9 + i34]);
                }
                for (int i35 = 0; i35 < (i7 - i5) - (i10 + i6); i35++) {
                    bArr4[i11 + i35] = bArr2[i10 + i6 + i35];
                }
                int i36 = i12 + i6;
                int i37 = i11 + ((i7 - i5) - (i10 + i6));
                dataOutputStream2.writeInt(i6);
                dataOutputStream2.writeInt((i7 - i5) - (i10 + i6));
                dataOutputStream2.writeInt((intByRef.value - i5) - (i6 + i9));
                int i38 = intByRef.value - i5;
                i8 = intByRef.value - i7;
                i9 = i38;
                i10 = i7 - i5;
                iSearch = i3;
                i11 = i37;
                i12 = i36;
            } else {
                iSearch = i3;
            }
        }
        dataOutputStream2.flush();
        gZIPOutputStream.finish();
        int size = dataOutputStream.size() - 32;
        GZIPOutputStream gZIPOutputStream2 = new GZIPOutputStream(dataOutputStream);
        gZIPOutputStream2.write(bArr3, 0, i12);
        gZIPOutputStream2.finish();
        gZIPOutputStream2.flush();
        int size2 = (dataOutputStream.size() - size) - 32;
        GZIPOutputStream gZIPOutputStream3 = new GZIPOutputStream(dataOutputStream);
        gZIPOutputStream3.write(bArr4, 0, i11);
        gZIPOutputStream3.finish();
        gZIPOutputStream3.flush();
        dataOutputStream.close();
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream(32);
        DataOutputStream dataOutputStream3 = new DataOutputStream(byteArrayOutputStream2);
        dataOutputStream3.write(MAGIC_BYTES);
        dataOutputStream3.writeLong(size);
        dataOutputStream3.writeLong(size2);
        dataOutputStream3.writeLong(i2);
        dataOutputStream3.close();
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        byte[] byteArray2 = byteArrayOutputStream2.toByteArray();
        System.arraycopy(byteArray2, 0, byteArray, 0, byteArray2.length);
        return byteArray;
    }

    private static class IntByRef {
        private int value;

        private IntByRef() {
        }
    }
}
