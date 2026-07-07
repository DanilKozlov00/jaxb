package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.internal.subscriptions.EmptySubscription;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes.dex */
public final class FlowableNever extends Flowable<Object> {
    public static final Flowable<Object> b = new FlowableNever();

    private FlowableNever() {
    }

    @Override // io.reactivex.Flowable
    public void e(Subscriber<? super Object> subscriber) {
        subscriber.onSubscribe(EmptySubscription.INSTANCE);
    }
}
