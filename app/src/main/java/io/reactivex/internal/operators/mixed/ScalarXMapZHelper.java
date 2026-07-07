package io.reactivex.internal.operators.mixed;

import android.Manifest;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.MaybeSource;
import io.reactivex.Observer;
import io.reactivex.SingleSource;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.operators.maybe.MaybeToObservable;
import io.reactivex.internal.operators.single.SingleToObservable;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
final class ScalarXMapZHelper {
    private ScalarXMapZHelper() {
        throw new IllegalStateException("No instances!");
    }

    static <T> boolean a(Object obj, Function<? super T, ? extends CompletableSource> function, CompletableObserver completableObserver) {
        if (obj instanceof Callable) {
            CompletableSource completableSource = null;
            try {
                Manifest manifest = (Object) ((Callable) obj).call();
                if (manifest != null) {
                    completableSource = (CompletableSource) ObjectHelper.a(function.apply(manifest), "The mapper returned a null CompletableSource");
                }
                if (completableSource == null) {
                    EmptyDisposable.complete(completableObserver);
                } else {
                    completableSource.a(completableObserver);
                }
                return true;
            } catch (Throwable th) {
                Exceptions.b(th);
                EmptyDisposable.error(th, completableObserver);
                return true;
            }
        }
        return false;
    }

    static <T, R> boolean a(Object obj, Function<? super T, ? extends MaybeSource<? extends R>> function, Observer<? super R> observer) {
        if (obj instanceof Callable) {
            MaybeSource maybeSource = null;
            try {
                Manifest manifest = (Object) ((Callable) obj).call();
                if (manifest != null) {
                    maybeSource = (MaybeSource) ObjectHelper.a(function.apply(manifest), "The mapper returned a null MaybeSource");
                }
                if (maybeSource == null) {
                    EmptyDisposable.complete(observer);
                } else {
                    maybeSource.a(MaybeToObservable.a(observer));
                }
                return true;
            } catch (Throwable th) {
                Exceptions.b(th);
                EmptyDisposable.error(th, observer);
                return true;
            }
        }
        return false;
    }

    static <T, R> boolean b(Object obj, Function<? super T, ? extends SingleSource<? extends R>> function, Observer<? super R> observer) {
        if (obj instanceof Callable) {
            SingleSource singleSource = null;
            try {
                Manifest manifest = (Object) ((Callable) obj).call();
                if (manifest != null) {
                    singleSource = (SingleSource) ObjectHelper.a(function.apply(manifest), "The mapper returned a null SingleSource");
                }
                if (singleSource == null) {
                    EmptyDisposable.complete(observer);
                } else {
                    singleSource.a(SingleToObservable.a(observer));
                }
                return true;
            } catch (Throwable th) {
                Exceptions.b(th);
                EmptyDisposable.error(th, observer);
                return true;
            }
        }
        return false;
    }
}
