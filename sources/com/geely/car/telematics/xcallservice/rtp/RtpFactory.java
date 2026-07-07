package com.geely.car.telematics.xcallservice.rtp;

/* JADX INFO: loaded from: classes.dex */
public class RtpFactory {
    public static RtpSession[] getSystemSupportedAudioSessions() {
        return new RtpSession[]{new RtpAudioSession(0), new RtpAudioSession(8)};
    }

    public static RtpSession createAudioSession(int codecId) {
        for (RtpSession s : getSystemSupportedAudioSessions()) {
            if (s.getCodecId() == codecId) {
                return new RtpAudioSession(codecId);
            }
        }
        return null;
    }

    static Encoder createEncoder(int id) {
        if (id == 8) {
            return new G711ACodec();
        }
        return null;
    }

    static Decoder createDecoder(int id) {
        if (id == 8) {
            return new G711ACodec();
        }
        return null;
    }
}
