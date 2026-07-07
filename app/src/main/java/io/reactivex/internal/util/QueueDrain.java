package io.reactivex.internal.util;

import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes.dex */
public interface QueueDrain<T, U> {
    int a(int i);

    long a(long j);

    boolean a(Subscriber<? super U> subscriber, T t);

    boolean c();

    boolean d();

    boolean e();

    Throwable g();

    long h();
}
