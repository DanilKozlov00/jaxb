package io.reactivex.internal.operators.mixed;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class ObservableConcatMapMaybe<T, R> extends Observable<R> {
    final Observable<T> a;
    final Function<? super T, ? extends MaybeSource<? extends R>> b;
    final ErrorMode c;
    final int d;

    public ObservableConcatMapMaybe(Observable<T> observable, Function<? super T, ? extends MaybeSource<? extends R>> function, ErrorMode errorMode, int i) {
        this.a = observable;
        this.b = function;
        this.c = errorMode;
        this.d = i;
    }

    @Override // io.reactivex.Observable
    protected void subscribeActual(Observer<? super R> observer) {
        if (!ScalarXMapZHelper.a(this.a, this.b, observer)) {
            this.a.subscribe(new ConcatMapMaybeMainObserver(observer, this.b, this.d, this.c));
        }
    }

    static final class ConcatMapMaybeMainObserver<T, R> extends AtomicInteger implements Observer<T>, Disposable {
        static final int l = 0;
        static final int m = 1;
        static final int n = 2;
        private static final long serialVersionUID = -9140123220065488293L;
        final Observer<? super R> a;
        final Function<? super T, ? extends MaybeSource<? extends R>> b;
        final AtomicThrowable c = new AtomicThrowable();
        final ConcatMapMaybeObserver<R> d = new ConcatMapMaybeObserver<>(this);
        final SimplePlainQueue<T> e;
        final ErrorMode f;
        Disposable g;
        volatile boolean h;
        volatile boolean i;
        R j;
        volatile int k;

        ConcatMapMaybeMainObserver(Observer<? super R> observer, Function<? super T, ? extends MaybeSource<? extends R>> function, int i, ErrorMode errorMode) {
            this.a = observer;
            this.b = function;
            this.f = errorMode;
            this.e = new SpscLinkedArrayQueue(i);
        }

        @Override // io.reactivex.Observer
        public void onSubscribe(Disposable disposable) {
            if (DisposableHelper.validate(this.g, disposable)) {
                this.g = disposable;
                this.a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.Observer
        public void onNext(T t) {
            this.e.offer(t);
            b();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            if (this.c.addThrowable(th)) {
                if (this.f == ErrorMode.IMMEDIATE) {
                    this.d.a();
                }
                this.h = true;
                b();
                return;
            }
            RxJavaPlugins.a(th);
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            this.h = true;
            b();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.i = true;
            this.g.dispose();
            this.d.a();
            if (getAndIncrement() == 0) {
                this.e.clear();
                this.j = null;
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.i;
        }

        void a(R r) {
            this.j = r;
            this.k = 2;
            b();
        }

        void a() {
            this.k = 0;
            b();
        }

        void a(Throwable th) {
            if (this.c.addThrowable(th)) {
                if (this.f != ErrorMode.END) {
                    this.g.dispose();
                }
                this.k = 0;
                b();
                return;
            }
            RxJavaPlugins.a(th);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0037, code lost:
        
            r6.clear();
            r11.j = null;
            r4.onError(r7.terminate());
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:?, code lost:
        
            return;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        void b() {
            /*
                r11 = this;
                r3 = 0
                r10 = 0
                r2 = 1
                int r0 = r11.getAndIncrement()
                if (r0 == 0) goto La
            L9:
                return
            La:
                io.reactivex.Observer<? super R> r4 = r11.a
                io.reactivex.internal.util.ErrorMode r5 = r11.f
                io.reactivex.internal.fuseable.SimplePlainQueue<T> r6 = r11.e
                io.reactivex.internal.util.AtomicThrowable r7 = r11.c
                r1 = r2
            L13:
                boolean r0 = r11.i
                if (r0 == 0) goto L25
                r6.clear()
                r11.j = r10
            L1c:
                int r0 = -r1
                int r0 = r11.addAndGet(r0)
                if (r0 == 0) goto L9
                r1 = r0
                goto L13
            L25:
                int r0 = r11.k
                java.lang.Object r8 = r7.get()
                if (r8 == 0) goto L44
                io.reactivex.internal.util.ErrorMode r8 = io.reactivex.internal.util.ErrorMode.IMMEDIATE
                if (r5 == r8) goto L37
                io.reactivex.internal.util.ErrorMode r8 = io.reactivex.internal.util.ErrorMode.BOUNDARY
                if (r5 != r8) goto L44
                if (r0 != 0) goto L44
            L37:
                r6.clear()
                r11.j = r10
                java.lang.Throwable r0 = r7.terminate()
                r4.onError(r0)
                goto L9
            L44:
                if (r0 != 0) goto L94
                boolean r8 = r11.h
                java.lang.Object r9 = r6.poll()
                if (r9 != 0) goto L5d
                r0 = r2
            L4f:
                if (r8 == 0) goto L63
                if (r0 == 0) goto L63
                java.lang.Throwable r0 = r7.terminate()
                if (r0 != 0) goto L5f
                r4.onComplete()
                goto L9
            L5d:
                r0 = r3
                goto L4f
            L5f:
                r4.onError(r0)
                goto L9
            L63:
                if (r0 != 0) goto L1c
                io.reactivex.functions.Function<? super T, ? extends io.reactivex.MaybeSource<? extends R>> r0 = r11.b     // Catch: java.lang.Throwable -> L7c
                java.lang.Object r0 = r0.apply(r9)     // Catch: java.lang.Throwable -> L7c
                java.lang.String r8 = "The mapper returned a null MaybeSource"
                java.lang.Object r0 = io.reactivex.internal.functions.ObjectHelper.a(r0, r8)     // Catch: java.lang.Throwable -> L7c
                io.reactivex.MaybeSource r0 = (io.reactivex.MaybeSource) r0     // Catch: java.lang.Throwable -> L7c
                r11.k = r2
                io.reactivex.internal.operators.mixed.ObservableConcatMapMaybe$ConcatMapMaybeMainObserver$ConcatMapMaybeObserver<R> r8 = r11.d
                r0.a(r8)
                goto L1c
            L7c:
                r0 = move-exception
                io.reactivex.exceptions.Exceptions.b(r0)
                io.reactivex.disposables.Disposable r1 = r11.g
                r1.dispose()
                r6.clear()
                r7.addThrowable(r0)
                java.lang.Throwable r0 = r7.terminate()
                r4.onError(r0)
                goto L9
            L94:
                r8 = 2
                if (r0 != r8) goto L1c
                R r0 = r11.j
                r11.j = r10
                r4.onNext(r0)
                r11.k = r3
                goto L13
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.mixed.ObservableConcatMapMaybe.ConcatMapMaybeMainObserver.b():void");
        }

        static final class ConcatMapMaybeObserver<R> extends AtomicReference<Disposable> implements MaybeObserver<R> {
            private static final long serialVersionUID = -3051469169682093892L;
            final ConcatMapMaybeMainObserver<?, R> a;

            ConcatMapMaybeObserver(ConcatMapMaybeMainObserver<?, R> concatMapMaybeMainObserver) {
                this.a = concatMapMaybeMainObserver;
            }

            @Override // io.reactivex.MaybeObserver, io.reactivex.SingleObserver
            public void onSubscribe(Disposable disposable) {
                DisposableHelper.replace(this, disposable);
            }

            @Override // io.reactivex.MaybeObserver, io.reactivex.SingleObserver
            public void onSuccess(R r) {
                this.a.a(r);
            }

            @Override // io.reactivex.MaybeObserver, io.reactivex.SingleObserver
            public void onError(Throwable th) {
                this.a.a(th);
            }

            @Override // io.reactivex.MaybeObserver
            public void onComplete() {
                this.a.a();
            }

            void a() {
                DisposableHelper.dispose(this);
            }
        }
    }
}
