package com.trello.rxlifecycle2.internal;

/* JADX INFO: loaded from: classes.dex */
public final class Preconditions {
    public static <T> T a(T t, String str) {
        if (t == null) {
            throw new NullPointerException(str);
        }
        return t;
    }

    private Preconditions() {
        throw new AssertionError("No instances.");
    }
}
