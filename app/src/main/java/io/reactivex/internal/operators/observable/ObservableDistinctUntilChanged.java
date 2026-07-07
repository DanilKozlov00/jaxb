package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.annotations.Nullable;
import io.reactivex.functions.BiPredicate;
import io.reactivex.functions.Function;
import io.reactivex.internal.observers.BasicFuseableObserver;

/* JADX INFO: loaded from: classes.dex */
public final class ObservableDistinctUntilChanged<T, K> extends AbstractObservableWithUpstream<T, T> {
    final Function<? super T, K> b;
    final BiPredicate<? super K, ? super K> c;

    public ObservableDistinctUntilChanged(ObservableSource<T> observableSource, Function<? super T, K> function, BiPredicate<? super K, ? super K> biPredicate) {
        super(observableSource);
        this.b = function;
        this.c = biPredicate;
    }

    @Override // io.reactivex.Observable
    protected void subscribeActual(Observer<? super T> observer) {
        this.a.subscribe(new DistinctUntilChangedObserver(observer, this.b, this.c));
    }

    static final class DistinctUntilChangedObserver<T, K> extends BasicFuseableObserver<T, T> {
        final Function<? super T, K> k;
        final BiPredicate<? super K, ? super K> l;
        K m;
        boolean n;

        DistinctUntilChangedObserver(Observer<? super T> observer, Function<? super T, K> function, BiPredicate<? super K, ? super K> biPredicate) {
            super(observer);
            this.k = function;
            this.l = biPredicate;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // io.reactivex.Observer
        public void onNext(T t) {
            if (!this.i) {
                if (this.j != 0) {
                    this.f.onNext((Object) t);
                    return;
                }
                try {
                    K kApply = this.k.apply(t);
                    if (this.n) {
                        boolean zA = this.l.a(this.m, kApply);
                        this.m = kApply;
                        if (zA) {
                            return;
                        }
                    } else {
                        this.n = true;
                        this.m = kApply;
                    }
                    this.f.onNext((Object) t);
                } catch (Throwable th) {
                    a(th);
                }
            }
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        public int requestFusion(int i) {
            return a(i);
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        @Nullable
        public T poll() throws Exception {
            while (true) {
                T tPoll = this.h.poll();
                if (tPoll == null) {
                    return null;
                }
                K kApply = this.k.apply(tPoll);
                if (!this.n) {
                    this.n = true;
                    this.m = kApply;
                    return tPoll;
                }
                if (!this.l.a(this.m, kApply)) {
                    this.m = kApply;
                    return tPoll;
                }
                this.m = kApply;
            }
        }
    }
}
