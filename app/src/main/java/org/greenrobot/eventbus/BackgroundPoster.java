package org.greenrobot.eventbus;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
final class BackgroundPoster implements Runnable {
    private final PendingPostQueue a = new PendingPostQueue();
    private final EventBus b;
    private volatile boolean c;

    BackgroundPoster(EventBus eventBus) {
        this.b = eventBus;
    }

    public void a(Subscription subscription, Object obj) {
        PendingPost pendingPostA = PendingPost.a(subscription, obj);
        synchronized (this) {
            this.a.a(pendingPostA);
            if (!this.c) {
                this.c = true;
                this.b.e().execute(this);
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        PendingPost pendingPostA;
        while (true) {
            try {
                pendingPostA = this.a.a(1000);
            } catch (InterruptedException e) {
                Log.w("Event", Thread.currentThread().getName() + " was interruppted", e);
                return;
            } finally {
                this.c = false;
            }
            if (pendingPostA == null) {
                synchronized (this) {
                    pendingPostA = this.a.a();
                    if (pendingPostA == null) {
                        this.c = false;
                        return;
                    }
                    Log.w("Event", Thread.currentThread().getName() + " was interruppted", e);
                    return;
                }
            }
            this.b.a(pendingPostA);
        }
    }
}
