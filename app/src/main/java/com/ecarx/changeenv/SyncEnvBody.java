package com.ecarx.changeenv;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes.dex */
public class SyncEnvBody {

    @SerializedName("belongEnv")
    private String a;

    @SerializedName("envChangeStatus")
    private boolean b;

    public String a() {
        return this.a;
    }

    public void a(String str) {
        this.a = str;
    }

    public boolean b() {
        return this.b;
    }

    public void a(boolean z) {
        this.b = z;
    }

    public String toString() {
        return "SyncEnvBody{belongEnv='" + this.a + "', envChangeStatus='" + this.b + "'}";
    }
}
