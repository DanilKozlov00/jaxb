package io.reactivex.internal.fuseable;

/* JADX INFO: loaded from: classes.dex */
public interface QueueFuseable<T> extends SimpleQueue<T> {
    public static final int a = 0;
    public static final int b = 1;
    public static final int c = 2;
    public static final int d = 3;
    public static final int e = 4;

    int requestFusion(int i);
}
