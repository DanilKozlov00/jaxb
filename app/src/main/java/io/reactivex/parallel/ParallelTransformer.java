package io.reactivex.parallel;

import io.reactivex.annotations.NonNull;

/* JADX INFO: loaded from: classes.dex */
public interface ParallelTransformer<Upstream, Downstream> {
    @NonNull
    ParallelFlowable<Downstream> a(@NonNull ParallelFlowable<Upstream> parallelFlowable);
}
