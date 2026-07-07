package io.reactivex.subjects;

import io.reactivex.Observer;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.annotations.NonNull;
import io.reactivex.annotations.Nullable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.observers.DeferredScalarDisposable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class AsyncSubject<T> extends Subject<T> {
    static final AsyncDisposable[] a = new AsyncDisposable[0];
    static final AsyncDisposable[] b = new AsyncDisposable[0];
    final AtomicReference<AsyncDisposable<T>[]> c = new AtomicReference<>(a);
    Throwable d;
    T e;

    @CheckReturnValue
    @NonNull
    public static <T> AsyncSubject<T> a() {
        return new AsyncSubject<>();
    }

    AsyncSubject() {
    }

    @Override // io.reactivex.Observer
    public void onSubscribe(Disposable disposable) {
        if (this.c.get() == b) {
            disposable.dispose();
        }
    }

    @Override // io.reactivex.Observer
    public void onNext(T t) {
        ObjectHelper.a((Object) t, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.c.get() != b) {
            this.e = t;
        }
    }

    @Override // io.reactivex.Observer
    public void onError(Throwable th) {
        ObjectHelper.a(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.c.get() == b) {
            RxJavaPlugins.a(th);
            return;
        }
        this.e = null;
        this.d = th;
        for (AsyncDisposable<T> asyncDisposable : this.c.getAndSet(b)) {
            asyncDisposable.a(th);
        }
    }

    @Override // io.reactivex.Observer
    public void onComplete() {
        int i = 0;
        if (this.c.get() != b) {
            T t = this.e;
            AsyncDisposable<T>[] andSet = this.c.getAndSet(b);
            if (t == null) {
                int length = andSet.length;
                while (i < length) {
                    andSet[i].a();
                    i++;
                }
                return;
            }
            int length2 = andSet.length;
            while (i < length2) {
                andSet[i].complete(t);
                i++;
            }
        }
    }

    @Override // io.reactivex.subjects.Subject
    public boolean b() {
        return this.c.get().length != 0;
    }

    @Override // io.reactivex.subjects.Subject
    public boolean c() {
        return this.c.get() == b && this.d != null;
    }

    @Override // io.reactivex.subjects.Subject
    public boolean d() {
        return this.c.get() == b && this.d == null;
    }

    @Override // io.reactivex.subjects.Subject
    public Throwable e() {
        if (this.c.get() == b) {
            return this.d;
        }
        return null;
    }

    @Override // io.reactivex.Observable
    protected void subscribeActual(Observer<? super T> observer) {
        AsyncDisposable<T> asyncDisposable = new AsyncDisposable<>(observer, this);
        observer.onSubscribe(asyncDisposable);
        if (a(asyncDisposable)) {
            if (asyncDisposable.isDisposed()) {
                b(asyncDisposable);
                return;
            }
            return;
        }
        Throwable th = this.d;
        if (th != null) {
            observer.onError(th);
            return;
        }
        T t = this.e;
        if (t != null) {
            asyncDisposable.complete(t);
        } else {
            asyncDisposable.a();
        }
    }

    boolean a(AsyncDisposable<T> asyncDisposable) {
        AsyncDisposable<T>[] asyncDisposableArr;
        AsyncDisposable<T>[] asyncDisposableArr2;
        do {
            asyncDisposableArr = this.c.get();
            if (asyncDisposableArr == b) {
                return false;
            }
            int length = asyncDisposableArr.length;
            asyncDisposableArr2 = new AsyncDisposable[length + 1];
            System.arraycopy(asyncDisposableArr, 0, asyncDisposableArr2, 0, length);
            asyncDisposableArr2[length] = asyncDisposable;
        } while (!this.c.compareAndSet(asyncDisposableArr, asyncDisposableArr2));
        return true;
    }

    void b(AsyncDisposable<T> asyncDisposable) {
        AsyncDisposable<T>[] asyncDisposableArr;
        AsyncDisposable<T>[] asyncDisposableArr2;
        do {
            asyncDisposableArr = this.c.get();
            int length = asyncDisposableArr.length;
            if (length != 0) {
                int i = -1;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    }
                    if (asyncDisposableArr[i2] == asyncDisposable) {
                        i = i2;
                        break;
                    }
                    i2++;
                }
                if (i >= 0) {
                    if (length == 1) {
                        asyncDisposableArr2 = a;
                    } else {
                        asyncDisposableArr2 = new AsyncDisposable[length - 1];
                        System.arraycopy(asyncDisposableArr, 0, asyncDisposableArr2, 0, i);
                        System.arraycopy(asyncDisposableArr, i + 1, asyncDisposableArr2, i, (length - i) - 1);
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        } while (!this.c.compareAndSet(asyncDisposableArr, asyncDisposableArr2));
    }

    public boolean f() {
        return this.c.get() == b && this.e != null;
    }

    @Nullable
    public T g() {
        if (this.c.get() == b) {
            return this.e;
        }
        return null;
    }

    @Deprecated
    public Object[] h() {
        T tG = g();
        return tG != null ? new Object[]{tG} : new Object[0];
    }

    @Deprecated
    public T[] a(T[] tArr) {
        T tG = g();
        if (tG == null) {
            if (tArr.length != 0) {
                tArr[0] = null;
            }
        } else {
            if (tArr.length == 0) {
                tArr = (T[]) Arrays.copyOf(tArr, 1);
            }
            tArr[0] = tG;
            if (tArr.length != 1) {
                tArr[1] = null;
            }
        }
        return tArr;
    }

    static final class AsyncDisposable<T> extends DeferredScalarDisposable<T> {
        private static final long serialVersionUID = 5629876084736248016L;
        final AsyncSubject<T> f;

        AsyncDisposable(Observer<? super T> observer, AsyncSubject<T> asyncSubject) {
            super(observer);
            this.f = asyncSubject;
        }

        @Override // io.reactivex.internal.observers.DeferredScalarDisposable, io.reactivex.disposables.Disposable
        public void dispose() {
            if (super.tryDispose()) {
                this.f.b(this);
            }
        }

        void a() {
            if (!isDisposed()) {
                this.downstream.onComplete();
            }
        }

        void a(Throwable th) {
            if (isDisposed()) {
                RxJavaPlugins.a(th);
            } else {
                this.downstream.onError(th);
            }
        }
    }
}
