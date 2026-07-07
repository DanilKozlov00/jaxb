package io.reactivex.internal.operators.single;

import android.Manifest;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class SingleFromCallable<T> extends Single<T> {
    final Callable<? extends T> a;

    public SingleFromCallable(Callable<? extends T> callable) {
        this.a = callable;
    }

    @Override // io.reactivex.Single
    protected void b(SingleObserver<? super T> singleObserver) {
        Disposable disposableA = Disposables.a();
        singleObserver.onSubscribe(disposableA);
        if (!disposableA.isDisposed()) {
            try {
                Manifest manifest = (Object) ObjectHelper.a((Object) this.a.call(), "The callable returned a null value");
                if (!disposableA.isDisposed()) {
                    singleObserver.onSuccess(manifest);
                }
            } catch (Throwable th) {
                Exceptions.b(th);
                if (!disposableA.isDisposed()) {
                    singleObserver.onError(th);
                } else {
                    RxJavaPlugins.a(th);
                }
            }
        }
    }
}
