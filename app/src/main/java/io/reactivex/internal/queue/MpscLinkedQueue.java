package io.reactivex.internal.queue;

import io.reactivex.annotations.Nullable;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class MpscLinkedQueue<T> implements SimplePlainQueue<T> {
    private final AtomicReference<LinkedQueueNode<T>> a = new AtomicReference<>();
    private final AtomicReference<LinkedQueueNode<T>> b = new AtomicReference<>();

    public MpscLinkedQueue() {
        LinkedQueueNode<T> linkedQueueNode = new LinkedQueueNode<>();
        b(linkedQueueNode);
        a(linkedQueueNode);
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public boolean offer(T t) {
        if (t == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        LinkedQueueNode<T> linkedQueueNode = new LinkedQueueNode<>(t);
        a(linkedQueueNode).a(linkedQueueNode);
        return true;
    }

    @Override // io.reactivex.internal.fuseable.SimplePlainQueue, io.reactivex.internal.fuseable.SimpleQueue
    @Nullable
    public T poll() {
        LinkedQueueNode<T> linkedQueueNodeC;
        LinkedQueueNode<T> linkedQueueNodeC2 = c();
        LinkedQueueNode<T> linkedQueueNodeC3 = linkedQueueNodeC2.c();
        if (linkedQueueNodeC3 != null) {
            T tA = linkedQueueNodeC3.a();
            b(linkedQueueNodeC3);
            return tA;
        }
        if (linkedQueueNodeC2 != a()) {
            do {
                linkedQueueNodeC = linkedQueueNodeC2.c();
            } while (linkedQueueNodeC == null);
            T tA2 = linkedQueueNodeC.a();
            b(linkedQueueNodeC);
            return tA2;
        }
        return null;
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public boolean offer(T t, T t2) {
        offer(t);
        offer(t2);
        return true;
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public void clear() {
        while (poll() != null && !isEmpty()) {
        }
    }

    LinkedQueueNode<T> a() {
        return this.a.get();
    }

    LinkedQueueNode<T> a(LinkedQueueNode<T> linkedQueueNode) {
        return this.a.getAndSet(linkedQueueNode);
    }

    LinkedQueueNode<T> b() {
        return this.b.get();
    }

    LinkedQueueNode<T> c() {
        return this.b.get();
    }

    void b(LinkedQueueNode<T> linkedQueueNode) {
        this.b.lazySet(linkedQueueNode);
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public boolean isEmpty() {
        return b() == a();
    }

    static final class LinkedQueueNode<E> extends AtomicReference<LinkedQueueNode<E>> {
        private static final long serialVersionUID = 2404266111789071508L;
        private E a;

        LinkedQueueNode() {
        }

        LinkedQueueNode(E e) {
            a(e);
        }

        public E a() {
            E eB = b();
            a((Object) null);
            return eB;
        }

        public E b() {
            return this.a;
        }

        public void a(E e) {
            this.a = e;
        }

        public void a(LinkedQueueNode<E> linkedQueueNode) {
            lazySet(linkedQueueNode);
        }

        public LinkedQueueNode<E> c() {
            return get();
        }
    }
}
