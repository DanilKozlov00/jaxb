package io.reactivex.internal.schedulers;

import io.reactivex.Scheduler;
import io.reactivex.annotations.NonNull;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class IoScheduler extends Scheduler {
    static final RxThreadFactory b;
    static final RxThreadFactory c;
    public static final long d = 60;
    static final CachedWorkerPool h;
    private static final String i = "RxCachedThreadScheduler";
    private static final String j = "RxCachedWorkerPoolEvictor";
    private static final String n = "rx2.io-priority";
    final ThreadFactory f;
    final AtomicReference<CachedWorkerPool> g;
    private static final TimeUnit m = TimeUnit.SECONDS;
    private static final String k = "rx2.io-keep-alive-time";
    private static final long l = Long.getLong(k, 60).longValue();
    static final ThreadWorker e = new ThreadWorker(new RxThreadFactory("RxCachedThreadSchedulerShutdown"));

    static {
        e.dispose();
        int iMax = Math.max(1, Math.min(10, Integer.getInteger(n, 5).intValue()));
        b = new RxThreadFactory(i, iMax);
        c = new RxThreadFactory(j, iMax);
        h = new CachedWorkerPool(0L, null, b);
        h.d();
    }

    static final class CachedWorkerPool implements Runnable {
        final CompositeDisposable a;
        private final long b;
        private final ConcurrentLinkedQueue<ThreadWorker> c;
        private final ScheduledExecutorService d;
        private final Future<?> e;
        private final ThreadFactory f;

        CachedWorkerPool(long j, TimeUnit timeUnit, ThreadFactory threadFactory) {
            ScheduledFuture<?> scheduledFutureScheduleWithFixedDelay;
            ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool;
            this.b = timeUnit != null ? timeUnit.toNanos(j) : 0L;
            this.c = new ConcurrentLinkedQueue<>();
            this.a = new CompositeDisposable();
            this.f = threadFactory;
            if (timeUnit != null) {
                scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, IoScheduler.c);
                scheduledFutureScheduleWithFixedDelay = scheduledExecutorServiceNewScheduledThreadPool.scheduleWithFixedDelay(this, this.b, this.b, TimeUnit.NANOSECONDS);
            } else {
                scheduledFutureScheduleWithFixedDelay = null;
                scheduledExecutorServiceNewScheduledThreadPool = null;
            }
            this.d = scheduledExecutorServiceNewScheduledThreadPool;
            this.e = scheduledFutureScheduleWithFixedDelay;
        }

        @Override // java.lang.Runnable
        public void run() {
            b();
        }

        ThreadWorker a() {
            if (this.a.isDisposed()) {
                return IoScheduler.e;
            }
            while (!this.c.isEmpty()) {
                ThreadWorker threadWorkerPoll = this.c.poll();
                if (threadWorkerPoll != null) {
                    return threadWorkerPoll;
                }
            }
            ThreadWorker threadWorker = new ThreadWorker(this.f);
            this.a.a(threadWorker);
            return threadWorker;
        }

        void a(ThreadWorker threadWorker) {
            threadWorker.a(c() + this.b);
            this.c.offer(threadWorker);
        }

        void b() {
            if (!this.c.isEmpty()) {
                long jC = c();
                for (ThreadWorker threadWorker : this.c) {
                    if (threadWorker.a() <= jC) {
                        if (this.c.remove(threadWorker)) {
                            this.a.b(threadWorker);
                        }
                    } else {
                        return;
                    }
                }
            }
        }

        long c() {
            return System.nanoTime();
        }

        void d() {
            this.a.dispose();
            if (this.e != null) {
                this.e.cancel(true);
            }
            if (this.d != null) {
                this.d.shutdownNow();
            }
        }
    }

    public IoScheduler() {
        this(b);
    }

    public IoScheduler(ThreadFactory threadFactory) {
        this.f = threadFactory;
        this.g = new AtomicReference<>(h);
        c();
    }

    @Override // io.reactivex.Scheduler
    public void c() {
        CachedWorkerPool cachedWorkerPool = new CachedWorkerPool(l, m, this.f);
        if (!this.g.compareAndSet(h, cachedWorkerPool)) {
            cachedWorkerPool.d();
        }
    }

    @Override // io.reactivex.Scheduler
    public void d() {
        CachedWorkerPool cachedWorkerPool;
        do {
            cachedWorkerPool = this.g.get();
            if (cachedWorkerPool == h) {
                return;
            }
        } while (!this.g.compareAndSet(cachedWorkerPool, h));
        cachedWorkerPool.d();
    }

    @Override // io.reactivex.Scheduler
    @NonNull
    public Scheduler.Worker b() {
        return new EventLoopWorker(this.g.get());
    }

    public int e() {
        return this.g.get().a.b();
    }

    static final class EventLoopWorker extends Scheduler.Worker {
        final AtomicBoolean a = new AtomicBoolean();
        private final CompositeDisposable b = new CompositeDisposable();
        private final CachedWorkerPool c;
        private final ThreadWorker d;

        EventLoopWorker(CachedWorkerPool cachedWorkerPool) {
            this.c = cachedWorkerPool;
            this.d = cachedWorkerPool.a();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            if (this.a.compareAndSet(false, true)) {
                this.b.dispose();
                this.c.a(this.d);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.a.get();
        }

        @Override // io.reactivex.Scheduler.Worker
        @NonNull
        public Disposable a(@NonNull Runnable runnable, long j, @NonNull TimeUnit timeUnit) {
            return this.b.isDisposed() ? EmptyDisposable.INSTANCE : this.d.a(runnable, j, timeUnit, this.b);
        }
    }

    static final class ThreadWorker extends NewThreadWorker {
        private long b;

        ThreadWorker(ThreadFactory threadFactory) {
            super(threadFactory);
            this.b = 0L;
        }

        public long a() {
            return this.b;
        }

        public void a(long j) {
            this.b = j;
        }
    }
}
