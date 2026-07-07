package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.Notification;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.annotations.Experimental;
import io.reactivex.internal.operators.mixed.MaterializeSingleObserver;

/* JADX INFO: loaded from: classes.dex */
@Experimental
public final class CompletableMaterialize<T> extends Single<Notification<T>> {
    final Completable a;

    public CompletableMaterialize(Completable completable) {
        this.a = completable;
    }

    @Override // io.reactivex.Single
    protected void b(SingleObserver<? super Notification<T>> singleObserver) {
        this.a.a((CompletableObserver) new MaterializeSingleObserver(singleObserver));
    }
}
