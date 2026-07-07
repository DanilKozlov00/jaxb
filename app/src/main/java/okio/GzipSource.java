package okio;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes.dex */
public final class GzipSource implements Source {
    private static final byte a = 1;
    private static final byte b = 2;
    private static final byte c = 3;
    private static final byte d = 4;
    private static final byte e = 0;
    private static final byte f = 1;
    private static final byte g = 2;
    private static final byte h = 3;
    private final BufferedSource j;
    private final Inflater k;
    private final InflaterSource l;
    private int i = 0;
    private final CRC32 m = new CRC32();

    public GzipSource(Source source) {
        if (source == null) {
            throw new IllegalArgumentException("source == null");
        }
        this.k = new Inflater(true);
        this.j = Okio.a(source);
        this.l = new InflaterSource(this.j, this.k);
    }

    @Override // okio.Source
    public long read(Buffer buffer, long j) throws IOException {
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        }
        if (j == 0) {
            return 0L;
        }
        if (this.i == 0) {
            a();
            this.i = 1;
        }
        if (this.i == 1) {
            long j2 = buffer.c;
            long j3 = this.l.read(buffer, j);
            if (j3 != -1) {
                a(buffer, j2, j3);
                return j3;
            }
            this.i = 2;
        }
        if (this.i == 2) {
            b();
            this.i = 3;
            if (!this.j.f()) {
                throw new IOException("gzip finished without exhausting source");
            }
        }
        return -1L;
    }

    private void a() throws IOException {
        this.j.a(10L);
        byte bC = this.j.b().c(3L);
        boolean z = ((bC >> 1) & 1) == 1;
        if (z) {
            a(this.j.b(), 0L, 10L);
        }
        a("ID1ID2", 8075, this.j.j());
        this.j.i(8L);
        if (((bC >> 2) & 1) == 1) {
            this.j.a(2L);
            if (z) {
                a(this.j.b(), 0L, 2L);
            }
            short sM = this.j.b().m();
            this.j.a(sM);
            if (z) {
                a(this.j.b(), 0L, sM);
            }
            this.j.i(sM);
        }
        if (((bC >> 3) & 1) == 1) {
            long jA = this.j.a((byte) 0);
            if (jA == -1) {
                throw new EOFException();
            }
            if (z) {
                a(this.j.b(), 0L, 1 + jA);
            }
            this.j.i(1 + jA);
        }
        if (((bC >> 4) & 1) == 1) {
            long jA2 = this.j.a((byte) 0);
            if (jA2 == -1) {
                throw new EOFException();
            }
            if (z) {
                a(this.j.b(), 0L, 1 + jA2);
            }
            this.j.i(1 + jA2);
        }
        if (z) {
            a("FHCRC", this.j.m(), (short) this.m.getValue());
            this.m.reset();
        }
    }

    private void b() throws IOException {
        a("CRC", this.j.n(), (int) this.m.getValue());
        a("ISIZE", this.j.n(), (int) this.k.getBytesWritten());
    }

    @Override // okio.Source
    public Timeout timeout() {
        return this.j.timeout();
    }

    @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.l.close();
    }

    private void a(Buffer buffer, long j, long j2) {
        Segment segment = buffer.b;
        while (j >= segment.e - segment.d) {
            j -= (long) (segment.e - segment.d);
            segment = segment.h;
        }
        while (j2 > 0) {
            int i = (int) (((long) segment.d) + j);
            int iMin = (int) Math.min(segment.e - i, j2);
            this.m.update(segment.c, i, iMin);
            j2 -= (long) iMin;
            segment = segment.h;
            j = 0;
        }
    }

    private void a(String str, int i, int i2) throws IOException {
        if (i2 != i) {
            throw new IOException(String.format("%s: actual 0x%08x != expected 0x%08x", str, Integer.valueOf(i2), Integer.valueOf(i)));
        }
    }
}
