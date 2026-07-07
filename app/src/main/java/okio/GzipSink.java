package okio;

import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Deflater;

/* JADX INFO: loaded from: classes.dex */
public final class GzipSink implements Sink {
    private final BufferedSink a;
    private final Deflater b;
    private final DeflaterSink c;
    private boolean d;
    private final CRC32 e = new CRC32();

    public GzipSink(Sink sink) {
        if (sink == null) {
            throw new IllegalArgumentException("sink == null");
        }
        this.b = new Deflater(-1, true);
        this.a = Okio.a(sink);
        this.c = new DeflaterSink(this.a, this.b);
        b();
    }

    @Override // okio.Sink
    public void write(Buffer buffer, long j) throws IOException {
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        }
        if (j != 0) {
            a(buffer, j);
            this.c.write(buffer, j);
        }
    }

    @Override // okio.Sink, java.io.Flushable
    public void flush() throws IOException {
        this.c.flush();
    }

    @Override // okio.Sink
    public Timeout timeout() {
        return this.a.timeout();
    }

    @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (!this.d) {
            Throwable th = null;
            try {
                this.c.a();
                c();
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
            this.d = true;
            if (th != null) {
                Util.a(th);
            }
        }
    }

    public final Deflater a() {
        return this.b;
    }

    private void b() {
        Buffer bufferB = this.a.b();
        bufferB.l(8075);
        bufferB.m(8);
        bufferB.m(0);
        bufferB.j(0);
        bufferB.m(0);
        bufferB.m(0);
    }

    private void c() throws IOException {
        this.a.i((int) this.e.getValue());
        this.a.i((int) this.b.getBytesRead());
    }

    private void a(Buffer buffer, long j) {
        Segment segment = buffer.b;
        while (j > 0) {
            int iMin = (int) Math.min(j, segment.e - segment.d);
            this.e.update(segment.c, segment.d, iMin);
            j -= (long) iMin;
            segment = segment.h;
        }
    }
}
