package com.geely.car.telematics.xcallservice.rtp;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public interface Decoder {
    int decode(short[] sArr, byte[] bArr, int i, int i2) throws IOException;

    int getSampleCount(int i);
}
