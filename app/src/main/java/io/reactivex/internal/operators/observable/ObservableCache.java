package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class ObservableCache<T> extends AbstractObservableWithUpstream<T, T> implements Observer<T> {
    static final CacheDisposable[] e = new CacheDisposable[0];
    static final CacheDisposable[] f = new CacheDisposable[0];
    final AtomicBoolean b;
    final int c;
    final AtomicReference<CacheDisposable<T>[]> d;
    volatile long g;
    final Node<T> h;
    Node<T> i;
    int j;
    Throwable k;
    volatile boolean l;

    public ObservableCache(Observable<T> observable, int i) {
        super(observable);
        this.c = i;
        this.b = new AtomicBoolean();
        Node<T> node = new Node<>(i);
        this.h = node;
        this.i = node;
        this.d = new AtomicReference<>(e);
    }

    @Override // io.reactivex.Observable
    protected void subscribeActual(Observer<? super T> observer) {
        CacheDisposable<T> cacheDisposable = new CacheDisposable<>(observer, this);
        observer.onSubscribe(cacheDisposable);
        a(cacheDisposable);
        if (!this.b.get() && this.b.compareAndSet(false, true)) {
            this.a.subscribe(this);
        } else {
            c(cacheDisposable);
        }
    }

    boolean b() {
        return this.b.get();
    }

    boolean c() {
        return this.d.get().length != 0;
    }

    long d() {
        return this.g;
    }

    void a(CacheDisposable<T> cacheDisposable) {
        CacheDisposable<T>[] cacheDisposableArr;
        CacheDisposable<T>[] cacheDisposableArr2;
        do {
            cacheDisposableArr = this.d.get();
            if (cacheDisposableArr != f) {
                int length = cacheDisposableArr.length;
                cacheDisposableArr2 = new CacheDisposable[length + 1];
                System.arraycopy(cacheDisposableArr, 0, cacheDisposableArr2, 0, length);
                cacheDisposableArr2[length] = cacheDisposable;
            } else {
                return;
            }
        } while (!this.d.compareAndSet(cacheDisposableArr, cacheDisposableArr2));
    }

    void b(CacheDisposable<T> cacheDisposable) {
        CacheDisposable<T>[] cacheDisposableArr;
        CacheDisposable<T>[] cacheDisposableArr2;
        do {
            cacheDisposableArr = this.d.get();
            int length = cacheDisposableArr.length;
            if (length != 0) {
                int i = -1;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    }
                    if (cacheDisposableArr[i2] == cacheDisposable) {
                        i = i2;
                        break;
                    }
                    i2++;
                }
                if (i >= 0) {
                    if (length == 1) {
                        cacheDisposableArr2 = e;
                    } else {
                        cacheDisposableArr2 = new CacheDisposable[length - 1];
                        System.arraycopy(cacheDisposableArr, 0, cacheDisposableArr2, 0, i);
                        System.arraycopy(cacheDisposableArr, i + 1, cacheDisposableArr2, i, (length - i) - 1);
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        } while (!this.d.compareAndSet(cacheDisposableArr, cacheDisposableArr2));
    }

    void c(CacheDisposable<T> cacheDisposable) {
        if (cacheDisposable.getAndIncrement() == 0) {
            int iAddAndGet = 1;
            long j = cacheDisposable.e;
            int i = cacheDisposable.d;
            Node<T> node = cacheDisposable.c;
            Observer<? super T> observer = cacheDisposable.a;
            int i2 = this.c;
            while (!cacheDisposable.f) {
                boolean z = this.l;
                boolean z2 = this.g == j;
                if (z && z2) {
                    cacheDisposable.c = null;
                    Throwable th = this.k;
                    if (th != null) {
                        observer.onError(th);
                        return;
                    } else {
                        observer.onComplete();
                        return;
                    }
                }
                if (!z2) {
                    if (i == i2) {
                        node = node.b;
                        i = 0;
                    }
                    observer.onNext(node.a[i]);
                    i++;
                    j++;
                } else {
                    cacheDisposable.e = j;
                    cacheDisposable.d = i;
                    cacheDisposable.c = node;
                    iAddAndGet = cacheDisposable.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
            cacheDisposable.c = null;
        }
    }

    @Override // io.reactivex.Observer
    public void onSubscribe(Disposable disposable) {
    }

    @Override // io.reactivex.Observer
    public void onNext(T t) {
        int i = this.j;
        if (i == this.c) {
            Node<T> node = new Node<>(i);
            node.a[0] = t;
            this.j = 1;
            this.i.b = node;
            this.i = node;
        } else {
            this.i.a[i] = t;
            this.j = i + 1;
        }
        this.g++;
        for (CacheDisposable<T> cacheDisposable : this.d.get()) {
            c(cacheDisposable);
        }
    }

    @Override // io.reactivex.Observer
    public void onError(Throwable th) {
        this.k = th;
        this.l = true;
        for (CacheDisposable<T> cacheDisposable : this.d.getAndSet(f)) {
            c(cacheDisposable);
        }
    }

    @Override // io.reactivex.Observer
    public void onComplete() {
        this.l = true;
        for (CacheDisposable<T> cacheDisposable : this.d.getAndSet(f)) {
            c(cacheDisposable);
        }
    }

    static final class CacheDisposable<T> extends AtomicInteger implements Disposable {
        private static final long serialVersionUID = 6770240836423125754L;
        final Observer<? super T> a;
        final ObservableCache<T> b;
        Node<T> c;
        int d;
        long e;
        volatile boolean f;

        CacheDisposable(Observer<? super T> observer, ObservableCache<T> observableCache) {
            this.a = observer;
            this.b = observableCache;
            this.c = observableCache.h;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            if (!this.f) {
                this.f = true;
                this.b.b(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.f;
        }
    }

    static final class Node<T> {
        final T[] a;
        volatile Node<T> b;

        Node(int i) {
            this.a = (T[]) new Object[i];
        }
    }
}
