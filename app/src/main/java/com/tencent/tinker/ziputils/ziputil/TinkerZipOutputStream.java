package com.tencent.tinker.ziputils.ziputil;

import java.io.ByteArrayOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.HashSet;
import java.util.zip.ZipException;

/* JADX INFO: loaded from: classes.dex */
public class TinkerZipOutputStream extends FilterOutputStream implements ZipConstants {
    public static final int DEFLATED = 8;
    static final int MOD_DATE_CONST = 18698;
    public static final int STORED = 0;
    static final int TIME_CONST = 40691;
    private static final int ZIP_VERSION_2_0 = 20;
    private boolean archiveNeedsZip64EocdRecord;
    private ByteArrayOutputStream cDir;
    private byte[] commentBytes;
    private TinkerZipEntry currentEntry;
    private boolean currentEntryNeedsZip64;
    private int defaultCompressionMethod;
    private final HashSet<String> entries;
    private byte[] entryCommentBytes;
    private final boolean forceZip64;
    private byte[] nameBytes;
    private long offset;
    public static final byte[] BYTE = new byte[0];
    private static final byte[] ZIP64_PLACEHOLDER_BYTES = {-1, -1, -1, -1};

    public TinkerZipOutputStream(OutputStream outputStream) {
        this(outputStream, false);
    }

    public TinkerZipOutputStream(OutputStream outputStream, boolean z) {
        super(outputStream);
        this.entries = new HashSet<>();
        this.commentBytes = BYTE;
        this.defaultCompressionMethod = 8;
        this.cDir = new ByteArrayOutputStream();
        this.offset = 0L;
        this.forceZip64 = z;
    }

    static long writeLongAsUint32(OutputStream outputStream, long j) throws IOException {
        outputStream.write((int) (255 & j));
        outputStream.write(((int) (j >> 8)) & 255);
        outputStream.write(((int) (j >> 16)) & 255);
        outputStream.write(((int) (j >> 24)) & 255);
        return j;
    }

    static long writeLongAsUint64(OutputStream outputStream, long j) throws IOException {
        int i = (int) j;
        outputStream.write(i & 255);
        outputStream.write((i >> 8) & 255);
        outputStream.write((i >> 16) & 255);
        outputStream.write((i >> 24) & 255);
        int i2 = (int) (j >> 32);
        outputStream.write(i2 & 255);
        outputStream.write((i2 >> 8) & 255);
        outputStream.write((i2 >> 16) & 255);
        outputStream.write((i2 >> 24) & 255);
        return j;
    }

