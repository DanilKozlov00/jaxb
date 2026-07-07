package com.geely.car.telematics.xcallservice.rtp;

import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public class RtpPacket {
    private static Random sRandom = new Random();
    private byte[] packet;
    private int packetLength;

    public RtpPacket(byte[] buffer) {
        this.packet = buffer;
        setVersion(2);
        setPayloadType(15);
        setSequenceNumber(sRandom.nextInt());
        setSscr(sRandom.nextLong());
    }

    public byte[] getRawPacket() {
        return this.packet;
    }

    public int getPacketLength() {
        return this.packetLength;
    }

    public int getHeaderLength() {
        return 12 + (4 * getCscrCount());
    }

    public int getPayloadLength() {
        return this.packetLength - getHeaderLength();
    }

    public void setPayloadLength(int length) {
        this.packetLength = getHeaderLength() + length;
    }

    public int getVersion() {
        return (this.packet[0] >> 6) & 3;
    }

    public void setVersion(int v) {
        if (v > 3) {
            throw new RuntimeException("illegal version: " + v);
        }
        this.packet[0] = (byte) ((this.packet[0] & 63) | ((v & 3) << 6));
    }

    int getCscrCount() {
        return this.packet[0] & 15;
    }

    public int getPayloadType() {
        return this.packet[1] & 127;
    }

    public void setPayloadType(int pt) {
        this.packet[1] = (byte) ((this.packet[1] & 128) | (pt & 127));
    }

    public int getSequenceNumber() {
        return (int) get(2, 2);
    }

    public void setSequenceNumber(int sn) {
        set(sn, 2, 2);
    }

    public long getTimestamp() {
        return get(4, 4);
    }

    public void setTimestamp(long timestamp) {
        set(timestamp, 4, 4);
    }

    void setSscr(long ssrc) {
        set(ssrc, 8, 4);
    }

    private long get(int begin, int length) {
        long n = 0;
        int i = begin;
        int end = i + length;
        while (i < end) {
            n = (n << 8) | (((long) this.packet[i]) & 255);
            i++;
        }
        return n;
    }

    private void set(long n, int begin, int length) {
        for (int i = (begin + length) - 1; i >= begin; i--) {
            this.packet[i] = (byte) (255 & n);
            n >>= 8;
        }
    }
}
