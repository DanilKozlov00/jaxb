package io.reactivex.internal.util;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.functions.BooleanSupplier;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes.dex */
public final class QueueDrainHelper {
    static final long a = Long.MIN_VALUE;
    static final long b = Long.MAX_VALUE;

    private QueueDrainHelper() {
        throw new IllegalStateException("No instances!");
    }

    public static <T, U> void a(SimplePlainQueue<T> simplePlainQueue, Subscriber<? super U> subscriber, boolean z, Disposable disposable, QueueDrain<T, U> queueDrain) {
        int i = 1;
        while (true) {
            boolean zD = queueDrain.d();
            T tPoll = simplePlainQueue.poll();
            boolean z2 = tPoll == null;
            if (a(zD, z2, subscriber, z, simplePlainQueue, queueDrain)) {
                if (disposable != null) {
                    disposable.dispose();
                    return;
                }
                return;
            } else if (!z2) {
                long jH = queueDrain.h();
                if (jH != 0) {
                    if (queueDrain.a(subscriber, tPoll) && jH != b) {
                        queueDrain.a(1L);
                    }
                } else {
                    simplePlainQueue.clear();
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    subscriber.onError(new MissingBackpressureException("Could not emit value due to lack of requests."));
                    return;
                }
            } else {
                int iA = queueDrain.a(-i);
                if (iA == 0) {
                    return;
                } else {
                    i = iA;
                }
            }
        }
    }

    public static <T, U> boolean a(boolean z, boolean z2, Subscriber<?> subscriber, boolean z3, SimpleQueue<?> simpleQueue, QueueDrain<T, U> queueDrain) {
        if (queueDrain.c()) {
            simpleQueue.clear();
            return true;
        }
        if (z) {
            if (z3) {
                if (z2) {
                    Throwable thG = queueDrain.g();
                    if (thG != null) {
                        subscriber.onError(thG);
                        return true;
                    }
                    subscriber.onComplete();
                    return true;
                }
            } else {
                Throwable thG2 = queueDrain.g();
                if (thG2 != null) {
                    simpleQueue.clear();
                    subscriber.onError(thG2);
                    return true;
                }
                if (z2) {
                    subscriber.onComplete();
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0031, code lost:
    
        r0 = r14.a(-r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0036, code lost:
    
        if (r0 == 0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0038, code lost:
    
        r7 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static <T, U> void a(io.reactivex.internal.fuseable.SimplePlainQueue<T> r10, io.reactivex.Observer<? super U> r11, boolean r12, io.reactivex.disposables.Disposable r13, io.reactivex.internal.util.ObservableQueueDrain<T, U> r14) {
        /*
            r8 = 1
            r7 = r8
        L2:
            boolean r0 = r14.b()
            boolean r1 = r10.isEmpty()
            r2 = r11
            r3 = r12
            r4 = r10
            r5 = r13
            r6 = r14
            boolean r0 = a(r0, r1, r2, r3, r4, r5, r6)
            if (r0 == 0) goto L19
        L15:
            return
        L16:
            r14.a(r11, r9)
        L19:
            boolean r0 = r14.b()
            java.lang.Object r9 = r10.poll()
            if (r9 != 0) goto L3a
            r1 = r8
        L24:
            r2 = r11
            r3 = r12
            r4 = r10
            r5 = r13
            r6 = r14
            boolean r0 = a(r0, r1, r2, r3, r4, r5, r6)
            if (r0 != 0) goto L15
            if (r1 == 0) goto L16
            int r0 = -r7
            int r0 = r14.a(r0)
            if (r0 == 0) goto L15
            r7 = r0
            goto L2
        L3a:
            r1 = 0
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.util.QueueDrainHelper.a(io.reactivex.internal.fuseable.SimplePlainQueue, io.reactivex.Observer, boolean, io.reactivex.disposables.Disposable, io.reactivex.internal.util.ObservableQueueDrain):void");
    }

    public static <T, U> boolean a(boolean z, boolean z2, Observer<?> observer, boolean z3, SimpleQueue<?> simpleQueue, Disposable disposable, ObservableQueueDrain<T, U> observableQueueDrain) {
        if (observableQueueDrain.a()) {
            simpleQueue.clear();
            disposable.dispose();
            return true;
        }
        if (z) {
            if (z3) {
                if (z2) {
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    Throwable thE = observableQueueDrain.e();
                    if (thE != null) {
                        observer.onError(thE);
                        return true;
                    }
                    observer.onComplete();
                    return true;
                }
            } else {
                Throwable thE2 = observableQueueDrain.e();
                if (thE2 != null) {
                    simpleQueue.clear();
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    observer.onError(thE2);
                    return true;
                }
                if (z2) {
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    observer.onComplete();
                    return true;
                }
            }
        }
        return false;
    }

    public static <T> SimpleQueue<T> a(int i) {
        return i < 0 ? new SpscLinkedArrayQueue(-i) : new SpscArrayQueue(i);
    }

    public static void a(Subscription subscription, int i) {
        subscription.request(i < 0 ? b : i);
    }

    public static <T> boolean a(long j, Subscriber<? super T> subscriber, Queue<T> queue, AtomicLong atomicLong, BooleanSupplier booleanSupplier) {
        long j2;
        do {
            j2 = atomicLong.get();
        } while (!atomicLong.compareAndSet(j2, BackpressureHelper.a(b & j2, j) | (j2 & Long.MIN_VALUE)));
        if (j2 != Long.MIN_VALUE) {
            return false;
        }
        b(j | Long.MIN_VALUE, subscriber, queue, atomicLong, booleanSupplier);
        return true;
    }

    static boolean a(BooleanSupplier booleanSupplier) {
        try {
            return booleanSupplier.a();
        } catch (Throwable th) {
            Exceptions.b(th);
            return true;
        }
    }

    static <T> boolean b(long j, Subscriber<? super T> subscriber, Queue<T> queue, AtomicLong atomicLong, BooleanSupplier booleanSupplier) {
        long j2 = j & Long.MIN_VALUE;
        while (true) {
            if (j2 != j) {
                if (a(booleanSupplier)) {
                    return true;
                }
                T tPoll = queue.poll();
                if (tPoll == null) {
                    subscriber.onComplete();
                    return true;
                }
                subscriber.onNext(tPoll);
                j2++;
            } else {
                if (a(booleanSupplier)) {
                    return true;
                }
                if (queue.isEmpty()) {
                    subscriber.onComplete();
                    return true;
                }
                j = atomicLong.get();
                if (j == j2) {
                    j = atomicLong.addAndGet(-(j2 & b));
                    if ((j & b) == 0) {
                        return false;
                    }
                    j2 = j & Long.MIN_VALUE;
                } else {
                    continue;
                }
            }
        }
    }

    public static <T> void a(Subscriber<? super T> subscriber, Queue<T> queue, AtomicLong atomicLong, BooleanSupplier booleanSupplier) {
        long j;
        long j2;
        if (queue.isEmpty()) {
            subscriber.onComplete();
            return;
        }
        if (!b(atomicLong.get(), subscriber, queue, atomicLong, booleanSupplier)) {
            do {
                j = atomicLong.get();
                if ((j & Long.MIN_VALUE) == 0) {
                    j2 = j | Long.MIN_VALUE;
                } else {
                    return;
                }
            } while (!atomicLong.compareAndSet(j, j2));
            if (j != 0) {
                b(j2, subscriber, queue, atomicLong, booleanSupplier);
            }
        }
    }
}
