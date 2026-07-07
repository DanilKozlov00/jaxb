package io.reactivex.processors;

import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.annotations.NonNull;
import io.reactivex.annotations.Nullable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes.dex */
public final class AsyncProcessor<T> extends FlowableProcessor<T> {
    static final AsyncSubscription[] b = new AsyncSubscription[0];
    static final AsyncSubscription[] c = new AsyncSubscription[0];
    final AtomicReference<AsyncSubscription<T>[]> d = new AtomicReference<>(b);
    Throwable e;
    T f;

    @CheckReturnValue
    @NonNull
    public static <T> AsyncProcessor<T> T() {
        return new AsyncProcessor<>();
    }

    AsyncProcessor() {
    }

    @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
    public void onSubscribe(Subscription subscription) {
        if (this.d.get() == c) {
            subscription.cancel();
        } else {
            subscription.request(Long.MAX_VALUE);
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onNext(T t) {
        ObjectHelper.a((Object) t, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.d.get() != c) {
            this.f = t;
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onError(Throwable th) {
        ObjectHelper.a(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.d.get() == c) {
            RxJavaPlugins.a(th);
            return;
        }
        this.f = null;
        this.e = th;
        for (AsyncSubscription<T> asyncSubscription : this.d.getAndSet(c)) {
            asyncSubscription.a(th);
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onComplete() {
        int i = 0;
        if (this.d.get() != c) {
            T t = this.f;
            AsyncSubscription<T>[] andSet = this.d.getAndSet(c);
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

    @Override // io.reactivex.processors.FlowableProcessor
    public boolean U() {
        return this.d.get().length != 0;
    }

    @Override // io.reactivex.processors.FlowableProcessor
    public boolean V() {
        return this.d.get() == c && this.e != null;
    }

    @Override // io.reactivex.processors.FlowableProcessor
    public boolean W() {
        return this.d.get() == c && this.e == null;
    }

    @Override // io.reactivex.processors.FlowableProcessor
    @Nullable
    public Throwable X() {
        if (this.d.get() == c) {
            return this.e;
        }
        return null;
    }

    @Override // io.reactivex.Flowable
    protected void e(Subscriber<? super T> subscriber) {
        AsyncSubscription<T> asyncSubscription = new AsyncSubscription<>(subscriber, this);
        subscriber.onSubscribe(asyncSubscription);
        if (a((AsyncSubscription) asyncSubscription)) {
            if (asyncSubscription.isCancelled()) {
                b((AsyncSubscription) asyncSubscription);
                return;
            }
            return;
        }
        Throwable th = this.e;
        if (th != null) {
            subscriber.onError(th);
            return;
        }
        T t = this.f;
        if (t != null) {
            asyncSubscription.complete(t);
        } else {
            asyncSubscription.a();
        }
    }

    boolean a(AsyncSubscription<T> asyncSubscription) {
        AsyncSubscription<T>[] asyncSubscriptionArr;
        AsyncSubscription<T>[] asyncSubscriptionArr2;
        do {
            asyncSubscriptionArr = this.d.get();
            if (asyncSubscriptionArr == c) {
                return false;
            }
            int length = asyncSubscriptionArr.length;
            asyncSubscriptionArr2 = new AsyncSubscription[length + 1];
            System.arraycopy(asyncSubscriptionArr, 0, asyncSubscriptionArr2, 0, length);
            asyncSubscriptionArr2[length] = asyncSubscription;
        } while (!this.d.compareAndSet(asyncSubscriptionArr, asyncSubscriptionArr2));
        return true;
    }

    void b(AsyncSubscription<T> asyncSubscription) {
        AsyncSubscription<T>[] asyncSubscriptionArr;
        AsyncSubscription<T>[] asyncSubscriptionArr2;
        do {
            asyncSubscriptionArr = this.d.get();
            int length = asyncSubscriptionArr.length;
            if (length != 0) {
                int i = -1;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    }
                    if (asyncSubscriptionArr[i2] == asyncSubscription) {
                        i = i2;
                        break;
                    }
                    i2++;
                }
                if (i >= 0) {
                    if (length == 1) {
                        asyncSubscriptionArr2 = b;
                    } else {
                        asyncSubscriptionArr2 = new AsyncSubscription[length - 1];
                        System.arraycopy(asyncSubscriptionArr, 0, asyncSubscriptionArr2, 0, i);
                        System.arraycopy(asyncSubscriptionArr, i + 1, asyncSubscriptionArr2, i, (length - i) - 1);
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        } while (!this.d.compareAndSet(asyncSubscriptionArr, asyncSubscriptionArr2));
    }

    public boolean Y() {
        return this.d.get() == c && this.f != null;
    }

    @Nullable
    public T Z() {
        if (this.d.get() == c) {
            return this.f;
        }
        return null;
    }

    @Deprecated
    public Object[] aa() {
        T tZ = Z();
        return tZ != null ? new Object[]{tZ} : new Object[0];
    }

    @Deprecated
    public T[] c(T[] tArr) {
        T tZ = Z();
        if (tZ == null) {
            if (tArr.length != 0) {
                tArr[0] = null;
            }
        } else {
            if (tArr.length == 0) {
                tArr = (T[]) Arrays.copyOf(tArr, 1);
            }
            tArr[0] = tZ;
            if (tArr.length != 1) {
                tArr[1] = null;
            }
        }
        return tArr;
    }

    static final class AsyncSubscription<T> extends DeferredScalarSubscription<T> {
        private static final long serialVersionUID = 5629876084736248016L;
        final AsyncProcessor<T> f;

        AsyncSubscription(Subscriber<? super T> subscriber, AsyncProcessor<T> asyncProcessor) {
            super(subscriber);
            this.f = asyncProcessor;
        }

        @Override // io.reactivex.internal.subscriptions.DeferredScalarSubscription, org.reactivestreams.Subscription
        public void cancel() {
            if (super.tryCancel()) {
                this.f.b((AsyncSubscription) this);
            }
        }

        void a() {
            if (!isCancelled()) {
                this.downstream.onComplete();
            }
        }

        void a(Throwable th) {
            if (isCancelled()) {
                RxJavaPlugins.a(th);
            } else {
                this.downstream.onError(th);
            }
        }
    }
}
