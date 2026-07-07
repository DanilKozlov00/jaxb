package io.reactivex;

import io.reactivex.annotations.NonNull;

/* JADX INFO: loaded from: classes.dex */
public interface FlowableOnSubscribe<T> {
    void a(@NonNull FlowableEmitter<T> flowableEmitter) throws Exception;
}
