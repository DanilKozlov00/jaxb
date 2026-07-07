package io.reactivex;

import io.reactivex.annotations.NonNull;
import io.reactivex.annotations.Nullable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Cancellable;

/* JADX INFO: loaded from: classes.dex */
public interface FlowableEmitter<T> extends Emitter<T> {
    void a(@Nullable Disposable disposable);

    void a(@Nullable Cancellable cancellable);

    long b();

    boolean b(@NonNull Throwable th);

    boolean c();

    @NonNull
    FlowableEmitter<T> d();
}
