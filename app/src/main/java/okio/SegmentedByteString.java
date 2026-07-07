package okio;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
final class SegmentedByteString extends ByteString {
    final transient byte[][] a;
    final transient int[] b;

    SegmentedByteString(Buffer buffer, int i) {
        super(null);
        Util.a(buffer.c, 0L, i);
        Segment segment = buffer.b;
        int i2 = 0;
        int i3 = 0;
        while (i3 < i) {
            if (segment.e == segment.d) {
                throw new AssertionError("s.limit == s.pos");
            }
            i3 += segment.e - segment.d;
            i2++;
            segment = segment.h;
        }
        this.a = new byte[i2][];
        this.b = new int[i2 * 2];
        Segment segment2 = buffer.b;
        int i4 = 0;
        int i5 = 0;
        while (i5 < i) {
            this.a[i4] = segment2.c;
            int i6 = (segment2.e - segment2.d) + i5;
            if (i6 > i) {
                i6 = i;
            }
            this.b[i4] = i6;
            this.b[this.a.length + i4] = segment2.d;
            segment2.f = true;
            i4++;
            segment2 = segment2.h;
            i5 = i6;
        }
    }

    @Override // okio.ByteString
    public String utf8() {
        return a().utf8();
    }

    @Override // okio.ByteString
    public String string(Charset charset) {
        return a().string(charset);
    }

    @Override // okio.ByteString
    public String base64() {
        return a().base64();
    }

    @Override // okio.ByteString
    public String hex() {
        return a().hex();
    }

    @Override // okio.ByteString
    public ByteString toAsciiLowercase() {
        return a().toAsciiLowercase();
    }

    @Override // okio.ByteString
    public ByteString toAsciiUppercase() {
        return a().toAsciiUppercase();
    }

    @Override // okio.ByteString
    public ByteString md5() {
        return a().md5();
    }

    @Override // okio.ByteString
    public ByteString sha1() {
        return a().sha1();
    }

    @Override // okio.ByteString
    public ByteString sha256() {
        return a().sha256();
    }

    @Override // okio.ByteString
    public ByteString hmacSha1(ByteString byteString) {
        return a().hmacSha1(byteString);
    }

    @Override // okio.ByteString
    public ByteString hmacSha256(ByteString byteString) {
        return a().hmacSha256(byteString);
    }

    @Override // okio.ByteString
    public String base64Url() {
        return a().base64Url();
    }

    @Override // okio.ByteString
    public ByteString substring(int i) {
        return a().substring(i);
    }

    @Override // okio.ByteString
    public ByteString substring(int i, int i2) {
        return a().substring(i, i2);
    }

    @Override // okio.ByteString
    public byte getByte(int i) {
        Util.a(this.b[this.a.length - 1], i, 1L);
        int iA = a(i);
        return this.a[iA][(i - (iA == 0 ? 0 : this.b[iA - 1])) + this.b[this.a.length + iA]];
    }

    private int a(int i) {
        int iBinarySearch = Arrays.binarySearch(this.b, 0, this.a.length, i + 1);
        return iBinarySearch >= 0 ? iBinarySearch : iBinarySearch ^ (-1);
    }

    @Override // okio.ByteString
    public int size() {
        return this.b[this.a.length - 1];
    }

    @Override // okio.ByteString
    public byte[] toByteArray() {
        byte[] bArr = new byte[this.b[this.a.length - 1]];
        int length = this.a.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = this.b[length + i];
            int i4 = this.b[i];
            System.arraycopy(this.a[i], i3, bArr, i2, i4 - i2);
            i++;
            i2 = i4;
        }
        return bArr;
    }

    @Override // okio.ByteString
    public ByteBuffer asByteBuffer() {
        return ByteBuffer.wrap(toByteArray()).asReadOnlyBuffer();
    }

    @Override // okio.ByteString
    public void write(OutputStream outputStream) throws IOException {
        if (outputStream == null) {
            throw new IllegalArgumentException("out == null");
        }
        int length = this.a.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = this.b[length + i];
            int i4 = this.b[i];
            outputStream.write(this.a[i], i3, i4 - i2);
            i++;
            i2 = i4;
        }
    }

    @Override // okio.ByteString
    void write(Buffer buffer) {
        int length = this.a.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = this.b[length + i];
            int i4 = this.b[i];
            Segment segment = new Segment(this.a[i], i3, (i3 + i4) - i2, true, false);
            if (buffer.b == null) {
                segment.i = segment;
                segment.h = segment;
                buffer.b = segment;
            } else {
                buffer.b.i.a(segment);
            }
            i++;
            i2 = i4;
        }
        buffer.c += (long) i2;
    }

    @Override // okio.ByteString
    public boolean rangeEquals(int i, ByteString byteString, int i2, int i3) {
        if (i < 0 || i > size() - i3) {
            return false;
        }
        int iA = a(i);
        while (i3 > 0) {
            int i4 = iA == 0 ? 0 : this.b[iA - 1];
            int iMin = Math.min(i3, ((this.b[iA] - i4) + i4) - i);
            if (!byteString.rangeEquals(i2, this.a[iA], (i - i4) + this.b[this.a.length + iA], iMin)) {
                return false;
            }
            i += iMin;
            i2 += iMin;
            i3 -= iMin;
            iA++;
        }
        return true;
    }

    @Override // okio.ByteString
    public boolean rangeEquals(int i, byte[] bArr, int i2, int i3) {
        if (i < 0 || i > size() - i3 || i2 < 0 || i2 > bArr.length - i3) {
            return false;
        }
        int iA = a(i);
        while (i3 > 0) {
            int i4 = iA == 0 ? 0 : this.b[iA - 1];
            int iMin = Math.min(i3, ((this.b[iA] - i4) + i4) - i);
            if (!Util.a(this.a[iA], (i - i4) + this.b[this.a.length + iA], bArr, i2, iMin)) {
                return false;
            }
            i += iMin;
            i2 += iMin;
            i3 -= iMin;
            iA++;
        }
        return true;
    }

    @Override // okio.ByteString
    public int indexOf(byte[] bArr, int i) {
        return a().indexOf(bArr, i);
    }

    @Override // okio.ByteString
    public int lastIndexOf(byte[] bArr, int i) {
        return a().lastIndexOf(bArr, i);
    }

    private ByteString a() {
        return new ByteString(toByteArray());
    }

    @Override // okio.ByteString
    byte[] internalArray() {
        return toByteArray();
    }

    @Override // okio.ByteString
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof ByteString) && ((ByteString) obj).size() == size() && rangeEquals(0, (ByteString) obj, 0, size());
    }

    @Override // okio.ByteString
    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            i = 1;
            int length = this.a.length;
            int i2 = 0;
            int i3 = 0;
            while (i2 < length) {
                byte[] bArr = this.a[i2];
                int i4 = this.b[length + i2];
                int i5 = this.b[i2];
                int i6 = i4 + (i5 - i3);
                int i7 = i;
                while (i4 < i6) {
                    i7 = bArr[i4] + (i7 * 31);
                    i4++;
                }
                i2++;
                i3 = i5;
                i = i7;
            }
            this.hashCode = i;
        }
        return i;
    }

    @Override // okio.ByteString
    public String toString() {
        return a().toString();
    }

    private Object writeReplace() {
        return a();
    }
}
