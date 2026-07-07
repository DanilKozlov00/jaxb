package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposables;

/* JADX INFO: loaded from: classes.dex */
public final class SingleJust<T> extends Single<T> {
    final T a;

    public SingleJust(T t) {
        this.a = t;
    }

    @Override // io.reactivex.Single
    protected void b(SingleObserver<? super T> singleObserver) {
        singleObserver.onSubscribe(Disposables.b());
        singleObserver.onSuccess(this.a);
    }
}
