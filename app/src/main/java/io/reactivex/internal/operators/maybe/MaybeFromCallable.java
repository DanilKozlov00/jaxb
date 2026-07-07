package io.reactivex.internal.operators.maybe;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class MaybeFromCallable<T> extends Maybe<T> implements Callable<T> {
    final Callable<? extends T> a;

    public MaybeFromCallable(Callable<? extends T> callable) {
        this.a = callable;
    }

    @Override // io.reactivex.Maybe
    protected void b(MaybeObserver<? super T> maybeObserver) {
        Disposable disposableA = Disposables.a();
        maybeObserver.onSubscribe(disposableA);
        if (!disposableA.isDisposed()) {
            try {
                T tCall = this.a.call();
                if (!disposableA.isDisposed()) {
                    if (tCall == null) {
                        maybeObserver.onComplete();
                    } else {
                        maybeObserver.onSuccess(tCall);
                    }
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
        return this.a.call();
    }
}
