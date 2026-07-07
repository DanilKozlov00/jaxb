package io.reactivex;

import io.reactivex.annotations.NonNull;

/* JADX INFO: loaded from: classes.dex */
public interface CompletableConverter<R> {
    @NonNull
    R a(@NonNull Completable completable);
}
