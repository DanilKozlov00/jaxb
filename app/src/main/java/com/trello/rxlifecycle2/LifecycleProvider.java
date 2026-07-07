package com.trello.rxlifecycle2;

import io.reactivex.Observable;
import javax.annotation.CheckReturnValue;
import javax.annotation.Nonnull;

/* JADX INFO: loaded from: classes.dex */
public interface LifecycleProvider<E> {
    @Nonnull
    @CheckReturnValue
    <T> LifecycleTransformer<T> a(@Nonnull E e);

    @Nonnull
    @CheckReturnValue
    Observable<E> h();

    @Nonnull
    @CheckReturnValue
    <T> LifecycleTransformer<T> i();
}
