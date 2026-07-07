package com.ecarx.config_plugin.repo.entity;

/* JADX INFO: loaded from: classes.dex */
public class ECarxIdRes {
    private int code;
    private String ecarxId;
    private String env;
    private ErrorEntity error;
    private String ihuId;
    private String md5;
    private String sessionId;

    public ECarxIdRes(String str, String str2, String str3, String str4, int i) {
        this.ecarxId = str;
        this.code = i;
        this.md5 = str2;
        this.ihuId = str3;
        this.env = str4;
    }

    public String getEnv() {
        return this.env;
    }

    public void setEnv(String str) {
        this.env = str;
    }

    public String getIhuId() {
        if (this.ihuId == null) {
            this.ihuId = "";
        }
        return this.ihuId;
    }

    public void setIhuId(String str) {
        this.ihuId = str;
    }

    public int getCode() {
        return this.code;
    }

    public void setCode(int i) {
        this.code = i;
    }

    public String getMd5() {
        return this.md5;
    }

    public void setMd5(String str) {
        this.md5 = str;
    }

    public ErrorEntity getError() {
        return this.error;
    }

    public String getEcarxId() {
        return this.ecarxId;
    }

    public void setEcarxId(String str) {
        this.ecarxId = str;
    }

    public String getSessionId() {
        return this.sessionId;
    }

    public void setSessionId(String str) {
        this.sessionId = str;
    }

    public String toString() {
        return "{ecarxId='" + this.ecarxId + "', ihuId='" + this.ihuId + "', code=" + this.code + "',env=" + this.env + '}';
    }
}
