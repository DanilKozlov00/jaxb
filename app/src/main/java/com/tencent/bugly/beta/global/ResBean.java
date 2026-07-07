package com.tencent.bugly.beta.global;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: BUGLY */
/* JADX INFO: loaded from: classes.dex */
public class ResBean implements Parcelable, Parcelable.Creator<ResBean> {
    public static ResBean a;
    public static final String[] b = {"IMG_title", "VAL_style"};
    public static final Parcelable.Creator<ResBean> CREATOR = new ResBean();
    private Map<String, String> e = new ConcurrentHashMap();
    public final String c = "#273238";
    public final String d = "#757575";

    public ResBean() {
    }

    public ResBean(Parcel parcel) {
        try {
            for (String str : b) {
                this.e.put(str, parcel.readString());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String a(String str) {
        return this.e.get(str);
    }

    public void a(String str, Object obj) {
        if (obj instanceof String) {
            this.e.put(str, (String) obj);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        for (String str : b) {
            parcel.writeString(this.e.get(str));
        }
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public ResBean createFromParcel(Parcel parcel) {
        return new ResBean(parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public ResBean[] newArray(int i) {
        return new ResBean[0];
    }
}
