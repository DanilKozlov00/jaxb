package com.tencent.bugly.beta.upgrade;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.bugly.beta.global.e;
import com.tencent.bugly.crashreport.common.strategy.StrategyBean;
import com.tencent.bugly.proguard.ah;
import com.tencent.bugly.proguard.bk;
import com.tencent.bugly.proguard.m;

/* JADX INFO: compiled from: BUGLY */
/* JADX INFO: loaded from: classes.dex */
public class BetaUploadStrategy implements Parcelable, Parcelable.Creator<BetaUploadStrategy> {
    public static final Parcelable.Creator<BetaUploadStrategy> CREATOR = new BetaUploadStrategy();
    public bk a;
    public long b;

    public BetaUploadStrategy() {
        this.a = new bk();
        this.a.b = true;
        this.a.c = true;
        if (e.E.Q) {
            this.a.d = StrategyBean.b;
            this.a.e = StrategyBean.b;
        } else {
            this.a.d = "http://android.bugly.qq.com/rqd/async";
            this.a.e = "http://android.bugly.qq.com/rqd/async";
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.a.h = jCurrentTimeMillis;
        this.b = jCurrentTimeMillis;
    }

    public BetaUploadStrategy(Parcel parcel) {
        this.a = (bk) ah.a(parcel.createByteArray(), bk.class);
        this.b = parcel.readLong();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByteArray(ah.a((m) this.a));
        parcel.writeLong(this.b);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public BetaUploadStrategy createFromParcel(Parcel parcel) {
        return new BetaUploadStrategy(parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public BetaUploadStrategy[] newArray(int i) {
        return new BetaUploadStrategy[i];
    }
}
