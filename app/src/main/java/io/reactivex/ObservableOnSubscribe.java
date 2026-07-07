package io.reactivex;

import io.reactivex.annotations.NonNull;

/* JADX INFO: loaded from: classes.dex */
public interface ObservableOnSubscribe<T> {
    void a(@NonNull ObservableEmitter<T> observableEmitter) throws Exception;
}
