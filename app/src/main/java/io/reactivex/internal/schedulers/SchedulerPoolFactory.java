package io.reactivex.internal.schedulers;

import java.util.ArrayList;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class SchedulerPoolFactory {
    static final String a = "rx2.purge-enabled";
    public static final boolean b;
    static final String c = "rx2.purge-period-seconds";
    public static final int d;
    static final AtomicReference<ScheduledExecutorService> e = new AtomicReference<>();
    static final Map<ScheduledThreadPoolExecutor, Object> f = new ConcurrentHashMap();

    private SchedulerPoolFactory() {
        throw new IllegalStateException("No instances!");
    }

    static {
        Properties properties = System.getProperties();
        PurgeProperties purgeProperties = new PurgeProperties();
        purgeProperties.a(properties);
        b = purgeProperties.a;
        d = purgeProperties.b;
        a();
    }

    public static void a() {
        a(b);
    }

    static void a(boolean z) {
        if (!z) {
            return;
        }
        while (true) {
            ScheduledExecutorService scheduledExecutorService = e.get();
            if (scheduledExecutorService == null) {
                ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, new RxThreadFactory("RxSchedulerPurge"));
                if (e.compareAndSet(scheduledExecutorService, scheduledExecutorServiceNewScheduledThreadPool)) {
                    scheduledExecutorServiceNewScheduledThreadPool.scheduleAtFixedRate(new ScheduledTask(), d, d, TimeUnit.SECONDS);
                    return;
                }
                scheduledExecutorServiceNewScheduledThreadPool.shutdownNow();
            } else {
                return;
            }
        }
    }

    public static void b() {
        ScheduledExecutorService andSet = e.getAndSet(null);
        if (andSet != null) {
            andSet.shutdownNow();
        }
        f.clear();
    }

    static final class PurgeProperties {
        boolean a;
        int b;

        PurgeProperties() {
        }

        void a(Properties properties) {
            if (properties.containsKey(SchedulerPoolFactory.a)) {
                this.a = Boolean.parseBoolean(properties.getProperty(SchedulerPoolFactory.a));
            } else {
                this.a = true;
            }
            if (this.a && properties.containsKey(SchedulerPoolFactory.c)) {
                try {
                    this.b = Integer.parseInt(properties.getProperty(SchedulerPoolFactory.c));
                    return;
                } catch (NumberFormatException e) {
                    this.b = 1;
                    return;
                }
            }
            this.b = 1;
        }
    }

    public static ScheduledExecutorService a(ThreadFactory threadFactory) {
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, threadFactory);
        a(b, scheduledExecutorServiceNewScheduledThreadPool);
        return scheduledExecutorServiceNewScheduledThreadPool;
    }

    static void a(boolean z, ScheduledExecutorService scheduledExecutorService) {
        if (z && (scheduledExecutorService instanceof ScheduledThreadPoolExecutor)) {
            f.put((ScheduledThreadPoolExecutor) scheduledExecutorService, scheduledExecutorService);
        }
    }

    static final class ScheduledTask implements Runnable {
        ScheduledTask() {
        }

        @Override // java.lang.Runnable
        public void run() {
            for (ScheduledThreadPoolExecutor scheduledThreadPoolExecutor : new ArrayList(SchedulerPoolFactory.f.keySet())) {
                if (scheduledThreadPoolExecutor.isShutdown()) {
                    SchedulerPoolFactory.f.remove(scheduledThreadPoolExecutor);
                } else {
                    scheduledThreadPoolExecutor.purge();
                }
            }
        }
    }
}
