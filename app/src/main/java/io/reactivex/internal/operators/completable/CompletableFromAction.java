package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Action;
import io.reactivex.plugins.RxJavaPlugins;

/* JADX INFO: loaded from: classes.dex */
public final class CompletableFromAction extends Completable {
    final Action a;

    public CompletableFromAction(Action action) {
        this.a = action;
    }

    @Override // io.reactivex.Completable
    protected void b(CompletableObserver completableObserver) {
        Disposable disposableA = Disposables.a();
        completableObserver.onSubscribe(disposableA);
        try {
            this.a.a();
            if (!disposableA.isDisposed()) {
                completableObserver.onComplete();
            }
        } catch (Throwable th) {
            Exceptions.b(th);
            if (!disposableA.isDisposed()) {
                completableObserver.onError(th);
            } else {
                RxJavaPlugins.a(th);
            }
        }
    }
}
