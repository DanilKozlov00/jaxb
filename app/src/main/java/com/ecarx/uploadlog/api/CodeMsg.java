package com.ecarx.uploadlog.api;

/* JADX INFO: loaded from: classes.dex */
public class CodeMsg extends BaseCodeMsg {
    String code;
    String data;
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

    public String getData() {
        return this.data;
    }

    public void setData(String str) {
        this.data = str;
    }

    public String toString() {
        return "CodeMsg{message='" + this.message + "', code='" + this.code + "', data='" + this.data + "'}";
    }
}
