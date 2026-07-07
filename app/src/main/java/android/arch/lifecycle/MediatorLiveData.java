package android.arch.lifecycle;

import android.arch.core.internal.SafeIterableMap;
import android.support.annotation.CallSuper;
import android.support.annotation.MainThread;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class MediatorLiveData<T> extends MutableLiveData<T> {
    private SafeIterableMap<LiveData<?>, Source<?>> a = new SafeIterableMap<>();

    @MainThread
    public <S> void a(@NonNull LiveData<S> liveData, @NonNull Observer<S> observer) {
        Source<?> source = new Source<>(liveData, observer);
        Source<?> sourceA = this.a.a(liveData, source);
        if (sourceA != null && sourceA.b != observer) {
            throw new IllegalArgumentException("This source was already added with the different observer");
        }
        if (sourceA == null && hasActiveObservers()) {
            source.a();
        }
    }

    @MainThread
    public <S> void a(@NonNull LiveData<S> liveData) {
        Source<?> sourceB = this.a.b(liveData);
        if (sourceB != null) {
            sourceB.b();
        }
    }

    @Override // android.arch.lifecycle.LiveData
    @CallSuper
    protected void onActive() {
        Iterator<Map.Entry<LiveData<?>, Source<?>>> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().getValue().a();
        }
    }

    @Override // android.arch.lifecycle.LiveData
    @CallSuper
    protected void onInactive() {
        Iterator<Map.Entry<LiveData<?>, Source<?>>> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().getValue().b();
        }
    }

    private static class Source<V> implements Observer<V> {
        final LiveData<V> a;
        final Observer<V> b;
        int c = -1;

        Source(LiveData<V> liveData, Observer<V> observer) {
            this.a = liveData;
            this.b = observer;
        }

        void a() {
            this.a.observeForever(this);
        }

        void b() {
            this.a.removeObserver(this);
        }

        @Override // android.arch.lifecycle.Observer
        public void onChanged(@Nullable V v) {
            if (this.c != this.a.getVersion()) {
                this.c = this.a.getVersion();
                this.b.onChanged(v);
            }
        }
    }
}
