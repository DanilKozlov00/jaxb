package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.internal.disposables.EmptyDisposable;

/* JADX INFO: loaded from: classes.dex */
public final class SingleNever extends Single<Object> {
    public static final Single<Object> a = new SingleNever();

    private SingleNever() {
    }

    @Override // io.reactivex.Single
    protected void b(SingleObserver<? super Object> singleObserver) {
        singleObserver.onSubscribe(EmptyDisposable.NEVER);
    }
}
