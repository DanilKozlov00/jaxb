package okhttp3.internal.cache2;

import java.io.IOException;
import java.nio.channels.FileChannel;
import okio.Buffer;

/* JADX INFO: loaded from: classes.dex */
final class FileOperator {
    private final FileChannel fileChannel;

    FileOperator(FileChannel fileChannel) {
        this.fileChannel = fileChannel;
    }

    public void write(long j, Buffer buffer, long j2) throws IOException {
        if (j2 < 0 || j2 > buffer.a()) {
            throw new IndexOutOfBoundsException();
        }
        long j3 = j2;
        long j4 = j;
        while (j3 > 0) {
            long jTransferFrom = this.fileChannel.transferFrom(buffer, j4, j3);
            j4 += jTransferFrom;
            j3 -= jTransferFrom;
        }
    }

    public void read(long j, Buffer buffer, long j2) throws IOException {
        if (j2 < 0) {
            throw new IndexOutOfBoundsException();
        }
        long j3 = j2;
        long j4 = j;
        while (j3 > 0) {
            long jTransferTo = this.fileChannel.transferTo(j4, j3, buffer);
            j4 += jTransferTo;
            j3 -= jTransferTo;
        }
    }
}
