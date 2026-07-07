package okio;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public final class HashingSource extends ForwardingSource {
    private final MessageDigest a;
    private final Mac b;

    public static HashingSource a(Source source) {
        return new HashingSource(source, "MD5");
    }

    public static HashingSource b(Source source) {
        return new HashingSource(source, "SHA-1");
    }

    public static HashingSource c(Source source) {
        return new HashingSource(source, "SHA-256");
    }

    public static HashingSource a(Source source, ByteString byteString) {
        return new HashingSource(source, byteString, "HmacSHA1");
    }

    public static HashingSource b(Source source, ByteString byteString) {
        return new HashingSource(source, byteString, "HmacSHA256");
    }

    private HashingSource(Source source, String str) {
        super(source);
        try {
            this.a = MessageDigest.getInstance(str);
            this.b = null;
        } catch (NoSuchAlgorithmException e) {
            throw new AssertionError();
        }
    }

    private HashingSource(Source source, ByteString byteString, String str) {
        super(source);
        try {
            this.b = Mac.getInstance(str);
            this.b.init(new SecretKeySpec(byteString.toByteArray(), str));
            this.a = null;
        } catch (InvalidKeyException e) {
            throw new IllegalArgumentException(e);
        } catch (NoSuchAlgorithmException e2) {
            throw new AssertionError();
        }
    }

    @Override // okio.ForwardingSource, okio.Source
    public long read(Buffer buffer, long j) throws IOException {
        long j2 = super.read(buffer, j);
        if (j2 != -1) {
            long j3 = buffer.c - j2;
            long j4 = buffer.c;
            Segment segment = buffer.b;
            while (j4 > j3) {
                segment = segment.i;
                j4 -= (long) (segment.e - segment.d);
            }
            while (true) {
                long j5 = j3;
                if (j4 >= buffer.c) {
                    break;
                }
                int i = (int) ((((long) segment.d) + j5) - j4);
                if (this.a != null) {
                    this.a.update(segment.c, i, segment.e - i);
                } else {
                    this.b.update(segment.c, i, segment.e - i);
                }
                j3 = ((long) (segment.e - segment.d)) + j4;
                segment = segment.h;
                j4 = j3;
            }
        }
        return j2;
    }

    public final ByteString a() {
        return ByteString.of(this.a != null ? this.a.digest() : this.b.doFinal());
    }
}
