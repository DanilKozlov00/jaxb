package okio;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes.dex */
public final class InflaterSource implements Source {
    private final BufferedSource a;
    private final Inflater b;
    private int c;
    private boolean d;

    public InflaterSource(Source source, Inflater inflater) {
        this(Okio.a(source), inflater);
    }

    InflaterSource(BufferedSource bufferedSource, Inflater inflater) {
        if (bufferedSource == null) {
            throw new IllegalArgumentException("source == null");
        }
        if (inflater == null) {
            throw new IllegalArgumentException("inflater == null");
        }
        this.a = bufferedSource;
        this.b = inflater;
    }

    @Override // okio.Source
    public long read(Buffer buffer, long j) throws IOException {
        boolean zA;
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        }
        if (this.d) {
            throw new IllegalStateException("closed");
        }
        if (j == 0) {
            return 0L;
        }
        do {
            zA = a();
            try {
                Segment segmentG = buffer.g(1);
                int iInflate = this.b.inflate(segmentG.c, segmentG.e, (int) Math.min(j, 8192 - segmentG.e));
                if (iInflate > 0) {
                    segmentG.e += iInflate;
                    buffer.c += (long) iInflate;
                    return iInflate;
                }
                if (this.b.finished() || this.b.needsDictionary()) {
                    b();
                    if (segmentG.d == segmentG.e) {
                        buffer.b = segmentG.c();
                        SegmentPool.a(segmentG);
                    }
                    return -1L;
                }
            } catch (DataFormatException e) {
                throw new IOException(e);
            }
        } while (!zA);
        throw new EOFException("source exhausted prematurely");
    }

    public final boolean a() throws IOException {
        if (!this.b.needsInput()) {
            return false;
        }
        b();
        if (this.b.getRemaining() != 0) {
            throw new IllegalStateException("?");
        }
        if (this.a.f()) {
            return true;
        }
        Segment segment = this.a.b().b;
        this.c = segment.e - segment.d;
        this.b.setInput(segment.c, segment.d, this.c);
        return false;
    }

    private void b() throws IOException {
        if (this.c != 0) {
            int remaining = this.c - this.b.getRemaining();
            this.c -= remaining;
            this.a.i(remaining);
        }
    }

    @Override // okio.Source
    public Timeout timeout() {
        return this.a.timeout();
    }

    @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.d) {
            this.b.end();
            this.d = true;
            this.a.close();
        }
    }
}
