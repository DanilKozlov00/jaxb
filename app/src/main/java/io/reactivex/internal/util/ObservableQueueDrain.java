package io.reactivex.internal.util;

import io.reactivex.Observer;

/* JADX INFO: loaded from: classes.dex */
public interface ObservableQueueDrain<T, U> {
    int a(int i);

    void a(Observer<? super U> observer, T t);

    boolean a();

    boolean b();

    boolean c();

    Throwable e();
}
