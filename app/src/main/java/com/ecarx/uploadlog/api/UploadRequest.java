package com.ecarx.uploadlog.api;

import android.support.annotation.Nullable;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class UploadRequest {
    String chunk;
    String chunks;
    File file;
    String fileName;
    String force;
    String key;

    @Nullable
    String sha1;

    public File getFile() {
        return this.file;
    }

    public void setFile(File file) {
        this.file = file;
    }

    public String getFileName() {
        return this.fileName;
    }

    public void setFileName(String str) {
        this.fileName = str;
    }

    public String getKey() {
        return this.key;
    }

    public void setKey(String str) {
        this.key = str;
    }

    @Nullable
    public String getSha1() {
        return this.sha1;
    }

    public void setSha1(@Nullable String str) {
        this.sha1 = str;
    }

    public String getChunks() {
        return this.chunks;
    }

    public void setChunks(String str) {
        this.chunks = str;
    }

    public String getChunk() {
        return this.chunk;
    }

    public void setChunk(String str) {
        this.chunk = str;
    }

    public String getForce() {
        return this.force;
    }

    public void setForce(String str) {
        this.force = str;
    }
}
