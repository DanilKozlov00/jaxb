package io.reactivex;

import io.reactivex.annotations.NonNull;
import io.reactivex.annotations.Nullable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Cancellable;

/* JADX INFO: loaded from: classes.dex */
public interface CompletableEmitter {
    void a();

    void a(@Nullable Disposable disposable);

    void a(@Nullable Cancellable cancellable);

    void a(@NonNull Throwable th);

    boolean b(@NonNull Throwable th);

    boolean isDisposed();
}
