package io.reactivex;

import io.reactivex.annotations.NonNull;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes.dex */
public interface FlowableOperator<Downstream, Upstream> {
    @NonNull
    Subscriber<? super Upstream> a(@NonNull Subscriber<? super Downstream> subscriber) throws Exception;
}