    static int writeIntAsUint16(OutputStream outputStream, int i) throws IOException {
        outputStream.write(i & 255);
        outputStream.write((i >> 8) & 255);
        return i;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.out != null) {
            finish();
            this.out.close();
            this.out = null;
        }
    }

    public void closeEntry() throws IOException {
        long size;
        checkOpen();
        if (this.currentEntry != null) {
            long j = 30;
            if (this.currentEntry.getMethod() != 0) {
                j = 30 + 16;
                writeLongAsUint32(this.out, ZipConstants.EXTSIG);
                writeLongAsUint32(this.out, this.currentEntry.crc);
                writeLongAsUint32(this.out, this.currentEntry.compressedSize);
                writeLongAsUint32(this.out, this.currentEntry.size);
            }
            int i = this.currentEntry.getMethod() == 0 ? 0 : 8;
            writeLongAsUint32(this.cDir, ZipConstants.CENSIG);
            writeIntAsUint16(this.cDir, 20);
            writeIntAsUint16(this.cDir, 20);
            writeIntAsUint16(this.cDir, i | 2048);
            writeIntAsUint16(this.cDir, this.currentEntry.getMethod());
            writeIntAsUint16(this.cDir, this.currentEntry.time);
            writeIntAsUint16(this.cDir, this.currentEntry.modDate);
            writeLongAsUint32(this.cDir, this.currentEntry.crc);
            if (this.currentEntry.getMethod() == 8) {
                size = j + this.currentEntry.getCompressedSize();
            } else {
                size = j + this.currentEntry.getSize();
            }
            writeLongAsUint32(this.cDir, this.currentEntry.getCompressedSize());
            writeLongAsUint32(this.cDir, this.currentEntry.getSize());
            long jWriteIntAsUint16 = size + ((long) writeIntAsUint16(this.cDir, this.nameBytes.length));
            if (this.currentEntry.extra != null) {
                jWriteIntAsUint16 += (long) writeIntAsUint16(this.cDir, this.currentEntry.extra.length);
            } else {
                writeIntAsUint16(this.cDir, 0);
            }
            writeIntAsUint16(this.cDir, this.entryCommentBytes.length);
            writeIntAsUint16(this.cDir, 0);
            writeIntAsUint16(this.cDir, 0);
            writeLongAsUint32(this.cDir, 0L);
            writeLongAsUint32(this.cDir, this.currentEntry.localHeaderRelOffset);
            this.cDir.write(this.nameBytes);
            this.nameBytes = null;
            if (this.currentEntry.extra != null) {
                this.cDir.write(this.currentEntry.extra);
            }
            this.offset = jWriteIntAsUint16 + this.offset;
            if (this.entryCommentBytes.length > 0) {
                this.cDir.write(this.entryCommentBytes);
                this.entryCommentBytes = BYTE;
            }
            this.currentEntry = null;
        }
    }

    public void finish() throws IOException {
        if (this.out == null) {
            throw new IOException("Stream is closed");
        }
        if (this.cDir != null) {
            if (this.entries.isEmpty()) {
                throw new ZipException("No entries");
            }
            if (this.currentEntry != null) {
                closeEntry();
            }
            int size = this.cDir.size();
            writeLongAsUint32(this.cDir, ZipConstants.ENDSIG);
            writeIntAsUint16(this.cDir, 0);
            writeIntAsUint16(this.cDir, 0);
            if (this.archiveNeedsZip64EocdRecord) {
                writeIntAsUint16(this.cDir, 65535);
                writeIntAsUint16(this.cDir, 65535);
                writeLongAsUint32(this.cDir, -1L);
                writeLongAsUint32(this.cDir, -1L);
            } else {
                writeIntAsUint16(this.cDir, this.entries.size());
                writeIntAsUint16(this.cDir, this.entries.size());
                writeLongAsUint32(this.cDir, size);
                writeLongAsUint32(this.cDir, this.offset);
            }
            writeIntAsUint16(this.cDir, this.commentBytes.length);
            if (this.commentBytes.length > 0) {
                this.cDir.write(this.commentBytes);
            }
            this.cDir.writeTo(this.out);
            this.cDir = null;
        }
    }

    public void putNextEntry(TinkerZipEntry tinkerZipEntry) throws IOException {
        if (this.currentEntry != null) {
            closeEntry();
        }
        int method = tinkerZipEntry.getMethod();
        int i = method == -1 ? this.defaultCompressionMethod : method;
        if (i == 0) {
            if (tinkerZipEntry.getCompressedSize() == -1) {
                tinkerZipEntry.setCompressedSize(tinkerZipEntry.getSize());
            } else if (tinkerZipEntry.getSize() == -1) {
                tinkerZipEntry.setSize(tinkerZipEntry.getCompressedSize());
            }
            if (tinkerZipEntry.getCrc() == -1) {
                throw new ZipException("STORED entry missing CRC");
            }
            if (tinkerZipEntry.getSize() == -1) {
                throw new ZipException("STORED entry missing size");
            }
            if (tinkerZipEntry.size != tinkerZipEntry.compressedSize) {
                throw new ZipException("STORED entry size/compressed size mismatch");
            }
        }
        checkOpen();
        tinkerZipEntry.comment = null;
        tinkerZipEntry.extra = null;
        tinkerZipEntry.time = TIME_CONST;
        tinkerZipEntry.modDate = MOD_DATE_CONST;
        this.nameBytes = tinkerZipEntry.name.getBytes(StandardCharsets.UTF_8);
        checkSizeIsWithinShort("Name", this.nameBytes);
        this.entryCommentBytes = BYTE;
        if (tinkerZipEntry.comment != null) {
            this.entryCommentBytes = tinkerZipEntry.comment.getBytes(StandardCharsets.UTF_8);
            checkSizeIsWithinShort("Comment", this.entryCommentBytes);
        }
        tinkerZipEntry.setMethod(i);
        this.currentEntry = tinkerZipEntry;
        this.currentEntry.localHeaderRelOffset = this.offset;
        this.entries.add(this.currentEntry.name);
        int i2 = i == 0 ? 0 : 8;
        writeLongAsUint32(this.out, ZipConstants.LOCSIG);
        writeIntAsUint16(this.out, 20);
        writeIntAsUint16(this.out, i2 | 2048);
        writeIntAsUint16(this.out, i);
        writeIntAsUint16(this.out, this.currentEntry.time);
        writeIntAsUint16(this.out, this.currentEntry.modDate);
        if (i == 0) {
            writeLongAsUint32(this.out, this.currentEntry.crc);
            writeLongAsUint32(this.out, this.currentEntry.size);
            writeLongAsUint32(this.out, this.currentEntry.size);
        } else {
            writeLongAsUint32(this.out, 0L);
            writeLongAsUint32(this.out, 0L);
            writeLongAsUint32(this.out, 0L);
        }
        writeIntAsUint16(this.out, this.nameBytes.length);
        if (this.currentEntry.extra != null) {
            writeIntAsUint16(this.out, this.currentEntry.extra.length);
        } else {
            writeIntAsUint16(this.out, 0);
        }
        this.out.write(this.nameBytes);
        if (this.currentEntry.extra != null) {
            this.out.write(this.currentEntry.extra);
        }
    }

    public void setComment(String str) {
        if (str == null) {
            this.commentBytes = BYTE;
            return;
        }
        byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
        checkSizeIsWithinShort("Comment", bytes);
        this.commentBytes = bytes;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        Arrays.checkOffsetAndCount(bArr.length, i, i2);
        if (this.currentEntry == null) {
            throw new ZipException("No active entry");
        }
        if (this.currentEntry.getMethod() == 0) {
            this.out.write(bArr, i, i2);
        } else {
            this.out.write(bArr, i, i2);
        }
    }

    private void checkOpen() throws IOException {
        if (this.cDir == null) {
            throw new IOException("Stream is closed");
        }
    }

    private void checkSizeIsWithinShort(String str, byte[] bArr) {
        if (bArr.length > 65535) {
            throw new IllegalArgumentException(str + " too long in UTF-8:" + bArr.length + " bytes");
        }
    }
}
