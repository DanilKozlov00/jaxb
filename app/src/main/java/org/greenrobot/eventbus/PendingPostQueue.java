package org.greenrobot.eventbus;

/* JADX INFO: loaded from: classes.dex */
final class PendingPostQueue {
    private PendingPost a;
    private PendingPost b;

    PendingPostQueue() {
    }

    synchronized void a(PendingPost pendingPost) {
        if (pendingPost == null) {
            throw new NullPointerException("null cannot be enqueued");
        }
        if (this.b != null) {
            this.b.c = pendingPost;
            this.b = pendingPost;
        } else if (this.a == null) {
            this.b = pendingPost;
            this.a = pendingPost;
        } else {
            throw new IllegalStateException("Head present, but no tail");
        }
        notifyAll();
    }

    synchronized PendingPost a() {
        PendingPost pendingPost;
        pendingPost = this.a;
        if (this.a != null) {
            this.a = this.a.c;
            if (this.a == null) {
                this.b = null;
            }
        }
        return pendingPost;
    }

    synchronized PendingPost a(int i) throws InterruptedException {
        if (this.a == null) {
            wait(i);
        }
        return a();
    }
}
