package com.geely.car.telematics.xcallservice.rtp;

import android.media.AudioRecord;
import android.media.AudioTrack;
import android.util.Log;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

/* JADX INFO: loaded from: classes.dex */
public class RtpAudioSession implements RtpSession {
    private static final int AUDIO_SAMPLE_RATE = 8000;
    private static final int DESTINATION_IHU = 1000;
    private static final int DESTINATION_TEM = 2000;
    private static final int IHU_AUDIO_PORT = 50010;
    private static final int MAX_ALLOWABLE_LATENCY = 500;
    private static final String TAG = "[TEMrtp]" + RtpAudioSession.class.getSimpleName();
    private static final int TEM_AUDIO_PORT = 50012;
    private static final int XCALL_ID_BCALL = 2;
    private static final int XCALL_ID_ECALL = 1;
    private static final int XCALL_ID_ICALL = 3;
    private static final int XCALL_ID_MAX = 5;
    private static final int XCALL_ID_SDNCALL = 4;
    private int mAudioSessionId;
    private int mCallType;
    private int mCodecId;
    private DatagramSocket mConnectedSocket;
    private PlayTask mPlayTask;
    private RecordTask mRecordTask;
    private InetAddress mRemoteAddr;
    private int mRemotePort;
    private int mDestination = DESTINATION_TEM;
    private boolean mRunning = false;
    private NoiseGenerator mNoiseGenerator = new NoiseGenerator();

    public RtpAudioSession(int codecId) {
        this.mCodecId = codecId;
    }

    private void init(int remoteSampleRate, DatagramSocket connedtedSocket) {
        this.mConnectedSocket = connedtedSocket;
        this.mRecordTask = new RecordTask(AUDIO_SAMPLE_RATE, 160);
        this.mPlayTask = new PlayTask(remoteSampleRate, 160);
        Log.d(TAG, "create RtpSession: to connect to " + this.mRemoteAddr + ":" + this.mRemotePort + " using codec " + this.mCodecId);
    }

    @Override // com.geely.car.telematics.xcallservice.rtp.RtpSession
    public int getCodecId() {
        return this.mCodecId;
    }

    @Override // com.geely.car.telematics.xcallservice.rtp.RtpSession
    public int getSampleRate() {
        return AUDIO_SAMPLE_RATE;
    }

    @Override // com.geely.car.telematics.xcallservice.rtp.RtpSession
    public String getName() {
        if (this.mCodecId == 8) {
            return "PCMA";
        }
        return "PCMU";
    }

    @Override // com.geely.car.telematics.xcallservice.rtp.RtpSession
    public void setRemoteAddr(InetAddress addr) {
        this.mRemoteAddr = addr;
    }

    @Override // com.geely.car.telematics.xcallservice.rtp.RtpSession
    public void setRemotePort(int port) {
        this.mRemotePort = port;
    }

    @Override // com.geely.car.telematics.xcallservice.rtp.RtpSession
    public void setDestination(int dest) {
        if (dest == 1000) {
            this.mDestination = 1000;
        } else if (dest == DESTINATION_TEM) {
            this.mDestination = DESTINATION_TEM;
        } else {
            this.mDestination = DESTINATION_TEM;
        }
    }

    @Override // com.geely.car.telematics.xcallservice.rtp.RtpSession
    public int getDestination() {
        return this.mDestination;
    }

    @Override // com.geely.car.telematics.xcallservice.rtp.RtpSession
    public void setAudioSessionId(int sessionId) {
        this.mAudioSessionId = sessionId;
        Log.d(TAG, "setAudioSessionId() - Id : " + this.mAudioSessionId);
    }

    @Override // com.geely.car.telematics.xcallservice.rtp.RtpSession
    public void setCallType(int calltype) {
        this.mCallType = calltype;
        Log.d(TAG, "setCallType() - type : " + this.mCallType);
    }

    @Override // com.geely.car.telematics.xcallservice.rtp.RtpSession
    public void start(int remoteSampleRate, DatagramSocket connectedSocket) {
        init(remoteSampleRate, connectedSocket);
        if (this.mRunning) {
            return;
        }
        this.mRunning = true;
        Log.d(TAG, "start RtpSession: connect to " + this.mRemoteAddr + ":" + this.mRemotePort);
        if (this.mRemoteAddr != null) {
            this.mRecordTask.start(this.mRemoteAddr, this.mRemotePort);
        }
        this.mPlayTask.start();
    }

