package android.arch.lifecycle;

import android.arch.core.internal.FastSafeIterableMap;
import android.arch.core.internal.SafeIterableMap;
import android.arch.lifecycle.Lifecycle;
import android.support.annotation.MainThread;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.util.Log;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class LifecycleRegistry extends Lifecycle {
    private static final String a = "LifecycleRegistry";
    private final WeakReference<LifecycleOwner> d;
    private FastSafeIterableMap<LifecycleObserver, ObserverWithState> b = new FastSafeIterableMap<>();
    private int e = 0;
    private boolean f = false;
    private boolean g = false;
    private ArrayList<Lifecycle.State> h = new ArrayList<>();
    private Lifecycle.State c = Lifecycle.State.INITIALIZED;

    public LifecycleRegistry(@NonNull LifecycleOwner lifecycleOwner) {
        this.d = new WeakReference<>(lifecycleOwner);
    }

    @MainThread
    public void a(@NonNull Lifecycle.State state) {
        b(state);
    }

    public void a(@NonNull Lifecycle.Event event) {
        b(b(event));
    }

    private void b(Lifecycle.State state) {
        if (this.c != state) {
            this.c = state;
            if (this.f || this.e != 0) {
                this.g = true;
                return;
            }
            this.f = true;
            e();
            this.f = false;
        }
    }

    private boolean c() {
        if (this.b.a() == 0) {
            return true;
        }
        Lifecycle.State state = this.b.d().getValue().a;
        Lifecycle.State state2 = this.b.e().getValue().a;
        return state == state2 && this.c == state2;
    }

    private Lifecycle.State c(LifecycleObserver lifecycleObserver) {
        Map.Entry<LifecycleObserver, ObserverWithState> entryD = this.b.d(lifecycleObserver);
        return a(a(this.c, entryD != null ? entryD.getValue().a : null), !this.h.isEmpty() ? this.h.get(this.h.size() - 1) : null);
    }

    @Override // android.arch.lifecycle.Lifecycle
    public void a(@NonNull LifecycleObserver lifecycleObserver) {
        LifecycleOwner lifecycleOwner;
        ObserverWithState observerWithState = new ObserverWithState(lifecycleObserver, this.c == Lifecycle.State.DESTROYED ? Lifecycle.State.DESTROYED : Lifecycle.State.INITIALIZED);
        if (this.b.a(lifecycleObserver, observerWithState) == null && (lifecycleOwner = this.d.get()) != null) {
            boolean z = this.e != 0 || this.f;
            Lifecycle.State stateC = c(lifecycleObserver);
            this.e++;
            while (observerWithState.a.compareTo(stateC) < 0 && this.b.c(lifecycleObserver)) {
                c(observerWithState.a);
                observerWithState.a(lifecycleOwner, e(observerWithState.a));
                d();
                stateC = c(lifecycleObserver);
            }
            if (!z) {
                e();
            }
            this.e--;
        }
    }

    private void d() {
        this.h.remove(this.h.size() - 1);
    }

    private void c(Lifecycle.State state) {
        this.h.add(state);
    }

    @Override // android.arch.lifecycle.Lifecycle
    public void b(@NonNull LifecycleObserver lifecycleObserver) {
        this.b.b(lifecycleObserver);
    }

    public int b() {
        return this.b.a();
    }

    @Override // android.arch.lifecycle.Lifecycle
    @NonNull
    public Lifecycle.State a() {
        return this.c;
    }

    static Lifecycle.State b(Lifecycle.Event event) {
        switch (event) {
            case ON_CREATE:
            case ON_STOP:
                return Lifecycle.State.CREATED;
            case ON_START:
            case ON_PAUSE:
                return Lifecycle.State.STARTED;
            case ON_RESUME:
                return Lifecycle.State.RESUMED;
            case ON_DESTROY:
                return Lifecycle.State.DESTROYED;
            default:
                throw new IllegalArgumentException("Unexpected event value " + event);
        }
    }

    private static Lifecycle.Event d(Lifecycle.State state) {
        switch (state) {
            case INITIALIZED:
                throw new IllegalArgumentException();
            case CREATED:
                return Lifecycle.Event.ON_DESTROY;
            case STARTED:
                return Lifecycle.Event.ON_STOP;
            case RESUMED:
                return Lifecycle.Event.ON_PAUSE;
            case DESTROYED:
                throw new IllegalArgumentException();
            default:
                throw new IllegalArgumentException("Unexpected state value " + state);
        }
    }

    private static Lifecycle.Event e(Lifecycle.State state) {
        switch (state) {
            case INITIALIZED:
            case DESTROYED:
                return Lifecycle.Event.ON_CREATE;
            case CREATED:
                return Lifecycle.Event.ON_START;
            case STARTED:
                return Lifecycle.Event.ON_RESUME;
            case RESUMED:
                throw new IllegalArgumentException();
            default:
                throw new IllegalArgumentException("Unexpected state value " + state);
        }
    }

    private void a(LifecycleOwner lifecycleOwner) {
        SafeIterableMap<LifecycleObserver, ObserverWithState>.IteratorWithAdditions iteratorWithAdditionsC = this.b.c();
        while (iteratorWithAdditionsC.hasNext() && !this.g) {
            Map.Entry next = iteratorWithAdditionsC.next();
            ObserverWithState observerWithState = (ObserverWithState) next.getValue();
            while (observerWithState.a.compareTo(this.c) < 0 && !this.g && this.b.c((LifecycleObserver) next.getKey())) {
                c(observerWithState.a);
                observerWithState.a(lifecycleOwner, e(observerWithState.a));
                d();
            }
        }
    }

    private void b(LifecycleOwner lifecycleOwner) {
        Iterator<Map.Entry<LifecycleObserver, ObserverWithState>> itB = this.b.b();
        while (itB.hasNext() && !this.g) {
            Map.Entry<LifecycleObserver, ObserverWithState> next = itB.next();
            ObserverWithState value = next.getValue();
            while (value.a.compareTo(this.c) > 0 && !this.g && this.b.c(next.getKey())) {
                Lifecycle.Event eventD = d(value.a);
                c(b(eventD));
                value.a(lifecycleOwner, eventD);
                d();
            }
        }
    }

    private void e() {
        LifecycleOwner lifecycleOwner = this.d.get();
        if (lifecycleOwner == null) {
            Log.w(a, "LifecycleOwner is garbage collected, you shouldn't try dispatch new events from it.");
            return;
        }
        while (!c()) {
            this.g = false;
            if (this.c.compareTo(this.b.d().getValue().a) < 0) {
                b(lifecycleOwner);
            }
            Map.Entry<LifecycleObserver, ObserverWithState> entryE = this.b.e();
            if (!this.g && entryE != null && this.c.compareTo(entryE.getValue().a) > 0) {
                a(lifecycleOwner);
            }
        }
        this.g = false;
    }

    static Lifecycle.State a(@NonNull Lifecycle.State state, @Nullable Lifecycle.State state2) {
        return (state2 == null || state2.compareTo(state) >= 0) ? state : state2;
    }

    static class ObserverWithState {
        Lifecycle.State a;
        GenericLifecycleObserver b;

        ObserverWithState(LifecycleObserver lifecycleObserver, Lifecycle.State state) {
            this.b = Lifecycling.a(lifecycleObserver);
            this.a = state;
        }

        void a(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            Lifecycle.State stateB = LifecycleRegistry.b(event);
            this.a = LifecycleRegistry.a(this.a, stateB);
            this.b.a(lifecycleOwner, event);
            this.a = stateB;
        }
    }
}
