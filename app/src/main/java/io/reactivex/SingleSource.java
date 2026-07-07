package io.reactivex;

import io.reactivex.annotations.NonNull;

/* JADX INFO: loaded from: classes.dex */
public interface SingleSource<T> {
    void a(@NonNull SingleObserver<? super T> singleObserver);
}
