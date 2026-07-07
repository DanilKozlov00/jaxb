package com.ecarx.config_plugin.app.model;

/* JADX INFO: loaded from: classes.dex */
public class KVModel {
    private String key;
    private String value;

    public KVModel() {
    }

    public KVModel(String str, String str2) {
        this.key = str;
        this.value = str2;
    }

    public KVModel(String str, int i) {
        this(str, String.valueOf(i));
    }

    public String getKey() {
        return this.key;
    }

    public void setKey(String str) {
        this.key = str;
    }

    public String getValue() {
        return this.value;
    }

    public void setValue(String str) {
        this.value = str;
    }
}
