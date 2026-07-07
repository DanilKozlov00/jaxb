package io.reactivex.internal.operators.maybe;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Action;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class MaybeFromAction<T> extends Maybe<T> implements Callable<T> {
    final Action a;

    public MaybeFromAction(Action action) {
        this.a = action;
    }

    @Override // io.reactivex.Maybe
    protected void b(MaybeObserver<? super T> maybeObserver) {
        Disposable disposableA = Disposables.a();
        maybeObserver.onSubscribe(disposableA);
        if (!disposableA.isDisposed()) {
            try {
                this.a.a();
                if (!disposableA.isDisposed()) {
                    maybeObserver.onComplete();
                }
            } catch (Throwable th) {
                Exceptions.b(th);
                if (!disposableA.isDisposed()) {
                    maybeObserver.onError(th);
                } else {
                    RxJavaPlugins.a(th);
                }
            }
        }
    }

    @Override // java.util.concurrent.Callable
    public T call() throws Exception {
        this.a.a();
        return null;
    }
}
