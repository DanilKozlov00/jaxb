package io.reactivex.internal.operators.maybe;

import io.reactivex.Flowable;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.annotations.Nullable;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes.dex */
public final class MaybeFlatMapIterableFlowable<T, R> extends Flowable<R> {
    final MaybeSource<T> b;
    final Function<? super T, ? extends Iterable<? extends R>> c;

    public MaybeFlatMapIterableFlowable(MaybeSource<T> maybeSource, Function<? super T, ? extends Iterable<? extends R>> function) {
        this.b = maybeSource;
        this.c = function;
    }

    @Override // io.reactivex.Flowable
    protected void e(Subscriber<? super R> subscriber) {
        this.b.a(new FlatMapIterableObserver(subscriber, this.c));
    }

    static final class FlatMapIterableObserver<T, R> extends BasicIntQueueSubscription<R> implements MaybeObserver<T> {
        private static final long serialVersionUID = -8938804753851907758L;
        final Subscriber<? super R> f;
        final Function<? super T, ? extends Iterable<? extends R>> g;
        final AtomicLong h = new AtomicLong();
        Disposable i;
        volatile Iterator<? extends R> j;
        volatile boolean k;
        boolean l;

        FlatMapIterableObserver(Subscriber<? super R> subscriber, Function<? super T, ? extends Iterable<? extends R>> function) {
            this.f = subscriber;
            this.g = function;
        }

        @Override // io.reactivex.MaybeObserver, io.reactivex.SingleObserver
        public void onSubscribe(Disposable disposable) {
            if (DisposableHelper.validate(this.i, disposable)) {
                this.i = disposable;
                this.f.onSubscribe(this);
            }
        }

        @Override // io.reactivex.MaybeObserver, io.reactivex.SingleObserver
        public void onSuccess(T t) {
            try {
                Iterator<? extends R> it = this.g.apply(t).iterator();
                if (!it.hasNext()) {
                    this.f.onComplete();
                } else {
                    this.j = it;
                    a();
                }
            } catch (Throwable th) {
                Exceptions.b(th);
                this.f.onError(th);
            }
        }

        @Override // io.reactivex.MaybeObserver, io.reactivex.SingleObserver
        public void onError(Throwable th) {
            this.i = DisposableHelper.DISPOSED;
            this.f.onError(th);
        }

        @Override // io.reactivex.MaybeObserver
        public void onComplete() {
            this.f.onComplete();
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                BackpressureHelper.a(this.h, j);
                a();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.k = true;
            this.i.dispose();
            this.i = DisposableHelper.DISPOSED;
        }

        void a(Subscriber<? super R> subscriber, Iterator<? extends R> it) {
            while (!this.k) {
                try {
                    subscriber.onNext(it.next());
                    if (!this.k) {
                        try {
                            if (!it.hasNext()) {
                                subscriber.onComplete();
                                return;
                            }
                        } catch (Throwable th) {
                            Exceptions.b(th);
                            subscriber.onError(th);
                            return;
                        }
                    } else {
                        return;
                    }
                } catch (Throwable th2) {
                    Exceptions.b(th2);
                    subscriber.onError(th2);
                    return;
                }
            }
        }

        void a() {
            if (getAndIncrement() == 0) {
                Subscriber<? super R> subscriber = this.f;
                Iterator<? extends R> it = this.j;
                if (this.l && it != null) {
                    subscriber.onNext(null);
                    subscriber.onComplete();
                    return;
                }
                int i = 1;
                Iterator<? extends R> it2 = it;
                while (true) {
                    if (it2 != null) {
                        long j = this.h.get();
                        if (j == Long.MAX_VALUE) {
                            a(subscriber, it2);
                            return;
                        }
                        long j2 = 0;
                        while (j2 != j) {
                            if (!this.k) {
                                try {
                                    subscriber.onNext((Object) ObjectHelper.a(it2.next(), "The iterator returned a null value"));
                                    if (!this.k) {
                                        j2++;
                                        try {
                                            if (!it2.hasNext()) {
                                                subscriber.onComplete();
                                                return;
                                            }
                                        } catch (Throwable th) {
                                            Exceptions.b(th);
                                            subscriber.onError(th);
                                            return;
                                        }
                                    } else {
                                        return;
                                    }
                                } catch (Throwable th2) {
                                    Exceptions.b(th2);
                                    subscriber.onError(th2);
                                    return;
                                }
                            } else {
                                return;
                            }
                        }
                        if (j2 != 0) {
                            BackpressureHelper.c(this.h, j2);
                        }
                    }
                    int iAddAndGet = addAndGet(-i);
                    if (iAddAndGet != 0) {
                        if (it2 == null) {
                            i = iAddAndGet;
                            it2 = this.j;
                        } else {
                            i = iAddAndGet;
                        }
                    } else {
                        return;
                    }
                }
            }
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        public int requestFusion(int i) {
            if ((i & 2) == 0) {
                return 0;
            }
            this.l = true;
            return 2;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
            this.j = null;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
            return this.j == null;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        @Nullable
        public R poll() throws Exception {
            Iterator<? extends R> it = this.j;
            if (it == null) {
                return null;
            }
            R r = (R) ObjectHelper.a(it.next(), "The iterator returned a null value");
            if (!it.hasNext()) {
                this.j = null;
                return r;
            }
            return r;
        }
    }
}
