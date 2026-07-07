package com.ecarx.config_plugin.repo.entity;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes.dex */
public class BaseEntity {

    @SerializedName("error")
    private ErrorEntity error;

    public ErrorEntity getError() {
        return this.error;
    }

    public void setError(ErrorEntity errorEntity) {
        this.error = errorEntity;
    }

    public String toString() {
        return "BaseEntity{error=" + this.error + '}';
    }
}
