package com.ecarx.uploadlog.api;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class CheckFileCodeMsg {
    String code;
    List<FileRecord> data;
    String message;

    public String getMessage() {
        return this.message;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public String getCode() {
        return this.code;
    }

    public void setCode(String str) {
        this.code = str;
    }

    public List<FileRecord> getData() {
        return this.data;
    }

    public void setData(List<FileRecord> list) {
        this.data = list;
    }
}
