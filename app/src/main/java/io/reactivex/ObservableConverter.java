package io.reactivex;

import io.reactivex.annotations.NonNull;

/* JADX INFO: loaded from: classes.dex */
public interface ObservableConverter<T, R> {
    @NonNull
    R a(@NonNull Observable<T> observable);
}
