package okio;

import java.io.IOException;
import java.util.zip.Deflater;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* JADX INFO: loaded from: classes.dex */
public final class DeflaterSink implements Sink {
    private final BufferedSink a;
    private final Deflater b;
    private boolean c;

    public DeflaterSink(Sink sink, Deflater deflater) {
        this(Okio.a(sink), deflater);
    }

    DeflaterSink(BufferedSink bufferedSink, Deflater deflater) {
        if (bufferedSink == null) {
            throw new IllegalArgumentException("source == null");
        }
        if (deflater == null) {
            throw new IllegalArgumentException("inflater == null");
        }
        this.a = bufferedSink;
        this.b = deflater;
    }

    @Override // okio.Sink
    public void write(Buffer buffer, long j) throws IOException {
        Util.a(buffer.c, 0L, j);
        while (j > 0) {
            Segment segment = buffer.b;
            int iMin = (int) Math.min(j, segment.e - segment.d);
            this.b.setInput(segment.c, segment.d, iMin);
            a(false);
            buffer.c -= (long) iMin;
            segment.d += iMin;
            if (segment.d == segment.e) {
                buffer.b = segment.c();
                SegmentPool.a(segment);
            }
            j -= (long) iMin;
        }
    }

    @IgnoreJRERequirement
    private void a(boolean z) throws IOException {
        Segment segmentG;
        int iDeflate;
        Buffer bufferB = this.a.b();
        while (true) {
            segmentG = bufferB.g(1);
            if (z) {
                iDeflate = this.b.deflate(segmentG.c, segmentG.e, 8192 - segmentG.e, 2);
            } else {
                iDeflate = this.b.deflate(segmentG.c, segmentG.e, 8192 - segmentG.e);
            }
            if (iDeflate > 0) {
                segmentG.e += iDeflate;
                bufferB.c += (long) iDeflate;
                this.a.H();
            } else if (this.b.needsInput()) {
                break;
            }
        }
        if (segmentG.d == segmentG.e) {
            bufferB.b = segmentG.c();
            SegmentPool.a(segmentG);
        }
    }

    @Override // okio.Sink, java.io.Flushable
    public void flush() throws IOException {
        a(true);
        this.a.flush();
    }

    void a() throws IOException {
        this.b.finish();
        a(false);
    }

    @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (!this.c) {
            Throwable th = null;
            try {
                a();
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                this.b.end();
                th = th;
            } catch (Throwable th3) {
                th = th3;
                if (th != null) {
                    th = th;
                }
            }
            try {
                this.a.close();
            } catch (Throwable th4) {
                if (th == null) {
                    th = th4;
                }
            }
            this.c = true;
            if (th != null) {
                Util.a(th);
            }
        }
    }

    @Override // okio.Sink
    public Timeout timeout() {
        return this.a.timeout();
    }

    public String toString() {
        return "DeflaterSink(" + this.a + ")";
    }
}
