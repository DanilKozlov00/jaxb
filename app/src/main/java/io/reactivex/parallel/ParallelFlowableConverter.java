package io.reactivex.parallel;

import io.reactivex.annotations.NonNull;

/* JADX INFO: loaded from: classes.dex */
public interface ParallelFlowableConverter<T, R> {
    @NonNull
    R a(@NonNull ParallelFlowable<T> parallelFlowable);
}
