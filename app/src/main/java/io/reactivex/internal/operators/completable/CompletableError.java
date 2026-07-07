package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.internal.disposables.EmptyDisposable;

/* JADX INFO: loaded from: classes.dex */
public final class CompletableError extends Completable {
    final Throwable a;

    public CompletableError(Throwable th) {
        this.a = th;
    }

    @Override // io.reactivex.Completable
    protected void b(CompletableObserver completableObserver) {
        EmptyDisposable.error(this.a, completableObserver);
    }
}
