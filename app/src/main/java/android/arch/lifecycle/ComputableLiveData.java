package android.arch.lifecycle;

import android.arch.core.executor.ArchTaskExecutor;
import android.support.annotation.MainThread;
import android.support.annotation.NonNull;
import android.support.annotation.RestrictTo;
import android.support.annotation.VisibleForTesting;
import android.support.annotation.WorkerThread;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public abstract class ComputableLiveData<T> {

    @VisibleForTesting
    final Runnable a;

    @VisibleForTesting
    final Runnable b;
    private final Executor c;
    private final LiveData<T> d;
    private AtomicBoolean e;
    private AtomicBoolean f;

    @WorkerThread
    protected abstract T c();

    public ComputableLiveData() {
        this(ArchTaskExecutor.c());
    }

    public ComputableLiveData(@NonNull Executor executor) {
        this.e = new AtomicBoolean(true);
        this.f = new AtomicBoolean(false);
        this.a = new Runnable() { // from class: android.arch.lifecycle.ComputableLiveData.2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            @WorkerThread
            public void run() {
                boolean z;
                do {
                    if (ComputableLiveData.this.f.compareAndSet(false, true)) {
                        Object objC = null;
                        z = false;
                        while (ComputableLiveData.this.e.compareAndSet(true, false)) {
                            try {
                                objC = ComputableLiveData.this.c();
                                z = true;
                            } finally {
                                ComputableLiveData.this.f.set(false);
                            }
                        }
                        if (z) {
                            ComputableLiveData.this.d.postValue(objC);
                        }
                    } else {
                        z = false;
                    }
                    if (!z) {
                        return;
                    }
                } while (ComputableLiveData.this.e.get());
            }
        };
        this.b = new Runnable() { // from class: android.arch.lifecycle.ComputableLiveData.3
            @Override // java.lang.Runnable
            @MainThread
            public void run() {
                boolean zHasActiveObservers = ComputableLiveData.this.d.hasActiveObservers();
                if (ComputableLiveData.this.e.compareAndSet(false, true) && zHasActiveObservers) {
                    ComputableLiveData.this.c.execute(ComputableLiveData.this.a);
                }
            }
        };
        this.c = executor;
        this.d = new LiveData<T>() { // from class: android.arch.lifecycle.ComputableLiveData.1
            @Override // android.arch.lifecycle.LiveData
            protected void onActive() {
                ComputableLiveData.this.c.execute(ComputableLiveData.this.a);
            }
        };
    }

    @NonNull
    public LiveData<T> a() {
        return this.d;
    }

    public void b() {
        ArchTaskExecutor.a().c(this.b);
    }
}
