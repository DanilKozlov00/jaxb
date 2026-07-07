package io.reactivex.internal.schedulers;

import io.reactivex.Scheduler;
import io.reactivex.annotations.NonNull;

/* JADX INFO: loaded from: classes.dex */
public interface SchedulerMultiWorkerSupport {

    public interface WorkerCallback {
        void a(int i, @NonNull Scheduler.Worker worker);
    }

    void a(int i, @NonNull WorkerCallback workerCallback);
}
