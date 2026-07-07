package com.geely.car.telematics.xcallservice.rtp;

import java.io.IOException;
import java.net.DatagramSocket;
import java.net.InetAddress;

/* JADX INFO: loaded from: classes.dex */
public interface RtpSession {
    int getCodecId();

    int getDestination();

    String getName();

    int getSampleRate();

    void setAudioSessionId(int i);

    void setCallType(int i);

    void setDestination(int i);

    void setRemoteAddr(InetAddress inetAddress);

    void setRemotePort(int i);

    void start(int i, DatagramSocket datagramSocket) throws IOException;

    void stop();
}
