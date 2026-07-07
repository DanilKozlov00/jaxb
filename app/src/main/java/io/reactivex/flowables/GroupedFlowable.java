package io.reactivex.flowables;

import io.reactivex.Flowable;
import io.reactivex.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public abstract class GroupedFlowable<K, T> extends Flowable<T> {
    final K b;

    protected GroupedFlowable(@Nullable K k) {
        this.b = k;
    }

    @Nullable
    public K T() {
        return this.b;
    }
}
