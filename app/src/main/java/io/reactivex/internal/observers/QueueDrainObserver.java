package io.reactivex.internal.observers;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.util.ObservableQueueDrain;
import io.reactivex.internal.util.QueueDrainHelper;

/* JADX INFO: loaded from: classes.dex */
public abstract class QueueDrainObserver<T, U, V> extends QueueDrainSubscriberPad2 implements Observer<T>, ObservableQueueDrain<U, V> {
    protected final Observer<? super V> a;
    protected final SimplePlainQueue<U> b;
    protected volatile boolean c;
    protected volatile boolean d;
    protected Throwable e;

    public QueueDrainObserver(Observer<? super V> observer, SimplePlainQueue<U> simplePlainQueue) {
        this.a = observer;
        this.b = simplePlainQueue;
    }

    @Override // io.reactivex.internal.util.ObservableQueueDrain
    public final boolean a() {
        return this.c;
    }

    @Override // io.reactivex.internal.util.ObservableQueueDrain
    public final boolean b() {
        return this.d;
    }

    @Override // io.reactivex.internal.util.ObservableQueueDrain
    public final boolean c() {
        return this.J.getAndIncrement() == 0;
    }

    public final boolean d() {
        return this.J.get() == 0 && this.J.compareAndSet(0, 1);
    }

    protected final void a(U u, boolean z, Disposable disposable) {
        Observer<? super V> observer = this.a;
        SimplePlainQueue<U> simplePlainQueue = this.b;
        if (this.J.get() == 0 && this.J.compareAndSet(0, 1)) {
            a(observer, u);
            if (a(-1) == 0) {
                return;
            }
        } else {
            simplePlainQueue.offer(u);
            if (!c()) {
                return;
            }
        }
        QueueDrainHelper.a(simplePlainQueue, observer, z, disposable, this);
    }

    protected final void b(U u, boolean z, Disposable disposable) {
        Observer<? super V> observer = this.a;
        SimplePlainQueue<U> simplePlainQueue = this.b;
        if (this.J.get() == 0 && this.J.compareAndSet(0, 1)) {
            if (simplePlainQueue.isEmpty()) {
                a(observer, u);
                if (a(-1) == 0) {
                    return;
                }
            } else {
                simplePlainQueue.offer(u);
            }
        } else {
            simplePlainQueue.offer(u);
            if (!c()) {
                return;
            }
        }
        QueueDrainHelper.a(simplePlainQueue, observer, z, disposable, this);
    }

    @Override // io.reactivex.internal.util.ObservableQueueDrain
    public final Throwable e() {
        return this.e;
    }

    @Override // io.reactivex.internal.util.ObservableQueueDrain
    public final int a(int i) {
        return this.J.addAndGet(i);
    }

    @Override // io.reactivex.internal.util.ObservableQueueDrain
    public void a(Observer<? super V> observer, U u) {
    }
}
