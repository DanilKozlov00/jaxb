package io.reactivex.internal.operators.maybe;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.Notification;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.annotations.Experimental;
import io.reactivex.internal.operators.mixed.MaterializeSingleObserver;

/* JADX INFO: loaded from: classes.dex */
@Experimental
public final class MaybeMaterialize<T> extends Single<Notification<T>> {
    final Maybe<T> a;

    public MaybeMaterialize(Maybe<T> maybe) {
        this.a = maybe;
    }

    @Override // io.reactivex.Single
    protected void b(SingleObserver<? super Notification<T>> singleObserver) {
        this.a.a((MaybeObserver) new MaterializeSingleObserver(singleObserver));
    }
}
