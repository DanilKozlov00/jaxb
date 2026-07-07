package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes.dex */
public final class FlowableConcatArray<T> extends Flowable<T> {
    final Publisher<? extends T>[] b;
    final boolean c;

    public FlowableConcatArray(Publisher<? extends T>[] publisherArr, boolean z) {
        this.b = publisherArr;
        this.c = z;
    }

    @Override // io.reactivex.Flowable
    protected void e(Subscriber<? super T> subscriber) {
        ConcatArraySubscriber concatArraySubscriber = new ConcatArraySubscriber(this.b, this.c, subscriber);
        subscriber.onSubscribe(concatArraySubscriber);
        concatArraySubscriber.onComplete();
    }

    static final class ConcatArraySubscriber<T> extends SubscriptionArbiter implements FlowableSubscriber<T> {
        private static final long serialVersionUID = -8158322871608889516L;
        final Subscriber<? super T> a;
        final Publisher<? extends T>[] b;
        final boolean c;
        final AtomicInteger d;
        int e;
        List<Throwable> f;
        long g;

        ConcatArraySubscriber(Publisher<? extends T>[] publisherArr, boolean z, Subscriber<? super T> subscriber) {
            super(false);
            this.a = subscriber;
            this.b = publisherArr;
            this.c = z;
            this.d = new AtomicInteger();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            setSubscription(subscription);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            this.g++;
            this.a.onNext(t);
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.c) {
                List arrayList = this.f;
                if (arrayList == null) {
                    arrayList = new ArrayList((this.b.length - this.e) + 1);
                    this.f = arrayList;
                }
                arrayList.add(th);
                onComplete();
                return;
            }
            this.a.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.d.getAndIncrement() == 0) {
                Publisher<? extends T>[] publisherArr = this.b;
                int length = publisherArr.length;
                int i = this.e;
                while (i != length) {
                    Publisher<? extends T> publisher = publisherArr[i];
                    if (publisher == null) {
                        NullPointerException nullPointerException = new NullPointerException("A Publisher entry is null");
                        if (this.c) {
                            List arrayList = this.f;
                            if (arrayList == null) {
                                arrayList = new ArrayList((length - i) + 1);
                                this.f = arrayList;
                            }
                            arrayList.add(nullPointerException);
                            i++;
                        } else {
                            this.a.onError(nullPointerException);
                            return;
                        }
                    } else {
                        long j = this.g;
                        if (j != 0) {
                            this.g = 0L;
                            produced(j);
                        }
                        publisher.d(this);
                        int i2 = i + 1;
                        this.e = i2;
                        if (this.d.decrementAndGet() == 0) {
                            return;
                        } else {
                            i = i2;
                        }
                    }
                }
                List<Throwable> list = this.f;
                if (list != null) {
                    if (list.size() == 1) {
                        this.a.onError(list.get(0));
                        return;
                    } else {
                        this.a.onError(new CompositeException(list));
                        return;
                    }
                }
                this.a.onComplete();
            }
        }
    }
}
