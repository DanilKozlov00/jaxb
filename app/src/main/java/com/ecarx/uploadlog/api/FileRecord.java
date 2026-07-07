package com.ecarx.uploadlog.api;

/* JADX INFO: loaded from: classes.dex */
public class FileRecord {
    String bucketName;
    String fileName;
    String gmtCreate;
    String gmtModified;
    String id;
    String key;
    String lastUser;
    String partStatus;
    String status;
    String totalChunk;
    String totalSize;
    String uploadId;
    String uploadedChunk;
    String uploadedSize;
    String url;

    public boolean isUploaded() {
        return "finish".equals(this.partStatus);
    }
}
