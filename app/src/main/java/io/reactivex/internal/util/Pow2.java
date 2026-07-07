package io.reactivex.internal.util;

/* JADX INFO: loaded from: classes.dex */
public final class Pow2 {
    private Pow2() {
        throw new IllegalStateException("No instances!");
    }

    public static int a(int i) {
        return 1 << (32 - Integer.numberOfLeadingZeros(i - 1));
    }

    public static boolean b(int i) {
        return ((i + (-1)) & i) == 0;
    }
}
