package io.reactivex.observables;

import io.reactivex.Observable;
import io.reactivex.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public abstract class GroupedObservable<K, T> extends Observable<T> {
    final K b;

    protected GroupedObservable(@Nullable K k) {
        this.b = k;
    }

    @Nullable
    public K b() {
        return this.b;
    }
}
