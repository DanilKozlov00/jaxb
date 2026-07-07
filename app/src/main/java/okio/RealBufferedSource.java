package okio;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
final class RealBufferedSource implements BufferedSource {
    public final Buffer a = new Buffer();
    public final Source b;
    boolean c;

    RealBufferedSource(Source source) {
        if (source == null) {
            throw new NullPointerException("source == null");
        }
        this.b = source;
    }

    @Override // okio.BufferedSource
    public Buffer b() {
        return this.a;
    }

    @Override // okio.Source
    public long read(Buffer buffer, long j) throws IOException {
        if (buffer == null) {
            throw new IllegalArgumentException("sink == null");
        }
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        }
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        if (this.a.c == 0 && this.b.read(this.a, 8192L) == -1) {
            return -1L;
        }
        return this.a.read(buffer, Math.min(j, this.a.c));
    }

    @Override // okio.BufferedSource
    public boolean f() throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        return this.a.f() && this.b.read(this.a, 8192L) == -1;
    }

    @Override // okio.BufferedSource
    public void a(long j) throws IOException {
        if (!b(j)) {
            throw new EOFException();
        }
    }

    @Override // okio.BufferedSource
    public boolean b(long j) throws IOException {
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        }
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        while (this.a.c < j) {
            if (this.b.read(this.a, 8192L) == -1) {
                return false;
            }
        }
        return true;
    }

    @Override // okio.BufferedSource
    public byte i() throws IOException {
        a(1L);
        return this.a.i();
    }

    @Override // okio.BufferedSource
    public ByteString r() throws IOException {
        this.a.a(this.b);
        return this.a.r();
    }

    @Override // okio.BufferedSource
    public ByteString d(long j) throws IOException {
        a(j);
        return this.a.d(j);
    }

    @Override // okio.BufferedSource
    public int a(Options options) throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        do {
            int iA = this.a.a(options, true);
            if (iA == -1) {
                return -1;
            }
            if (iA != -2) {
                this.a.i(options.a[iA].size());
                return iA;
            }
        } while (this.b.read(this.a, 8192L) != -1);
        return -1;
    }

    @Override // okio.BufferedSource
    public byte[] w() throws IOException {
        this.a.a(this.b);
        return this.a.w();
    }

    @Override // okio.BufferedSource
    public byte[] h(long j) throws IOException {
        a(j);
        return this.a.h(j);
    }

    @Override // okio.BufferedSource
    public int a(byte[] bArr) throws IOException {
        return a(bArr, 0, bArr.length);
    }

    @Override // okio.BufferedSource
    public void b(byte[] bArr) throws IOException {
        try {
            a(bArr.length);
            this.a.b(bArr);
        } catch (EOFException e) {
            int i = 0;
            while (this.a.c > 0) {
                int iA = this.a.a(bArr, i, (int) this.a.c);
                if (iA == -1) {
                    throw new AssertionError();
                }
                i += iA;
            }
            throw e;
        }
    }

    @Override // okio.BufferedSource
    public int a(byte[] bArr, int i, int i2) throws IOException {
        Util.a(bArr.length, i, i2);
        if (this.a.c == 0 && this.b.read(this.a, 8192L) == -1) {
            return -1;
        }
        return this.a.a(bArr, i, (int) Math.min(i2, this.a.c));
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) throws IOException {
        if (this.a.c == 0 && this.b.read(this.a, 8192L) == -1) {
            return -1;
        }
        return this.a.read(byteBuffer);
    }

    @Override // okio.BufferedSource
    public void a(Buffer buffer, long j) throws IOException {
        try {
            a(j);
            this.a.a(buffer, j);
        } catch (EOFException e) {
            buffer.a((Source) this.a);
            throw e;
        }
    }

    @Override // okio.BufferedSource
    public long a(Sink sink) throws IOException {
        if (sink == null) {
            throw new IllegalArgumentException("sink == null");
        }
        long j = 0;
        while (this.b.read(this.a, 8192L) != -1) {
            long jH = this.a.h();
            if (jH > 0) {
                j += jH;
                sink.write(this.a, jH);
            }
        }
        if (this.a.a() > 0) {
            long jA = j + this.a.a();
            sink.write(this.a, this.a.a());
            return jA;
        }
        return j;
    }

    @Override // okio.BufferedSource
    public String s() throws IOException {
        this.a.a(this.b);
        return this.a.s();
    }

    @Override // okio.BufferedSource
    public String e(long j) throws IOException {
        a(j);
        return this.a.e(j);
    }

    @Override // okio.BufferedSource
    public String a(Charset charset) throws IOException {
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        this.a.a(this.b);
        return this.a.a(charset);
    }

    @Override // okio.BufferedSource
    public String a(long j, Charset charset) throws IOException {
        a(j);
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        return this.a.a(j, charset);
    }

    @Override // okio.BufferedSource
    @Nullable
    public String t() throws IOException {
        long jA = a((byte) 10);
        if (jA != -1) {
            return this.a.g(jA);
        }
        if (this.a.c != 0) {
            return e(this.a.c);
        }
        return null;
    }

    @Override // okio.BufferedSource
    public String u() throws IOException {
        return f(Long.MAX_VALUE);
    }

    @Override // okio.BufferedSource
    public String f(long j) throws IOException {
        if (j < 0) {
            throw new IllegalArgumentException("limit < 0: " + j);
        }
        long j2 = j == Long.MAX_VALUE ? Long.MAX_VALUE : j + 1;
        long jA = a((byte) 10, 0L, j2);
        if (jA != -1) {
            return this.a.g(jA);
        }
        if (j2 < Long.MAX_VALUE && b(j2) && this.a.c(j2 - 1) == 13 && b(1 + j2) && this.a.c(j2) == 10) {
            return this.a.g(j2);
        }
        Buffer buffer = new Buffer();
        this.a.a(buffer, 0L, Math.min(32L, this.a.a()));
        throw new EOFException("\\n not found: limit=" + Math.min(this.a.a(), j) + " content=" + buffer.r().hex() + (char) 8230);
    }

    @Override // okio.BufferedSource
    public int v() throws IOException {
        a(1L);
        byte bC = this.a.c(0L);
        if ((bC & 224) == 192) {
            a(2L);
        } else if ((bC & 240) == 224) {
            a(3L);
        } else if ((bC & 248) == 240) {
            a(4L);
        }
        return this.a.v();
    }

    @Override // okio.BufferedSource
    public short j() throws IOException {
        a(2L);
        return this.a.j();
    }

    @Override // okio.BufferedSource
    public short m() throws IOException {
        a(2L);
        return this.a.m();
    }

    @Override // okio.BufferedSource
    public int k() throws IOException {
        a(4L);
        return this.a.k();
    }

    @Override // okio.BufferedSource
    public int n() throws IOException {
        a(4L);
        return this.a.n();
    }

    @Override // okio.BufferedSource
    public long l() throws IOException {
        a(8L);
        return this.a.l();
    }

    @Override // okio.BufferedSource
    public long o() throws IOException {
        a(8L);
        return this.a.o();
    }

    @Override // okio.BufferedSource
    public long p() throws IOException {
        a(1L);
        for (int i = 0; b(i + 1); i++) {
            byte bC = this.a.c(i);
            if ((bC < 48 || bC > 57) && (i != 0 || bC != 45)) {
                if (i == 0) {
                    throw new NumberFormatException(String.format("Expected leading [0-9] or '-' character but was %#x", Byte.valueOf(bC)));
                }
                return this.a.p();
            }
        }
        return this.a.p();
    }

    @Override // okio.BufferedSource
    public long q() throws IOException {
        a(1L);
        for (int i = 0; b(i + 1); i++) {
            byte bC = this.a.c(i);
            if ((bC < 48 || bC > 57) && ((bC < 97 || bC > 102) && (bC < 65 || bC > 70))) {
                if (i == 0) {
                    throw new NumberFormatException(String.format("Expected leading [0-9a-fA-F] character but was %#x", Byte.valueOf(bC)));
                }
                return this.a.q();
            }
        }
        return this.a.q();
    }

    @Override // okio.BufferedSource
    public void i(long j) throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        while (j > 0) {
            if (this.a.c == 0 && this.b.read(this.a, 8192L) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j, this.a.a());
            this.a.i(jMin);
            j -= jMin;
        }
    }

    @Override // okio.BufferedSource
    public long a(byte b) throws IOException {
        return a(b, 0L, Long.MAX_VALUE);
    }

    @Override // okio.BufferedSource
    public long a(byte b, long j) throws IOException {
        return a(b, j, Long.MAX_VALUE);
    }

    @Override // okio.BufferedSource
    public long a(byte b, long j, long j2) throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        if (j < 0 || j2 < j) {
            throw new IllegalArgumentException(String.format("fromIndex=%s toIndex=%s", Long.valueOf(j), Long.valueOf(j2)));
        }
        long jMax = j;
        while (jMax < j2) {
            long jA = this.a.a(b, jMax, j2);
            if (jA == -1) {
                long j3 = this.a.c;
                if (j3 >= j2 || this.b.read(this.a, 8192L) == -1) {
                    return -1L;
                }
                jMax = Math.max(jMax, j3);
            } else {
                return jA;
            }
        }
        return -1L;
    }

    @Override // okio.BufferedSource
    public long b(ByteString byteString) throws IOException {
        return a(byteString, 0L);
    }

    @Override // okio.BufferedSource
    public long a(ByteString byteString, long j) throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        while (true) {
            long jA = this.a.a(byteString, j);
            if (jA == -1) {
                long j2 = this.a.c;
                if (this.b.read(this.a, 8192L) == -1) {
                    return -1L;
                }
                j = Math.max(j, (j2 - ((long) byteString.size())) + 1);
            } else {
                return jA;
            }
        }
    }

    @Override // okio.BufferedSource
    public long c(ByteString byteString) throws IOException {
        return b(byteString, 0L);
    }

    @Override // okio.BufferedSource
    public long b(ByteString byteString, long j) throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        while (true) {
            long jB = this.a.b(byteString, j);
            if (jB == -1) {
                long j2 = this.a.c;
                if (this.b.read(this.a, 8192L) == -1) {
                    return -1L;
                }
                j = Math.max(j, j2);
            } else {
                return jB;
            }
        }
    }

    @Override // okio.BufferedSource
    public boolean a(long j, ByteString byteString) throws IOException {
        return a(j, byteString, 0, byteString.size());
    }

    @Override // okio.BufferedSource
    public boolean a(long j, ByteString byteString, int i, int i2) throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        if (j < 0 || i < 0 || i2 < 0 || byteString.size() - i < i2) {
            return false;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            long j2 = ((long) i3) + j;
            if (!b(1 + j2) || this.a.c(j2) != byteString.getByte(i + i3)) {
                return false;
            }
        }
        return true;
    }

    @Override // okio.BufferedSource
    public InputStream g() {
        return new InputStream() { // from class: okio.RealBufferedSource.1
            @Override // java.io.InputStream
            public int read() throws IOException {
                if (RealBufferedSource.this.c) {
                    throw new IOException("closed");
                }
                if (RealBufferedSource.this.a.c == 0 && RealBufferedSource.this.b.read(RealBufferedSource.this.a, 8192L) == -1) {
                    return -1;
                }
                return RealBufferedSource.this.a.i() & 255;
            }

            @Override // java.io.InputStream
            public int read(byte[] bArr, int i, int i2) throws IOException {
                if (RealBufferedSource.this.c) {
                    throw new IOException("closed");
                }
                Util.a(bArr.length, i, i2);
                if (RealBufferedSource.this.a.c == 0 && RealBufferedSource.this.b.read(RealBufferedSource.this.a, 8192L) == -1) {
                    return -1;
                }
                return RealBufferedSource.this.a.a(bArr, i, i2);
            }

            @Override // java.io.InputStream
            public int available() throws IOException {
                if (RealBufferedSource.this.c) {
                    throw new IOException("closed");
                }
                return (int) Math.min(RealBufferedSource.this.a.c, 2147483647L);
            }

            @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                RealBufferedSource.this.close();
            }

            public String toString() {
                return RealBufferedSource.this + ".inputStream()";
            }
        };
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.c;
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable, okio.Source
    public void close() throws IOException {
        if (!this.c) {
            this.c = true;
            this.b.close();
            this.a.x();
        }
    }

    @Override // okio.Source
    public Timeout timeout() {
        return this.b.timeout();
    }

    public String toString() {
        return "buffer(" + this.b + ")";
    }
}
