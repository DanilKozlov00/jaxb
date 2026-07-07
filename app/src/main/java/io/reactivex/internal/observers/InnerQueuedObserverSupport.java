package io.reactivex.internal.observers;

/* JADX INFO: loaded from: classes.dex */
public interface InnerQueuedObserverSupport<T> {
    void a();

    void a(InnerQueuedObserver<T> innerQueuedObserver);

    void a(InnerQueuedObserver<T> innerQueuedObserver, T t);

    void a(InnerQueuedObserver<T> innerQueuedObserver, Throwable th);
}
