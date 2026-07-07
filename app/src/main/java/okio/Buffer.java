package okio;

import com.tencent.tinker.android.dx.instruction.Opcodes;
import ecarx.view.KeyEvent;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public final class Buffer implements Cloneable, ByteChannel, BufferedSink, BufferedSource {
    static final int a = 65533;
    private static final byte[] d = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};

    @Nullable
    Segment b;
    long c;

    public final long a() {
        return this.c;
    }

    @Override // okio.BufferedSink, okio.BufferedSource
    public Buffer b() {
        return this;
    }

    @Override // okio.BufferedSink
    public OutputStream c() {
        return new OutputStream() { // from class: okio.Buffer.1
            @Override // java.io.OutputStream
            public void write(int i) {
                Buffer.this.m((int) ((byte) i));
            }

            @Override // java.io.OutputStream
            public void write(byte[] bArr, int i, int i2) {
                Buffer.this.c(bArr, i, i2);
            }

            @Override // java.io.OutputStream, java.io.Flushable
            public void flush() {
            }

            @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
            }

            public String toString() {
                return Buffer.this + ".outputStream()";
            }
        };
    }

    @Override // okio.BufferedSink
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Buffer H() {
        return this;
    }

    @Override // okio.BufferedSink
    public BufferedSink e() {
        return this;
    }

    @Override // okio.BufferedSource
    public boolean f() {
        return this.c == 0;
    }

    @Override // okio.BufferedSource
    public void a(long j) throws EOFException {
        if (this.c < j) {
            throw new EOFException();
        }
    }

    @Override // okio.BufferedSource
    public boolean b(long j) {
        return this.c >= j;
    }

    @Override // okio.BufferedSource
    public InputStream g() {
        return new InputStream() { // from class: okio.Buffer.2
            @Override // java.io.InputStream
            public int read() {
                if (Buffer.this.c > 0) {
                    return Buffer.this.i() & 255;
                }
                return -1;
            }

            @Override // java.io.InputStream
            public int read(byte[] bArr, int i, int i2) {
                return Buffer.this.a(bArr, i, i2);
            }

            @Override // java.io.InputStream
            public int available() {
                return (int) Math.min(Buffer.this.c, 2147483647L);
            }

            @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
            }

            public String toString() {
                return Buffer.this + ".inputStream()";
            }
        };
    }

    public final Buffer a(OutputStream outputStream) throws IOException {
        return a(outputStream, 0L, this.c);
    }

    public final Buffer a(OutputStream outputStream, long j, long j2) throws IOException {
        if (outputStream == null) {
            throw new IllegalArgumentException("out == null");
        }
        Util.a(this.c, j, j2);
        if (j2 != 0) {
            Segment segment = this.b;
            while (j >= segment.e - segment.d) {
                j -= (long) (segment.e - segment.d);
                segment = segment.h;
            }
            while (j2 > 0) {
                int i = (int) (((long) segment.d) + j);
                int iMin = (int) Math.min(segment.e - i, j2);
                outputStream.write(segment.c, i, iMin);
                j2 -= (long) iMin;
                segment = segment.h;
                j = 0;
            }
        }
        return this;
    }

    public final Buffer a(Buffer buffer, long j, long j2) {
        if (buffer == null) {
            throw new IllegalArgumentException("out == null");
        }
        Util.a(this.c, j, j2);
        if (j2 != 0) {
            buffer.c += j2;
            Segment segment = this.b;
            while (j >= segment.e - segment.d) {
                j -= (long) (segment.e - segment.d);
                segment = segment.h;
            }
            while (j2 > 0) {
                Segment segmentA = segment.a();
                segmentA.d = (int) (((long) segmentA.d) + j);
                segmentA.e = Math.min(segmentA.d + ((int) j2), segmentA.e);
                if (buffer.b == null) {
                    segmentA.i = segmentA;
                    segmentA.h = segmentA;
                    buffer.b = segmentA;
                } else {
                    buffer.b.i.a(segmentA);
                }
                j2 -= (long) (segmentA.e - segmentA.d);
                segment = segment.h;
                j = 0;
            }
        }
        return this;
    }

    public final Buffer b(OutputStream outputStream) throws IOException {
        return a(outputStream, this.c);
    }

    public final Buffer a(OutputStream outputStream, long j) throws IOException {
        Segment segmentC;
        if (outputStream == null) {
            throw new IllegalArgumentException("out == null");
        }
        Util.a(this.c, 0L, j);
        Segment segment = this.b;
        while (j > 0) {
            int iMin = (int) Math.min(j, segment.e - segment.d);
            outputStream.write(segment.c, segment.d, iMin);
            segment.d += iMin;
            this.c -= (long) iMin;
            j -= (long) iMin;
            if (segment.d == segment.e) {
                segmentC = segment.c();
                this.b = segmentC;
                SegmentPool.a(segment);
            } else {
                segmentC = segment;
            }
            segment = segmentC;
        }
        return this;
    }

    public final Buffer a(InputStream inputStream) throws IOException {
        a(inputStream, Long.MAX_VALUE, true);
        return this;
    }

    public final Buffer a(InputStream inputStream, long j) throws IOException {
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        }
        a(inputStream, j, false);
        return this;
    }

    private void a(InputStream inputStream, long j, boolean z) throws IOException {
        if (inputStream == null) {
            throw new IllegalArgumentException("in == null");
        }
        while (true) {
            if (j > 0 || z) {
                Segment segmentG = g(1);
                int i = inputStream.read(segmentG.c, segmentG.e, (int) Math.min(j, 8192 - segmentG.e));
                if (i == -1) {
                    if (!z) {
                        throw new EOFException();
                    }
                    return;
                } else {
                    segmentG.e += i;
                    this.c += (long) i;
                    j -= (long) i;
                }
            } else {
                return;
            }
        }
    }

    public final long h() {
        long j = this.c;
        if (j == 0) {
            return 0L;
        }
        Segment segment = this.b.i;
        if (segment.e < 8192 && segment.g) {
            return j - ((long) (segment.e - segment.d));
        }
        return j;
    }

    @Override // okio.BufferedSource
    public byte i() {
        if (this.c == 0) {
            throw new IllegalStateException("size == 0");
        }
        Segment segment = this.b;
        int i = segment.d;
        int i2 = segment.e;
        int i3 = i + 1;
        byte b = segment.c[i];
        this.c--;
        if (i3 == i2) {
            this.b = segment.c();
            SegmentPool.a(segment);
        } else {
            segment.d = i3;
        }
        return b;
    }

    public final byte c(long j) {
        Util.a(this.c, j, 1L);
        if (this.c - j > j) {
            Segment segment = this.b;
            while (true) {
                int i = segment.e - segment.d;
                if (j < i) {
                    return segment.c[segment.d + ((int) j)];
                }
                j -= (long) i;
                segment = segment.h;
            }
        } else {
            long j2 = j - this.c;
            Segment segment2 = this.b.i;
            while (true) {
                j2 += (long) (segment2.e - segment2.d);
                if (j2 >= 0) {
                    return segment2.c[segment2.d + ((int) j2)];
                }
                segment2 = segment2.i;
            }
        }
    }

    @Override // okio.BufferedSource
    public short j() {
        if (this.c < 2) {
            throw new IllegalStateException("size < 2: " + this.c);
        }
        Segment segment = this.b;
        int i = segment.d;
        int i2 = segment.e;
        if (i2 - i < 2) {
            return (short) (((i() & 255) << 8) | (i() & 255));
        }
        byte[] bArr = segment.c;
        int i3 = i + 1;
        int i4 = i3 + 1;
        int i5 = ((bArr[i] & 255) << 8) | (bArr[i3] & 255);
        this.c -= 2;
        if (i4 == i2) {
            this.b = segment.c();
            SegmentPool.a(segment);
        } else {
            segment.d = i4;
        }
        return (short) i5;
    }

    @Override // okio.BufferedSource
    public int k() {
        if (this.c < 4) {
            throw new IllegalStateException("size < 4: " + this.c);
        }
        Segment segment = this.b;
        int i = segment.d;
        int i2 = segment.e;
        if (i2 - i < 4) {
            return ((i() & 255) << 24) | ((i() & 255) << 16) | ((i() & 255) << 8) | (i() & 255);
        }
        byte[] bArr = segment.c;
        int i3 = i + 1;
        int i4 = i3 + 1;
        int i5 = ((bArr[i] & 255) << 24) | ((bArr[i3] & 255) << 16);
        int i6 = i4 + 1;
        int i7 = i5 | ((bArr[i4] & 255) << 8);
        int i8 = i6 + 1;
        int i9 = i7 | (bArr[i6] & 255);
        this.c -= 4;
        if (i8 == i2) {
            this.b = segment.c();
            SegmentPool.a(segment);
            return i9;
        }
        segment.d = i8;
        return i9;
    }

    @Override // okio.BufferedSource
    public long l() {
        if (this.c < 8) {
            throw new IllegalStateException("size < 8: " + this.c);
        }
        Segment segment = this.b;
        int i = segment.d;
        int i2 = segment.e;
        if (i2 - i < 8) {
            return ((((long) k()) & 4294967295L) << 32) | (((long) k()) & 4294967295L);
        }
        byte[] bArr = segment.c;
        int i3 = i + 1;
        long j = (((long) bArr[i]) & 255) << 56;
        int i4 = i3 + 1;
        long j2 = ((((long) bArr[i3]) & 255) << 48) | j;
        int i5 = i4 + 1;
        long j3 = j2 | ((((long) bArr[i4]) & 255) << 40);
        int i6 = i5 + 1;
        long j4 = j3 | ((((long) bArr[i5]) & 255) << 32);
        int i7 = i6 + 1;
        long j5 = j4 | ((((long) bArr[i6]) & 255) << 24);
        int i8 = i7 + 1;
        long j6 = j5 | ((((long) bArr[i7]) & 255) << 16);
        int i9 = i8 + 1;
        int i10 = i9 + 1;
        long j7 = (((long) bArr[i9]) & 255) | j6 | ((((long) bArr[i8]) & 255) << 8);
        this.c -= 8;
        if (i10 == i2) {
            this.b = segment.c();
            SegmentPool.a(segment);
            return j7;
        }
        segment.d = i10;
        return j7;
    }

    @Override // okio.BufferedSource
    public short m() {
        return Util.a(j());
    }

    @Override // okio.BufferedSource
    public int n() {
        return Util.a(k());
    }

    @Override // okio.BufferedSource
    public long o() {
        return Util.a(l());
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d0 A[EDGE_INSN: B:47:0x00d0->B:39:0x00d0 BREAK  A[LOOP:0: B:7:0x001f->B:49:?], SYNTHETIC] */
    @Override // okio.BufferedSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long p() {
        /*
            Method dump skipped, instruction units count: 226
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Buffer.p():long");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00bd  */
    @Override // okio.BufferedSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long q() {
        /*
            r14 = this;
            r1 = 0
            r6 = 0
            long r2 = r14.c
            int r0 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r0 != 0) goto L12
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "size == 0"
            r0.<init>(r1)
            throw r0
        L12:
            r0 = r1
            r2 = r1
            r4 = r6
        L15:
            okio.Segment r8 = r14.b
            byte[] r9 = r8.c
            int r3 = r8.d
            int r10 = r8.e
            r1 = r2
        L1e:
            if (r3 >= r10) goto L99
            r11 = r9[r3]
            r2 = 48
            if (r11 < r2) goto L5e
            r2 = 57
            if (r11 > r2) goto L5e
            int r2 = r11 + (-48)
        L2c:
            r12 = -1152921504606846976(0xf000000000000000, double:-3.105036184601418E231)
            long r12 = r12 & r4
            int r12 = (r12 > r6 ? 1 : (r12 == r6 ? 0 : -1))
            if (r12 == 0) goto Lb2
            okio.Buffer r0 = new okio.Buffer
            r0.<init>()
            okio.Buffer r0 = r0.n(r4)
            okio.Buffer r0 = r0.m(r11)
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Number too large: "
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r0 = r0.s()
            java.lang.StringBuilder r0 = r2.append(r0)
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        L5e:
            r2 = 97
            if (r11 < r2) goto L6b
            r2 = 102(0x66, float:1.43E-43)
            if (r11 > r2) goto L6b
            int r2 = r11 + (-97)
            int r2 = r2 + 10
            goto L2c
        L6b:
            r2 = 65
            if (r11 < r2) goto L78
            r2 = 70
            if (r11 > r2) goto L78
            int r2 = r11 + (-65)
            int r2 = r2 + 10
            goto L2c
        L78:
            if (r1 != 0) goto L98
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Expected leading [0-9a-fA-F] character but was 0x"
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = java.lang.Integer.toHexString(r11)
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L98:
            r0 = 1
        L99:
            if (r3 != r10) goto Lbd
            okio.Segment r2 = r8.c()
            r14.b = r2
            okio.SegmentPool.a(r8)
        La4:
            if (r0 != 0) goto Laa
            okio.Segment r2 = r14.b
            if (r2 != 0) goto Lc0
        Laa:
            long r2 = r14.c
            long r0 = (long) r1
            long r0 = r2 - r0
            r14.c = r0
            return r4
        Lb2:
            r11 = 4
            long r4 = r4 << r11
            long r12 = (long) r2
            long r4 = r4 | r12
            int r2 = r3 + 1
            int r1 = r1 + 1
            r3 = r2
            goto L1e
        Lbd:
            r8.d = r3
            goto La4
        Lc0:
            r2 = r1
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Buffer.q():long");
    }

    @Override // okio.BufferedSource
    public ByteString r() {
        return new ByteString(w());
    }

    @Override // okio.BufferedSource
    public ByteString d(long j) throws EOFException {
        return new ByteString(h(j));
    }

    @Override // okio.BufferedSource
    public int a(Options options) {
        int iA = a(options, false);
        if (iA == -1) {
            return -1;
        }
        try {
            i(options.a[iA].size());
            return iA;
        } catch (EOFException e) {
            throw new AssertionError();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0028, code lost:
    
        if (r14 == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002a, code lost:
    
        return -2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:?, code lost:
    
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    int a(okio.Options r13, boolean r14) {
        /*
            r12 = this;
            okio.Segment r6 = r12.b
            if (r6 != 0) goto Lf
            if (r14 == 0) goto L8
            r0 = -2
        L7:
            return r0
        L8:
            okio.ByteString r0 = okio.ByteString.EMPTY
            int r0 = r13.indexOf(r0)
            goto L7
        Lf:
            byte[] r4 = r6.c
            int r3 = r6.d
            int r2 = r6.e
            int[] r9 = r13.b
            r1 = 0
            r0 = -1
            r5 = r6
        L1a:
            int r7 = r1 + 1
            r8 = r9[r1]
            int r1 = r7 + 1
            r7 = r9[r7]
            r10 = -1
            if (r7 == r10) goto L26
            r0 = r7
        L26:
            if (r5 != 0) goto L2c
        L28:
            if (r14 == 0) goto L7
            r0 = -2
            goto L7
        L2c:
            if (r8 >= 0) goto L5e
            int r7 = r8 * (-1)
            int r10 = r1 + r7
            r7 = r2
        L33:
            int r8 = r3 + 1
            r2 = r4[r3]
            r3 = r2 & 255(0xff, float:3.57E-43)
            int r2 = r1 + 1
            r1 = r9[r1]
            if (r3 != r1) goto L7
            if (r2 != r10) goto L5a
            r1 = 1
        L42:
            if (r8 != r7) goto L84
            okio.Segment r5 = r5.h
            int r3 = r5.d
            byte[] r4 = r5.c
            int r7 = r5.e
            if (r5 != r6) goto L51
            if (r1 == 0) goto L28
            r5 = 0
        L51:
            if (r1 == 0) goto L5c
            r1 = r9[r2]
            r2 = r7
        L56:
            if (r1 < 0) goto L80
            r0 = r1
            goto L7
        L5a:
            r1 = 0
            goto L42
        L5c:
            r1 = r2
            goto L33
        L5e:
            int r7 = r3 + 1
            r3 = r4[r3]
            r3 = r3 & 255(0xff, float:3.57E-43)
            int r10 = r1 + r8
        L66:
            if (r1 == r10) goto L7
            r11 = r9[r1]
            if (r3 != r11) goto L7d
            int r1 = r1 + r8
            r1 = r9[r1]
            if (r7 != r2) goto L82
            okio.Segment r5 = r5.h
            int r3 = r5.d
            byte[] r4 = r5.c
            int r2 = r5.e
            if (r5 != r6) goto L56
            r5 = 0
            goto L56
        L7d:
            int r1 = r1 + 1
            goto L66
        L80:
            int r1 = -r1
            goto L1a
        L82:
            r3 = r7
            goto L56
        L84:
            r3 = r8
            goto L51
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Buffer.a(okio.Options, boolean):int");
    }

    @Override // okio.BufferedSource
    public void a(Buffer buffer, long j) throws EOFException {
        if (this.c < j) {
            buffer.write(this, this.c);
            throw new EOFException();
        }
        buffer.write(this, j);
    }

    @Override // okio.BufferedSource
    public long a(Sink sink) throws IOException {
        long j = this.c;
        if (j > 0) {
            sink.write(this, j);
        }
        return j;
    }

    @Override // okio.BufferedSource
    public String s() {
        try {
            return a(this.c, Util.a);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // okio.BufferedSource
    public String e(long j) throws EOFException {
        return a(j, Util.a);
    }

    @Override // okio.BufferedSource
    public String a(Charset charset) {
        try {
            return a(this.c, charset);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // okio.BufferedSource
    public String a(long j, Charset charset) throws EOFException {
        Util.a(this.c, 0L, j);
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        if (j > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j);
        }
        if (j == 0) {
            return "";
        }
        Segment segment = this.b;
        if (((long) segment.d) + j > segment.e) {
            return new String(h(j), charset);
        }
        String str = new String(segment.c, segment.d, (int) j, charset);
        segment.d = (int) (((long) segment.d) + j);
        this.c -= j;
        if (segment.d == segment.e) {
            this.b = segment.c();
            SegmentPool.a(segment);
            return str;
        }
        return str;
    }

    @Override // okio.BufferedSource
    @Nullable
    public String t() throws EOFException {
        long jA = a((byte) 10);
        if (jA != -1) {
            return g(jA);
        }
        if (this.c != 0) {
            return e(this.c);
        }
        return null;
    }

    @Override // okio.BufferedSource
    public String u() throws EOFException {
        return f(Long.MAX_VALUE);
    }

    @Override // okio.BufferedSource
    public String f(long j) throws EOFException {
        if (j < 0) {
            throw new IllegalArgumentException("limit < 0: " + j);
        }
        long j2 = j != Long.MAX_VALUE ? j + 1 : Long.MAX_VALUE;
        long jA = a((byte) 10, 0L, j2);
        if (jA != -1) {
            return g(jA);
        }
        if (j2 < a() && c(j2 - 1) == 13 && c(j2) == 10) {
            return g(j2);
        }
        Buffer buffer = new Buffer();
        a(buffer, 0L, Math.min(32L, a()));
        throw new EOFException("\\n not found: limit=" + Math.min(a(), j) + " content=" + buffer.r().hex() + (char) 8230);
    }

    String g(long j) throws EOFException {
        if (j > 0 && c(j - 1) == 13) {
            String strE = e(j - 1);
            i(2L);
            return strE;
        }
        String strE2 = e(j);
        i(1L);
        return strE2;
    }

    @Override // okio.BufferedSource
    public int v() throws EOFException {
        int i;
        int i2;
        int i3;
        if (this.c == 0) {
            throw new EOFException();
        }
        byte bC = c(0L);
        if ((bC & 128) == 0) {
            i = bC & 127;
            i3 = 0;
            i2 = 1;
        } else if ((bC & 224) == 192) {
            i = bC & 31;
            i2 = 2;
            i3 = 128;
        } else if ((bC & 240) == 224) {
            i = bC & 15;
            i2 = 3;
            i3 = 2048;
        } else if ((bC & 248) == 240) {
            i = bC & 7;
            i2 = 4;
            i3 = 65536;
        } else {
            i(1L);
            return a;
        }
        if (this.c < i2) {
            throw new EOFException("size < " + i2 + ": " + this.c + " (to read code point prefixed 0x" + Integer.toHexString(bC) + ")");
        }
        for (int i4 = 1; i4 < i2; i4++) {
            byte bC2 = c(i4);
            if ((bC2 & 192) == 128) {
                i = (i << 6) | (bC2 & 63);
            } else {
                i(i4);
                return a;
            }
        }
        i(i2);
        if (i > 1114111) {
            return a;
        }
        if ((i < 55296 || i > 57343) && i >= i3) {
            return i;
        }
        return a;
    }

    @Override // okio.BufferedSource
    public byte[] w() {
        try {
            return h(this.c);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // okio.BufferedSource
    public byte[] h(long j) throws EOFException {
        Util.a(this.c, 0L, j);
        if (j > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j);
        }
        byte[] bArr = new byte[(int) j];
        b(bArr);
        return bArr;
    }

    @Override // okio.BufferedSource
    public int a(byte[] bArr) {
        return a(bArr, 0, bArr.length);
    }

    @Override // okio.BufferedSource
    public void b(byte[] bArr) throws EOFException {
        int i = 0;
        while (i < bArr.length) {
            int iA = a(bArr, i, bArr.length - i);
            if (iA == -1) {
                throw new EOFException();
            }
            i += iA;
        }
    }

    @Override // okio.BufferedSource
    public int a(byte[] bArr, int i, int i2) {
        Util.a(bArr.length, i, i2);
        Segment segment = this.b;
        if (segment == null) {
            return -1;
        }
        int iMin = Math.min(i2, segment.e - segment.d);
        System.arraycopy(segment.c, segment.d, bArr, i, iMin);
        segment.d += iMin;
        this.c -= (long) iMin;
        if (segment.d == segment.e) {
            this.b = segment.c();
            SegmentPool.a(segment);
            return iMin;
        }
        return iMin;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) throws IOException {
        Segment segment = this.b;
        if (segment == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), segment.e - segment.d);
        byteBuffer.put(segment.c, segment.d, iMin);
        segment.d += iMin;
        this.c -= (long) iMin;
        if (segment.d == segment.e) {
            this.b = segment.c();
            SegmentPool.a(segment);
            return iMin;
        }
        return iMin;
    }

    public final void x() {
        try {
            i(this.c);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // okio.BufferedSource
    public void i(long j) throws EOFException {
        while (j > 0) {
            if (this.b == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j, this.b.e - this.b.d);
            this.c -= (long) iMin;
            j -= (long) iMin;
            Segment segment = this.b;
            segment.d = iMin + segment.d;
            if (this.b.d == this.b.e) {
                Segment segment2 = this.b;
                this.b = segment2.c();
                SegmentPool.a(segment2);
            }
        }
    }

    @Override // okio.BufferedSink
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Buffer g(ByteString byteString) {
        if (byteString == null) {
            throw new IllegalArgumentException("byteString == null");
        }
        byteString.write(this);
        return this;
    }

    @Override // okio.BufferedSink
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Buffer b(String str) {
        return b(str, 0, str.length());
    }

    @Override // okio.BufferedSink
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Buffer b(String str, int i, int i2) {
        int i3;
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (i < 0) {
            throw new IllegalArgumentException("beginIndex < 0: " + i);
        }
        if (i2 < i) {
            throw new IllegalArgumentException("endIndex < beginIndex: " + i2 + " < " + i);
        }
        if (i2 > str.length()) {
            throw new IllegalArgumentException("endIndex > string.length: " + i2 + " > " + str.length());
        }
        while (i < i2) {
            char cCharAt = str.charAt(i);
            if (cCharAt < 128) {
                Segment segmentG = g(1);
                byte[] bArr = segmentG.c;
                int i4 = segmentG.e - i;
                int iMin = Math.min(i2, 8192 - i4);
                i3 = i + 1;
                bArr[i4 + i] = (byte) cCharAt;
                while (i3 < iMin) {
                    char cCharAt2 = str.charAt(i3);
                    if (cCharAt2 >= 128) {
                        break;
                    }
                    bArr[i3 + i4] = (byte) cCharAt2;
                    i3++;
                }
                int i5 = (i3 + i4) - segmentG.e;
                segmentG.e += i5;
                this.c += (long) i5;
            } else if (cCharAt < 2048) {
                m((cCharAt >> 6) | Opcodes.AND_LONG_2ADDR);
                m((cCharAt & '?') | 128);
                i3 = i + 1;
            } else if (cCharAt < 55296 || cCharAt > 57343) {
                m((cCharAt >> '\f') | 224);
                m(((cCharAt >> 6) & 63) | 128);
                m((cCharAt & '?') | 128);
                i3 = i + 1;
            } else {
                char cCharAt3 = i + 1 < i2 ? str.charAt(i + 1) : (char) 0;
                if (cCharAt > 56319 || cCharAt3 < 56320 || cCharAt3 > 57343) {
                    m(63);
                    i++;
                } else {
                    int i6 = ((cCharAt3 & 9215) | ((cCharAt & 10239) << 10)) + 65536;
                    m((i6 >> 18) | KeyEvent.w);
                    m(((i6 >> 12) & 63) | 128);
                    m(((i6 >> 6) & 63) | 128);
                    m((i6 & 63) | 128);
                    i3 = i + 2;
                }
            }
            i = i3;
        }
        return this;
    }

    @Override // okio.BufferedSink
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Buffer n(int i) {
        if (i < 128) {
            m(i);
        } else if (i < 2048) {
            m((i >> 6) | Opcodes.AND_LONG_2ADDR);
            m((i & 63) | 128);
        } else if (i < 65536) {
            if (i >= 55296 && i <= 57343) {
                m(63);
            } else {
                m((i >> 12) | 224);
                m(((i >> 6) & 63) | 128);
                m((i & 63) | 128);
            }
        } else if (i <= 1114111) {
            m((i >> 18) | KeyEvent.w);
            m(((i >> 12) & 63) | 128);
            m(((i >> 6) & 63) | 128);
            m((i & 63) | 128);
        } else {
            throw new IllegalArgumentException("Unexpected code point: " + Integer.toHexString(i));
        }
        return this;
    }

    @Override // okio.BufferedSink
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Buffer b(String str, Charset charset) {
        return b(str, 0, str.length(), charset);
    }

    @Override // okio.BufferedSink
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Buffer b(String str, int i, int i2, Charset charset) {
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (i < 0) {
            throw new IllegalAccessError("beginIndex < 0: " + i);
        }
        if (i2 < i) {
            throw new IllegalArgumentException("endIndex < beginIndex: " + i2 + " < " + i);
        }
        if (i2 > str.length()) {
            throw new IllegalArgumentException("endIndex > string.length: " + i2 + " > " + str.length());
        }
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        if (charset.equals(Util.a)) {
            return b(str, i, i2);
        }
        byte[] bytes = str.substring(i, i2).getBytes(charset);
        return c(bytes, 0, bytes.length);
    }

    @Override // okio.BufferedSink
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Buffer d(byte[] bArr) {
        if (bArr == null) {
            throw new IllegalArgumentException("source == null");
        }
        return c(bArr, 0, bArr.length);
    }

    @Override // okio.BufferedSink
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Buffer c(byte[] bArr, int i, int i2) {
        if (bArr == null) {
            throw new IllegalArgumentException("source == null");
        }
        Util.a(bArr.length, i, i2);
        int i3 = i + i2;
        while (i < i3) {
            Segment segmentG = g(1);
            int iMin = Math.min(i3 - i, 8192 - segmentG.e);
            System.arraycopy(bArr, i, segmentG.c, segmentG.e, iMin);
            i += iMin;
            segmentG.e = iMin + segmentG.e;
        }
        this.c += (long) i2;
        return this;
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer == null) {
            throw new IllegalArgumentException("source == null");
        }
        int iRemaining = byteBuffer.remaining();
        int i = iRemaining;
        while (i > 0) {
            Segment segmentG = g(1);
            int iMin = Math.min(i, 8192 - segmentG.e);
            byteBuffer.get(segmentG.c, segmentG.e, iMin);
            i -= iMin;
            segmentG.e = iMin + segmentG.e;
        }
        this.c += (long) iRemaining;
        return iRemaining;
    }

    @Override // okio.BufferedSink
    public long a(Source source) throws IOException {
        if (source == null) {
            throw new IllegalArgumentException("source == null");
        }
        long j = 0;
        while (true) {
            long j2 = source.read(this, 8192L);
            if (j2 != -1) {
                j += j2;
            } else {
                return j;
            }
        }
    }

    @Override // okio.BufferedSink
    public BufferedSink a(Source source, long j) throws IOException {
        while (j > 0) {
            long j2 = source.read(this, j);
            if (j2 == -1) {
                throw new EOFException();
            }
            j -= j2;
        }
        return this;
    }

    @Override // okio.BufferedSink
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Buffer m(int i) {
        Segment segmentG = g(1);
        byte[] bArr = segmentG.c;
        int i2 = segmentG.e;
        segmentG.e = i2 + 1;
        bArr[i2] = (byte) i;
        this.c++;
        return this;
    }

    @Override // okio.BufferedSink
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Buffer l(int i) {
        Segment segmentG = g(2);
        byte[] bArr = segmentG.c;
        int i2 = segmentG.e;
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((i >>> 8) & 255);
        bArr[i3] = (byte) (i & 255);
        segmentG.e = i3 + 1;
        this.c += 2;
        return this;
    }

    @Override // okio.BufferedSink
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Buffer k(int i) {
        return l((int) Util.a((short) i));
    }

    @Override // okio.BufferedSink
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Buffer j(int i) {
        Segment segmentG = g(4);
        byte[] bArr = segmentG.c;
        int i2 = segmentG.e;
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        int i4 = i3 + 1;
        bArr[i3] = (byte) ((i >>> 16) & 255);
        int i5 = i4 + 1;
        bArr[i4] = (byte) ((i >>> 8) & 255);
        bArr[i5] = (byte) (i & 255);
        segmentG.e = i5 + 1;
        this.c += 4;
        return this;
    }

    @Override // okio.BufferedSink
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public Buffer i(int i) {
        return j(Util.a(i));
    }

    @Override // okio.BufferedSink
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Buffer q(long j) {
        Segment segmentG = g(8);
        byte[] bArr = segmentG.c;
        int i = segmentG.e;
        int i2 = i + 1;
        bArr[i] = (byte) ((j >>> 56) & 255);
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((j >>> 48) & 255);
        int i4 = i3 + 1;
        bArr[i3] = (byte) ((j >>> 40) & 255);
        int i5 = i4 + 1;
        bArr[i4] = (byte) ((j >>> 32) & 255);
        int i6 = i5 + 1;
        bArr[i5] = (byte) ((j >>> 24) & 255);
        int i7 = i6 + 1;
        bArr[i6] = (byte) ((j >>> 16) & 255);
        int i8 = i7 + 1;
        bArr[i7] = (byte) ((j >>> 8) & 255);
        bArr[i8] = (byte) (j & 255);
        segmentG.e = i8 + 1;
        this.c += 8;
        return this;
    }

    @Override // okio.BufferedSink
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public Buffer p(long j) {
        return q(Util.a(j));
    }

    @Override // okio.BufferedSink
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public Buffer o(long j) {
        boolean z;
        long j2;
        int i;
        if (j == 0) {
            return m(48);
        }
        if (j >= 0) {
            z = false;
            j2 = j;
        } else {
            j2 = -j;
            if (j2 < 0) {
                return b("-9223372036854775808");
            }
            z = true;
        }
        if (j2 >= 100000000) {
            i = j2 < 1000000000000L ? j2 < 10000000000L ? j2 < 1000000000 ? 9 : 10 : j2 < 100000000000L ? 11 : 12 : j2 < 1000000000000000L ? j2 < 10000000000000L ? 13 : j2 < 100000000000000L ? 14 : 15 : j2 < 100000000000000000L ? j2 < 10000000000000000L ? 16 : 17 : j2 < 1000000000000000000L ? 18 : 19;
        } else if (j2 >= 10000) {
            i = j2 < 1000000 ? j2 < 100000 ? 5 : 6 : j2 < 10000000 ? 7 : 8;
        } else if (j2 < 100) {
            i = j2 < 10 ? 1 : 2;
        } else {
            i = j2 < 1000 ? 3 : 4;
        }
        if (z) {
            i++;
        }
        Segment segmentG = g(i);
        byte[] bArr = segmentG.c;
        int i2 = segmentG.e + i;
        while (j2 != 0) {
            i2--;
            bArr[i2] = d[(int) (j2 % 10)];
            j2 /= 10;
        }
        if (z) {
            bArr[i2 - 1] = 45;
        }
        segmentG.e += i;
        this.c = ((long) i) + this.c;
        return this;
    }

    @Override // okio.BufferedSink
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public Buffer n(long j) {
        if (j == 0) {
            return m(48);
        }
        int iNumberOfTrailingZeros = (Long.numberOfTrailingZeros(Long.highestOneBit(j)) / 4) + 1;
        Segment segmentG = g(iNumberOfTrailingZeros);
        byte[] bArr = segmentG.c;
        int i = segmentG.e;
        for (int i2 = (segmentG.e + iNumberOfTrailingZeros) - 1; i2 >= i; i2--) {
            bArr[i2] = d[(int) (15 & j)];
            j >>>= 4;
        }
        segmentG.e += iNumberOfTrailingZeros;
        this.c = ((long) iNumberOfTrailingZeros) + this.c;
        return this;
    }

    Segment g(int i) {
        if (i < 1 || i > 8192) {
            throw new IllegalArgumentException();
        }
        if (this.b == null) {
            this.b = SegmentPool.a();
            Segment segment = this.b;
            Segment segment2 = this.b;
            Segment segment3 = this.b;
            segment2.i = segment3;
            segment.h = segment3;
            return segment3;
        }
        Segment segment4 = this.b.i;
        if (segment4.e + i > 8192 || !segment4.g) {
            return segment4.a(SegmentPool.a());
        }
        return segment4;
    }

    @Override // okio.Sink
    public void write(Buffer buffer, long j) {
        if (buffer == null) {
            throw new IllegalArgumentException("source == null");
        }
        if (buffer == this) {
            throw new IllegalArgumentException("source == this");
        }
        Util.a(buffer.c, 0L, j);
        while (j > 0) {
            if (j < buffer.b.e - buffer.b.d) {
                Segment segment = this.b != null ? this.b.i : null;
                if (segment != null && segment.g) {
                    if ((((long) segment.e) + j) - ((long) (segment.f ? 0 : segment.d)) <= 8192) {
                        buffer.b.a(segment, (int) j);
                        buffer.c -= j;
                        this.c += j;
                        return;
                    }
                }
                buffer.b = buffer.b.a((int) j);
            }
            Segment segment2 = buffer.b;
            long j2 = segment2.e - segment2.d;
            buffer.b = segment2.c();
            if (this.b == null) {
                this.b = segment2;
                Segment segment3 = this.b;
                Segment segment4 = this.b;
                Segment segment5 = this.b;
                segment4.i = segment5;
                segment3.h = segment5;
            } else {
                this.b.i.a(segment2).d();
            }
            buffer.c -= j2;
            this.c += j2;
            j -= j2;
        }
    }

    @Override // okio.Source
    public long read(Buffer buffer, long j) {
        if (buffer == null) {
            throw new IllegalArgumentException("sink == null");
        }
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        }
        if (this.c == 0) {
            return -1L;
        }
        if (j > this.c) {
            j = this.c;
        }
        buffer.write(this, j);
        return j;
    }

    @Override // okio.BufferedSource
    public long a(byte b) {
        return a(b, 0L, Long.MAX_VALUE);
    }

    @Override // okio.BufferedSource
    public long a(byte b, long j) {
        return a(b, j, Long.MAX_VALUE);
    }

    @Override // okio.BufferedSource
    public long a(byte b, long j, long j2) {
        Segment segment;
        long j3;
        Segment segment2;
        if (j < 0 || j2 < j) {
            throw new IllegalArgumentException(String.format("size=%s fromIndex=%s toIndex=%s", Long.valueOf(this.c), Long.valueOf(j), Long.valueOf(j2)));
        }
        if (j2 > this.c) {
            j2 = this.c;
        }
        if (j == j2 || (segment = this.b) == null) {
            return -1L;
        }
        if (this.c - j < j) {
            j3 = this.c;
            segment2 = segment;
            while (j3 > j) {
                segment2 = segment2.i;
                j3 -= (long) (segment2.e - segment2.d);
            }
        } else {
            j3 = 0;
            segment2 = segment;
            while (true) {
                long j4 = ((long) (segment2.e - segment2.d)) + j3;
                if (j4 >= j) {
                    break;
                }
                segment2 = segment2.h;
                j3 = j4;
            }
        }
        long j5 = j3;
        while (j5 < j2) {
            byte[] bArr = segment2.c;
            int iMin = (int) Math.min(segment2.e, (((long) segment2.d) + j2) - j5);
            for (int i = (int) ((((long) segment2.d) + j) - j5); i < iMin; i++) {
                if (bArr[i] == b) {
                    return ((long) (i - segment2.d)) + j5;
                }
            }
            long j6 = ((long) (segment2.e - segment2.d)) + j5;
            segment2 = segment2.h;
            j5 = j6;
            j = j6;
        }
        return -1L;
    }

    @Override // okio.BufferedSource
    public long b(ByteString byteString) throws IOException {
        return a(byteString, 0L);
    }

    @Override // okio.BufferedSource
    public long a(ByteString byteString, long j) throws IOException {
        long j2;
        Segment segment;
        if (byteString.size() == 0) {
            throw new IllegalArgumentException("bytes is empty");
        }
        if (j < 0) {
            throw new IllegalArgumentException("fromIndex < 0");
        }
        Segment segment2 = this.b;
        if (segment2 == null) {
            return -1L;
        }
        if (this.c - j < j) {
            j2 = this.c;
            segment = segment2;
            while (j2 > j) {
                segment = segment.i;
                j2 -= (long) (segment.e - segment.d);
            }
        } else {
            j2 = 0;
            segment = segment2;
            while (true) {
                long j3 = ((long) (segment.e - segment.d)) + j2;
                if (j3 >= j) {
                    break;
                }
                segment = segment.h;
                j2 = j3;
            }
        }
        byte b = byteString.getByte(0);
        int size = byteString.size();
        long j4 = (this.c - ((long) size)) + 1;
        long j5 = j2;
        Segment segment3 = segment;
        while (j5 < j4) {
            byte[] bArr = segment3.c;
            int iMin = (int) Math.min(segment3.e, (((long) segment3.d) + j4) - j5);
            for (int i = (int) ((((long) segment3.d) + j) - j5); i < iMin; i++) {
                if (bArr[i] == b && a(segment3, i + 1, byteString, 1, size)) {
                    return ((long) (i - segment3.d)) + j5;
                }
            }
            long j6 = ((long) (segment3.e - segment3.d)) + j5;
            segment3 = segment3.h;
            j5 = j6;
            j = j6;
        }
        return -1L;
    }

    @Override // okio.BufferedSource
    public long c(ByteString byteString) {
        return b(byteString, 0L);
    }

    @Override // okio.BufferedSource
    public long b(ByteString byteString, long j) {
        long j2;
        Segment segment;
        if (j < 0) {
            throw new IllegalArgumentException("fromIndex < 0");
        }
        Segment segment2 = this.b;
        if (segment2 == null) {
            return -1L;
        }
        if (this.c - j < j) {
            j2 = this.c;
            segment = segment2;
            while (j2 > j) {
                segment = segment.i;
                j2 -= (long) (segment.e - segment.d);
            }
        } else {
            j2 = 0;
            segment = segment2;
            while (true) {
                long j3 = ((long) (segment.e - segment.d)) + j2;
                if (j3 >= j) {
                    break;
                }
                segment = segment.h;
                j2 = j3;
            }
        }
        if (byteString.size() == 2) {
            byte b = byteString.getByte(0);
            byte b2 = byteString.getByte(1);
            while (j2 < this.c) {
                byte[] bArr = segment.c;
                int i = segment.e;
                for (int i2 = (int) ((((long) segment.d) + j) - j2); i2 < i; i2++) {
                    byte b3 = bArr[i2];
                    if (b3 == b || b3 == b2) {
                        return j2 + ((long) (i2 - segment.d));
                    }
                }
                long j4 = ((long) (segment.e - segment.d)) + j2;
                segment = segment.h;
                j2 = j4;
                j = j4;
            }
        } else {
            byte[] bArrInternalArray = byteString.internalArray();
            while (j2 < this.c) {
                byte[] bArr2 = segment.c;
                int i3 = (int) ((((long) segment.d) + j) - j2);
                int i4 = segment.e;
                for (int i5 = i3; i5 < i4; i5++) {
                    byte b4 = bArr2[i5];
                    for (byte b5 : bArrInternalArray) {
                        if (b4 == b5) {
                            return j2 + ((long) (i5 - segment.d));
                        }
                    }
                }
                long j5 = ((long) (segment.e - segment.d)) + j2;
                segment = segment.h;
                j2 = j5;
                j = j5;
            }
        }
        return -1L;
    }

    @Override // okio.BufferedSource
    public boolean a(long j, ByteString byteString) {
        return a(j, byteString, 0, byteString.size());
    }

    @Override // okio.BufferedSource
    public boolean a(long j, ByteString byteString, int i, int i2) {
        if (j < 0 || i < 0 || i2 < 0 || this.c - j < i2 || byteString.size() - i < i2) {
            return false;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            if (c(((long) i3) + j) != byteString.getByte(i + i3)) {
                return false;
            }
        }
        return true;
    }

    private boolean a(Segment segment, int i, ByteString byteString, int i2, int i3) {
        int i4 = segment.e;
        byte[] bArr = segment.c;
        int i5 = i;
        Segment segment2 = segment;
        while (i2 < i3) {
            if (i5 == i4) {
                segment2 = segment2.h;
                bArr = segment2.c;
                i5 = segment2.d;
                i4 = segment2.e;
            }
            if (bArr[i5] != byteString.getByte(i2)) {
                return false;
            }
            i5++;
            i2++;
        }
        return true;
    }

    @Override // okio.BufferedSink, okio.Sink, java.io.Flushable
    public void flush() {
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable, okio.Sink
    public void close() {
    }

    @Override // okio.Sink
    public Timeout timeout() {
        return Timeout.NONE;
    }

    List<Integer> y() {
        if (this.b == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(this.b.e - this.b.d));
        for (Segment segment = this.b.h; segment != this.b; segment = segment.h) {
            arrayList.add(Integer.valueOf(segment.e - segment.d));
        }
        return arrayList;
    }

    public final ByteString z() {
        return c("MD5");
    }

    public final ByteString A() {
        return c("SHA-1");
    }

    public final ByteString B() {
        return c("SHA-256");
    }

    public final ByteString C() {
        return c("SHA-512");
    }

    private ByteString c(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(str);
            if (this.b != null) {
                messageDigest.update(this.b.c, this.b.d, this.b.e - this.b.d);
                for (Segment segment = this.b.h; segment != this.b; segment = segment.h) {
                    messageDigest.update(segment.c, segment.d, segment.e - segment.d);
                }
            }
            return ByteString.of(messageDigest.digest());
        } catch (NoSuchAlgorithmException e) {
            throw new AssertionError();
        }
    }

    public final ByteString d(ByteString byteString) {
        return a("HmacSHA1", byteString);
    }

    public final ByteString e(ByteString byteString) {
        return a("HmacSHA256", byteString);
    }

    public final ByteString f(ByteString byteString) {
        return a("HmacSHA512", byteString);
    }

    private ByteString a(String str, ByteString byteString) {
        try {
            Mac mac = Mac.getInstance(str);
            mac.init(new SecretKeySpec(byteString.toByteArray(), str));
            if (this.b != null) {
                mac.update(this.b.c, this.b.d, this.b.e - this.b.d);
                for (Segment segment = this.b.h; segment != this.b; segment = segment.h) {
                    mac.update(segment.c, segment.d, segment.e - segment.d);
                }
            }
            return ByteString.of(mac.doFinal());
        } catch (InvalidKeyException e) {
            throw new IllegalArgumentException(e);
        } catch (NoSuchAlgorithmException e2) {
            throw new AssertionError();
        }
    }

    public boolean equals(Object obj) {
        long j = 0;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Buffer)) {
            return false;
        }
        Buffer buffer = (Buffer) obj;
        if (this.c != buffer.c) {
            return false;
        }
        if (this.c == 0) {
            return true;
        }
        Segment segment = this.b;
        Segment segment2 = buffer.b;
        int i = segment.d;
        int i2 = segment2.d;
        while (j < this.c) {
            long jMin = Math.min(segment.e - i, segment2.e - i2);
            int i3 = 0;
            while (i3 < jMin) {
                int i4 = i + 1;
                int i5 = i2 + 1;
                if (segment.c[i] != segment2.c[i2]) {
                    return false;
                }
                i3++;
                i2 = i5;
                i = i4;
            }
            if (i == segment.e) {
                segment = segment.h;
                i = segment.d;
            }
            if (i2 == segment2.e) {
                segment2 = segment2.h;
                i2 = segment2.d;
            }
            j += jMin;
        }
        return true;
    }

    public int hashCode() {
        Segment segment = this.b;
        if (segment == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = segment.e;
            for (int i3 = segment.d; i3 < i2; i3++) {
                i = (i * 31) + segment.c[i3];
            }
            segment = segment.h;
        } while (segment != this.b);
        return i;
    }

    public String toString() {
        return E().toString();
    }

    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public Buffer clone() {
        Buffer buffer = new Buffer();
        if (this.c == 0) {
            return buffer;
        }
        buffer.b = this.b.a();
        Segment segment = buffer.b;
        Segment segment2 = buffer.b;
        Segment segment3 = buffer.b;
        segment2.i = segment3;
        segment.h = segment3;
        for (Segment segment4 = this.b.h; segment4 != this.b; segment4 = segment4.h) {
            buffer.b.i.a(segment4.a());
        }
        buffer.c = this.c;
        return buffer;
    }

    public final ByteString E() {
        if (this.c > 2147483647L) {
            throw new IllegalArgumentException("size > Integer.MAX_VALUE: " + this.c);
        }
        return h((int) this.c);
    }

    public final ByteString h(int i) {
        return i == 0 ? ByteString.EMPTY : new SegmentedByteString(this, i);
    }

    public final UnsafeCursor F() {
        return a(new UnsafeCursor());
    }

    public final UnsafeCursor a(UnsafeCursor unsafeCursor) {
        if (unsafeCursor.a != null) {
            throw new IllegalStateException("already attached to a buffer");
        }
        unsafeCursor.a = this;
        unsafeCursor.b = false;
        return unsafeCursor;
    }

    public final UnsafeCursor G() {
        return b(new UnsafeCursor());
    }

    public final UnsafeCursor b(UnsafeCursor unsafeCursor) {
        if (unsafeCursor.a != null) {
            throw new IllegalStateException("already attached to a buffer");
        }
        unsafeCursor.a = this;
        unsafeCursor.b = true;
        return unsafeCursor;
    }

    public static final class UnsafeCursor implements Closeable {
        public Buffer a;
        public boolean b;
        public byte[] d;
        private Segment g;
        public long c = -1;
        public int e = -1;
        public int f = -1;

        public final int a() {
            if (this.c == this.a.c) {
                throw new IllegalStateException();
            }
            return this.c == -1 ? a(0L) : a(this.c + ((long) (this.f - this.e)));
        }

        public final int a(long j) {
            if (j < -1 || j > this.a.c) {
                throw new ArrayIndexOutOfBoundsException(String.format("offset=%s > size=%s", Long.valueOf(j), Long.valueOf(this.a.c)));
            }
            if (j == -1 || j == this.a.c) {
                this.g = null;
                this.c = j;
                this.d = null;
                this.e = -1;
                this.f = -1;
                return -1;
            }
            long j2 = 0;
            long j3 = this.a.c;
            Segment segmentA = this.a.b;
            Segment segment = this.a.b;
            if (this.g != null) {
                long j4 = this.c - ((long) (this.e - this.g.d));
                if (j4 > j) {
                    segment = this.g;
                    j3 = j4;
                } else {
                    segmentA = this.g;
                    j2 = j4;
                }
            }
            if (j3 - j > j - j2) {
                while (j >= ((long) (segmentA.e - segmentA.d)) + j2) {
                    j2 += (long) (segmentA.e - segmentA.d);
                    segmentA = segmentA.h;
                }
            } else {
                j2 = j3;
                segmentA = segment;
                while (j2 > j) {
                    segmentA = segmentA.i;
                    j2 -= (long) (segmentA.e - segmentA.d);
                }
            }
            if (this.b && segmentA.f) {
                Segment segmentB = segmentA.b();
                if (this.a.b == segmentA) {
                    this.a.b = segmentB;
                }
                segmentA = segmentA.a(segmentB);
                segmentA.i.c();
            }
            this.g = segmentA;
            this.c = j;
            this.d = segmentA.c;
            this.e = ((int) (j - j2)) + segmentA.d;
            this.f = segmentA.e;
            return this.f - this.e;
        }

        public final long b(long j) {
            if (this.a == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            if (!this.b) {
                throw new IllegalStateException("resizeBuffer() only permitted for read/write buffers");
            }
            long j2 = this.a.c;
            if (j <= j2) {
                if (j < 0) {
                    throw new IllegalArgumentException("newSize < 0: " + j);
                }
                long j3 = j2 - j;
                while (true) {
                    if (j3 <= 0) {
                        break;
                    }
                    Segment segment = this.a.b.i;
                    int i = segment.e - segment.d;
                    if (i <= j3) {
                        this.a.b = segment.c();
                        SegmentPool.a(segment);
                        j3 -= (long) i;
                    } else {
                        segment.e = (int) (((long) segment.e) - j3);
                        break;
                    }
                }
                this.g = null;
                this.c = j;
                this.d = null;
                this.e = -1;
                this.f = -1;
            } else if (j > j2) {
                long j4 = j - j2;
                boolean z = true;
                while (j4 > 0) {
                    Segment segmentG = this.a.g(1);
                    int iMin = (int) Math.min(j4, 8192 - segmentG.e);
                    segmentG.e += iMin;
                    j4 -= (long) iMin;
                    if (z) {
                        this.g = segmentG;
                        this.c = j2;
                        this.d = segmentG.c;
                        this.e = segmentG.e - iMin;
                        this.f = segmentG.e;
                        z = false;
                    }
                }
            }
            this.a.c = j;
            return j2;
        }

        public final long a(int i) {
            if (i <= 0) {
                throw new IllegalArgumentException("minByteCount <= 0: " + i);
            }
            if (i > 8192) {
                throw new IllegalArgumentException("minByteCount > Segment.SIZE: " + i);
            }
            if (this.a == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            if (!this.b) {
                throw new IllegalStateException("expandBuffer() only permitted for read/write buffers");
            }
            long j = this.a.c;
            Segment segmentG = this.a.g(i);
            int i2 = 8192 - segmentG.e;
            segmentG.e = 8192;
            this.a.c = ((long) i2) + j;
            this.g = segmentG;
            this.c = j;
            this.d = segmentG.c;
            this.e = 8192 - i2;
            this.f = 8192;
            return i2;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.a == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            this.a = null;
            this.g = null;
            this.c = -1L;
            this.d = null;
            this.e = -1;
            this.f = -1;
        }
    }
}
