package io.reactivex;

import io.reactivex.annotations.NonNull;

/* JADX INFO: loaded from: classes.dex */
public interface Emitter<T> {
    void a();

    void a(@NonNull T t);

    void a(@NonNull Throwable th);
}
