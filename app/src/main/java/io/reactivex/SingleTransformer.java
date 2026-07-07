package io.reactivex;

import io.reactivex.annotations.NonNull;

/* JADX INFO: loaded from: classes.dex */
public interface SingleTransformer<Upstream, Downstream> {
    @NonNull
    SingleSource<Downstream> a(@NonNull Single<Upstream> single);
}
