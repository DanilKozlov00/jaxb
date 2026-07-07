package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.internal.disposables.EmptyDisposable;

/* JADX INFO: loaded from: classes.dex */
public final class CompletableNever extends Completable {
    public static final Completable a = new CompletableNever();

    private CompletableNever() {
    }

    @Override // io.reactivex.Completable
    protected void b(CompletableObserver completableObserver) {
        completableObserver.onSubscribe(EmptyDisposable.NEVER);
    }
}
