package org.greenrobot.eventbus.util;

import android.content.res.Resources;
import android.util.Log;
import org.greenrobot.eventbus.EventBus;

/* JADX INFO: loaded from: classes.dex */
public class ErrorDialogConfig {
    final Resources a;
    final int b;
    final int c;
    EventBus e;
    String g;
    int h;
    Class<?> i;
    boolean f = true;
    final ExceptionToResourceMapping d = new ExceptionToResourceMapping();

    public ErrorDialogConfig(Resources resources, int i, int i2) {
        this.a = resources;
        this.b = i;
        this.c = i2;
    }

    public ErrorDialogConfig a(Class<? extends Throwable> cls, int i) {
        this.d.a(cls, i);
        return this;
    }

    public int a(Throwable th) {
        Integer numA = this.d.a(th);
        if (numA != null) {
            return numA.intValue();
        }
        Log.d(EventBus.a, "No specific message ressource ID found for " + th);
        return this.c;
    }

    public void a(int i) {
        this.h = i;
    }

    public void a(Class<?> cls) {
        this.i = cls;
    }

    public void a() {
        this.f = false;
    }

    public void a(String str) {
        this.g = str;
    }

    public void a(EventBus eventBus) {
        this.e = eventBus;
    }

    EventBus b() {
        return this.e != null ? this.e : EventBus.a();
    }
}
