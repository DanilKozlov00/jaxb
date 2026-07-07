package okio;

import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public interface BufferedSource extends ReadableByteChannel, Source {
    int a(Options options) throws IOException;

    int a(byte[] bArr) throws IOException;

    int a(byte[] bArr, int i, int i2) throws IOException;

    long a(byte b) throws IOException;

    long a(byte b, long j) throws IOException;

    long a(byte b, long j, long j2) throws IOException;

    long a(ByteString byteString, long j) throws IOException;

    long a(Sink sink) throws IOException;

    String a(long j, Charset charset) throws IOException;

    String a(Charset charset) throws IOException;

    void a(long j) throws IOException;

    void a(Buffer buffer, long j) throws IOException;

    boolean a(long j, ByteString byteString) throws IOException;

    boolean a(long j, ByteString byteString, int i, int i2) throws IOException;

    long b(ByteString byteString) throws IOException;

    long b(ByteString byteString, long j) throws IOException;

    Buffer b();

    void b(byte[] bArr) throws IOException;

    boolean b(long j) throws IOException;

    long c(ByteString byteString) throws IOException;

    ByteString d(long j) throws IOException;

    String e(long j) throws IOException;

    String f(long j) throws IOException;

    boolean f() throws IOException;

    InputStream g();

    byte[] h(long j) throws IOException;

    byte i() throws IOException;

    void i(long j) throws IOException;

    short j() throws IOException;

    int k() throws IOException;

    long l() throws IOException;

    short m() throws IOException;

    int n() throws IOException;

    long o() throws IOException;

    long p() throws IOException;

    long q() throws IOException;

    ByteString r() throws IOException;

    String s() throws IOException;

    @Nullable
    String t() throws IOException;

    String u() throws IOException;

    int v() throws IOException;

    byte[] w() throws IOException;
}
