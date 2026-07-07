package io.reactivex.subjects;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.annotations.NonNull;
import io.reactivex.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public abstract class Subject<T> extends Observable<T> implements Observer<T> {
    public abstract boolean b();

    public abstract boolean c();

    public abstract boolean d();

    @Nullable
    public abstract Throwable e();

    @NonNull
    public final Subject<T> m() {
        return this instanceof SerializedSubject ? this : new SerializedSubject(this);
    }
}