    @Override // com.geely.car.telematics.xcallservice.rtp.RtpSession
    public synchronized void stop() {
        this.mRunning = false;
        Log.d(TAG, "stop RtpSession: measured volume = " + this.mNoiseGenerator.mMeasuredVolume);
        if (this.mConnectedSocket != null) {
            Log.d(TAG, "stop RtpSession & close Connected Sockect");
            this.mConnectedSocket.close();
            this.mConnectedSocket = null;
        }
        for (int i = 20; i > 0; i--) {
            if (this.mPlayTask.isStopped()) {
                break;
            }
            Log.d(TAG, "    wait for player to stop...");
            try {
                wait(20L);
            } catch (InterruptedException e) {
            }
        }
    }

    private void startRecordTask(InetAddress remoteAddr, int remotePort) {
        this.mRemoteAddr = remoteAddr;
        this.mRemotePort = remotePort;
        if (this.mRemoteAddr != null && this.mRunning && !this.mConnectedSocket.isConnected()) {
            Log.d(TAG, "startRecordTask() - remoteAddr : " + remoteAddr + " port : " + remotePort);
            this.mRecordTask.start(remoteAddr, remotePort);
        }
    }

    private class PlayTask implements Runnable {
        private int mFrameSize;
        private AudioPlayer mPlayer;
        private int mSampleRate;

        PlayTask(int sampleRate, int frameSize) {
            this.mSampleRate = sampleRate;
            this.mFrameSize = frameSize;
        }

        void start() {
            new Thread(this).start();
        }

        boolean isStopped() {
            return this.mPlayer == null || this.mPlayer.getPlayState() == 1;
        }

