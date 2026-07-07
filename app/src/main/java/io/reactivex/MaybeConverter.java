package io.reactivex;

import io.reactivex.annotations.NonNull;

/* JADX INFO: loaded from: classes.dex */
public interface MaybeConverter<T, R> {
    @NonNull
    R a(@NonNull Maybe<T> maybe);
}
