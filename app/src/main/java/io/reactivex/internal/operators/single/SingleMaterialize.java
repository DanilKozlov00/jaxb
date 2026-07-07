package io.reactivex.internal.operators.single;

import io.reactivex.Notification;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.annotations.Experimental;
import io.reactivex.internal.operators.mixed.MaterializeSingleObserver;

/* JADX INFO: loaded from: classes.dex */
@Experimental
public final class SingleMaterialize<T> extends Single<Notification<T>> {
    final Single<T> a;

    public SingleMaterialize(Single<T> single) {
        this.a = single;
    }

    @Override // io.reactivex.Single
    protected void b(SingleObserver<? super Notification<T>> singleObserver) {
        this.a.a((SingleObserver) new MaterializeSingleObserver(singleObserver));
    }
}
