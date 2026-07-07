package io.reactivex.processors;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.annotations.NonNull;
import io.reactivex.annotations.Nullable;
import org.reactivestreams.Processor;

/* JADX INFO: loaded from: classes.dex */
public abstract class FlowableProcessor<T> extends Flowable<T> implements FlowableSubscriber<T>, Processor<T, T> {
    public abstract boolean U();

    public abstract boolean V();

    public abstract boolean W();

    @Nullable
    public abstract Throwable X();

    @CheckReturnValue
    @NonNull
    public final FlowableProcessor<T> ac() {
        return this instanceof SerializedProcessor ? this : new SerializedProcessor(this);
    }
}
