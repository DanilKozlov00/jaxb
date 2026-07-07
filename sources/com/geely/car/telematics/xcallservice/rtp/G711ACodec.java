package com.geely.car.telematics.xcallservice.rtp;

/* JADX INFO: loaded from: classes.dex */
public class G711ACodec implements Encoder, Decoder {
    private static byte[] table12to8 = new byte[4096];
    private static short[] table8to16 = new short[256];

    static {
        for (int m = 0; m < 16; m++) {
            int v = m ^ 85;
            table12to8[m] = (byte) v;
            table12to8[4095 - m] = (byte) (v + 128);
        }
        int p = 1;
        int p2 = 16;
        while (p <= 64) {
            int i = 0;
            int j = p << 4;
            while (i < 16) {
                int v2 = (i + p2) ^ 85;
                byte value1 = (byte) v2;
                byte value2 = (byte) (v2 + 128);
                int e = j + p;
                for (int m2 = j; m2 < e; m2++) {
                    table12to8[m2] = value1;
                    table12to8[4095 - m2] = value2;
                }
                i++;
                j += p;
            }
            p <<= 1;
            p2 += 16;
        }
        for (int m3 = 0; m3 < 16; m3++) {
            int v3 = m3 << 4;
            table8to16[m3 ^ 85] = (short) v3;
            table8to16[(m3 + 128) ^ 85] = (short) (65536 - v3);
        }
        for (int q = 1; q <= 7; q++) {
            int i2 = 0;
            int m4 = q << 4;
            while (i2 < 16) {
                int v4 = (i2 + 16) << (q + 3);
                table8to16[m4 ^ 85] = (short) v4;
                table8to16[(m4 + 128) ^ 85] = (short) (65536 - v4);
                i2++;
                m4++;
            }
        }
    }

    @Override // com.geely.car.telematics.xcallservice.rtp.Decoder
    public int decode(short[] b16, byte[] b8, int count, int offset) {
        int i = 0;
        int i2 = offset;
        while (i < count) {
            b16[i] = table8to16[b8[i2] & 255];
            i++;
            i2++;
        }
        return count;
    }

    @Override // com.geely.car.telematics.xcallservice.rtp.Encoder
    public int encode(short[] b16, int count, byte[] b8, int offset) {
        int i = 0;
        int i2 = offset;
        while (i < count) {
            b8[i2] = table12to8[(b16[i] & 65535) >> 4];
            i++;
            i2++;
        }
        return count;
    }

    @Override // com.geely.car.telematics.xcallservice.rtp.Encoder, com.geely.car.telematics.xcallservice.rtp.Decoder
    public int getSampleCount(int frameSize) {
        return frameSize;
    }
}
