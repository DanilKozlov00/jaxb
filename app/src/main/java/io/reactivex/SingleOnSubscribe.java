package io.reactivex;

import io.reactivex.annotations.NonNull;

/* JADX INFO: loaded from: classes.dex */
public interface SingleOnSubscribe<T> {
    void a(@NonNull SingleEmitter<T> singleEmitter) throws Exception;
}
