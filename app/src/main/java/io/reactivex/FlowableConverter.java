package io.reactivex;

import io.reactivex.annotations.NonNull;

/* JADX INFO: loaded from: classes.dex */
public interface FlowableConverter<T, R> {
    @NonNull
    R a(@NonNull Flowable<T> flowable);
}
