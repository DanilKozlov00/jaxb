package io.reactivex.disposables;

import io.reactivex.annotations.Nullable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class SerialDisposable implements Disposable {
    final AtomicReference<Disposable> a;

    public SerialDisposable() {
        this.a = new AtomicReference<>();
    }

    public SerialDisposable(@Nullable Disposable disposable) {
        this.a = new AtomicReference<>(disposable);
    }

    public boolean a(@Nullable Disposable disposable) {
        return DisposableHelper.set(this.a, disposable);
    }

    public boolean b(@Nullable Disposable disposable) {
        return DisposableHelper.replace(this.a, disposable);
    }

    @Nullable
    public Disposable a() {
        Disposable disposable = this.a.get();
        if (disposable == DisposableHelper.DISPOSED) {
            return Disposables.b();
        }
        return disposable;
    }

    @Override // io.reactivex.disposables.Disposable
    public void dispose() {
        DisposableHelper.dispose(this.a);
    }

    @Override // io.reactivex.disposables.Disposable
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(this.a.get());
    }
}
