package com.ecarx.uploadlog.api;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class CheckCodeMsg {
    String code;
    Map<String, String> data;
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

    public Map<String, String> getData() {
        return this.data;
    }

    public void setData(Map<String, String> map) {
        this.data = map;
    }
}