        /* JADX WARN: Removed duplicated region for block: B:106:0x0283 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:35:0x01d0  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x01da  */
        /* JADX WARN: Removed duplicated region for block: B:41:0x01ee  */
        /* JADX WARN: Removed duplicated region for block: B:44:0x0205  */
        /* JADX WARN: Removed duplicated region for block: B:45:0x0208  */
        /* JADX WARN: Removed duplicated region for block: B:48:0x0216  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() {
            /*
                Method dump skipped, instruction units count: 1058
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.geely.car.telematics.xcallservice.rtp.RtpAudioSession.PlayTask.run():void");
        }
    }

    private class RecordTask implements Runnable {
        private int mFrameSize;
        private int mSampleRate;

        RecordTask(int sampleRate, int frameSize) {
            this.mSampleRate = sampleRate;
            this.mFrameSize = frameSize;
        }

        void start(InetAddress addr, int port) {
            Log.d(RtpAudioSession.TAG, "start RecordTask, connect to " + addr + ":" + port);
            new Thread(this).start();
        }

        private void adjustMicGain(short[] buf, int len, int factor) {
            for (int i = 0; i < len; i++) {
                short s = buf[i];
                if (s > 32768 / factor) {
                    buf[i] = Short.MAX_VALUE;
                } else if (s < (-(32768 / factor))) {
                    buf[i] = -32767;
                } else {
                    buf[i] = (short) (factor * s);
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            Encoder encoder = RtpFactory.createEncoder(RtpAudioSession.this.mCodecId);
            int recordBufferSize = encoder.getSampleCount(this.mFrameSize);
            short[] recordBuffer = new short[recordBufferSize];
            RtpSender sender = RtpAudioSession.this.new RtpSender(this.mFrameSize);
            byte[] buffer = sender.getBuffer();
            int offset = sender.getPayloadOffset();
            int bufferSize = (AudioRecord.getMinBufferSize(this.mSampleRate, 16, 2) * 3) / 2;
            AudioRecord recorder = new AudioRecord(1, this.mSampleRate, 16, 2, bufferSize);
            recorder.startRecording();
            Log.d(RtpAudioSession.TAG, "start sound recording..." + recorder.getState());
            recorder.read(recordBuffer, 0, recordBufferSize);
            long sendCount = 0;
            long startTime = System.currentTimeMillis();
            while (RtpAudioSession.this.mRunning) {
                int count = recorder.read(recordBuffer, 0, recordBufferSize);
                adjustMicGain(recordBuffer, count, 32);
                int encodeCount = encoder.encode(recordBuffer, count, buffer, offset);
                try {
                    sender.send(encodeCount);
                    sendCount++;
                } catch (IOException e) {
                    if (RtpAudioSession.this.mRunning) {
                        Log.e(RtpAudioSession.TAG, "send error, stop sending", e);
                    }
                }
            }
            long now = System.currentTimeMillis();
            Log.d(RtpAudioSession.TAG, "     sendCount = " + sendCount);
            Log.d(RtpAudioSession.TAG, "     avg send cycle =" + ((now - startTime) / sendCount));
            Log.d(RtpAudioSession.TAG, "stop sound recording...");
            recorder.stop();
        }
    }

    private class RtpReceiver {
        DatagramPacket mDatagram;
        RtpPacket mPacket;

        RtpReceiver(int size) {
            byte[] buffer = new byte[size + 12];
            this.mPacket = new RtpPacket(buffer);
            this.mPacket.setPayloadType(RtpAudioSession.this.mCodecId);
            this.mDatagram = new DatagramPacket(buffer, buffer.length);
        }

        byte[] getBuffer() {
            return this.mPacket.getRawPacket();
        }

        int getPayloadOffset() {
            return 12;
        }

        int receive() throws IOException {
            DatagramPacket datagram = this.mDatagram;
            if (RtpAudioSession.this.mRunning && RtpAudioSession.this.mConnectedSocket != null && !RtpAudioSession.this.mConnectedSocket.isClosed()) {
                RtpAudioSession.this.mConnectedSocket.receive(datagram);
            }
            return datagram.getLength() - 12;
        }

        InetAddress getRemoteAddress() {
            return RtpAudioSession.this.mRemoteAddr;
        }

        int getRemotePort() {
            return RtpAudioSession.this.mRemotePort;
        }

        int getSequenceNumber() {
            return this.mPacket.getSequenceNumber();
        }
    }

    private class RtpSender extends RtpReceiver {
        private int mSequence;
        private long mTimeStamp;

        RtpSender(int size) {
            super(size);
            this.mSequence = 0;
            this.mTimeStamp = 0L;
        }

        void send(int count) throws IOException {
            this.mTimeStamp += (long) count;
            RtpPacket packet = this.mPacket;
            int i = this.mSequence;
            this.mSequence = i + 1;
            packet.setSequenceNumber(i);
            packet.setPayloadType(RtpAudioSession.this.mCodecId);
            packet.setTimestamp(this.mTimeStamp);
            packet.setPayloadLength(count);
            DatagramPacket datagram = this.mDatagram;
            datagram.setLength(packet.getPacketLength());
            datagram.setAddress(RtpAudioSession.this.mRemoteAddr);
            datagram.setPort(RtpAudioSession.this.mRemotePort);
            if (RtpAudioSession.this.mConnectedSocket != null && !RtpAudioSession.this.mConnectedSocket.isClosed()) {
                RtpAudioSession.this.mConnectedSocket.send(datagram);
            }
        }
    }

    private class NoiseGenerator {
        private static final int AMP = 1000;
        private static final int NOISE_LENGTH = 160;
        private static final int TURN_DOWN_RATE = 80;
        private int mMeasuredVolume;
        private short[] mNoiseBuffer;

        private NoiseGenerator() {
            this.mNoiseBuffer = new short[NOISE_LENGTH];
            this.mMeasuredVolume = 0;
        }

        short[] makeNoise() {
            short volume = (short) ((this.mMeasuredVolume / 80) / 1000);
            double volume2 = ((double) volume) * 2.0d;
            for (int i = 0; i < NOISE_LENGTH; i += 8) {
                short v = (short) (Math.random() * volume2);
                short v2 = (short) (v - volume);
                int j = 0;
                for (int j2 = i; j < 8 && j2 < NOISE_LENGTH; j2++) {
                    this.mNoiseBuffer[j2] = v2;
                    j++;
                }
            }
            return this.mNoiseBuffer;
        }

        void measureVolume(short[] audioData, int offset, int count) {
            int i = 0;
            int i2 = offset;
            while (i < count) {
                this.mMeasuredVolume = ((this.mMeasuredVolume * 9) + (Math.abs((int) audioData[i2]) * 1000)) / 10;
                i++;
                i2++;
            }
        }

        int getNoiseLength() {
            return this.mNoiseBuffer.length;
        }
    }

    private class AudioPlayer implements Runnable, AudioTrack.OnPlaybackPositionUpdateListener {
        private short[] mBuffer;
        private int mEndMarker;
        private int mFrameSize;
        private boolean mIsPlaying = false;
        private boolean mNotificationStarted = false;
        private int mOffset;
        private int mStartMarker;
        private AudioTrack mTrack;

        AudioPlayer(AudioTrack track, int bufferSize, int frameSize) {
            this.mTrack = track;
            this.mBuffer = new short[bufferSize];
            this.mFrameSize = frameSize;
        }

        synchronized int write(short[] buffer, int offset, int count) {
            int bufferSize = this.mBuffer.length;
            while (getBufferedDataSize() + count > bufferSize) {
                try {
                    wait();
                } catch (Exception e) {
                }
            }
            int end = this.mEndMarker % bufferSize;
            if (end + count > bufferSize) {
                int partialSize = bufferSize - end;
                System.arraycopy(buffer, offset, this.mBuffer, end, partialSize);
                System.arraycopy(buffer, offset + partialSize, this.mBuffer, 0, count - partialSize);
            } else {
                System.arraycopy(buffer, 0, this.mBuffer, end, count);
            }
            this.mEndMarker += count;
            return count;
        }

        synchronized void flush() {
            this.mEndMarker = this.mStartMarker;
            notify();
        }

        int getBufferedDataSize() {
            return this.mEndMarker - this.mStartMarker;
        }

        synchronized void play() {
            if (!this.mIsPlaying) {
                this.mTrack.setPositionNotificationPeriod(this.mFrameSize);
                this.mTrack.setPlaybackPositionUpdateListener(this);
                this.mIsPlaying = true;
                this.mTrack.play();
                this.mOffset = this.mTrack.getPlaybackHeadPosition();
                new Thread(this).start();
            }
        }

        synchronized void stop() {
            this.mIsPlaying = false;
            this.mTrack.stop();
            this.mTrack.flush();
            this.mTrack.setPlaybackPositionUpdateListener(null);
        }

        synchronized void release() {
            this.mTrack.release();
        }

        @Override // java.lang.Runnable
        public synchronized void run() {
            Log.d(RtpAudioSession.TAG, "start initial noise feed");
            int count = 0;
            long waitTime = RtpAudioSession.this.mNoiseGenerator.getNoiseLength() / 8;
            while (!this.mNotificationStarted && this.mIsPlaying) {
                feedNoise();
                count++;
                try {
                    wait(waitTime);
                } catch (InterruptedException e) {
                    Log.e(RtpAudioSession.TAG, "initial noise feed error: " + e);
                    Log.d(RtpAudioSession.TAG, "stop initial noise feed: " + count);
                }
            }
            Log.d(RtpAudioSession.TAG, "stop initial noise feed: " + count);
        }

        int getPlaybackHeadPosition() {
            return this.mStartMarker;
        }

        int getPlayState() {
            return this.mTrack.getPlayState();
        }

        int getState() {
            return this.mTrack.getState();
        }

        @Override // android.media.AudioTrack.OnPlaybackPositionUpdateListener
        public void onMarkerReached(AudioTrack track) {
        }

        @Override // android.media.AudioTrack.OnPlaybackPositionUpdateListener
        public synchronized void onPeriodicNotification(AudioTrack track) {
            if (!this.mNotificationStarted) {
                this.mNotificationStarted = true;
                Log.d(RtpAudioSession.TAG, " ~~~   notification callback started");
            } else if (!this.mIsPlaying) {
                Log.d(RtpAudioSession.TAG, " ~x~   notification callback quit");
                return;
            }
            try {
                writeToTrack();
            } catch (IllegalStateException e) {
                Log.e(RtpAudioSession.TAG, "writeToTrack()", e);
            }
        }

        private void feedNoise() {
            short[] noiseBuffer = RtpAudioSession.this.mNoiseGenerator.makeNoise();
            this.mOffset += this.mTrack.write(noiseBuffer, 0, noiseBuffer.length);
        }

        private synchronized void writeToTrack() {
            if (this.mStartMarker == this.mEndMarker) {
                int head = this.mTrack.getPlaybackHeadPosition() - this.mOffset;
                if (this.mStartMarker - head <= 320) {
                    feedNoise();
                }
                return;
            }
            int count = this.mFrameSize;
            if (count < getBufferedDataSize()) {
                count = getBufferedDataSize();
            }
            int bufferSize = this.mBuffer.length;
            int start = this.mStartMarker % bufferSize;
            if (start + count <= bufferSize) {
                this.mStartMarker += this.mTrack.write(this.mBuffer, start, count);
            } else {
                int partialSize = bufferSize - start;
                this.mStartMarker += this.mTrack.write(this.mBuffer, start, partialSize);
                this.mStartMarker += this.mTrack.write(this.mBuffer, 0, count - partialSize);
            }
            notify();
        }
    }

    private static class LogRateLimiter {
        private static final long MIN_TIME = 1000;
        private static long mLastTime;

        private LogRateLimiter() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean allowLogging(long now) {
            if (now - mLastTime < MIN_TIME) {
                return false;
            }
            mLastTime = now;
            return true;
        }
    }
}
