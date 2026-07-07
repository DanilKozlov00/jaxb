package io.reactivex.android.plugins;

import io.reactivex.Scheduler;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class RxAndroidPlugins {
    private static volatile Function<Callable<Scheduler>, Scheduler> a;
    private static volatile Function<Scheduler, Scheduler> b;

    public static void a(Function<Callable<Scheduler>, Scheduler> function) {
        a = function;
    }

    public static Scheduler a(Callable<Scheduler> callable) {
        if (callable == null) {
            throw new NullPointerException("scheduler == null");
        }
        Function<Callable<Scheduler>, Scheduler> function = a;
        return function == null ? b(callable) : a(function, callable);
    }

    public static void b(Function<Scheduler, Scheduler> function) {
        b = function;
    }

    public static Scheduler a(Scheduler scheduler) {
        if (scheduler == null) {
            throw new NullPointerException("scheduler == null");
        }
        Function<Scheduler, Scheduler> function = b;
        return function == null ? scheduler : (Scheduler) a((Function<Scheduler, R>) function, scheduler);
    }

    public static Function<Callable<Scheduler>, Scheduler> a() {
        return a;
    }

    public static Function<Scheduler, Scheduler> b() {
        return b;
    }

    public static void c() {
        a((Function<Callable<Scheduler>, Scheduler>) null);
        b((Function<Scheduler, Scheduler>) null);
    }

    static Scheduler b(Callable<Scheduler> callable) {
        try {
            Scheduler schedulerCall = callable.call();
            if (schedulerCall == null) {
                throw new NullPointerException("Scheduler Callable returned null");
            }
            return schedulerCall;
        } catch (Throwable th) {
            throw Exceptions.a(th);
        }
    }

    static Scheduler a(Function<Callable<Scheduler>, Scheduler> function, Callable<Scheduler> callable) {
        Scheduler scheduler = (Scheduler) a((Function<Callable<Scheduler>, R>) function, callable);
        if (scheduler == null) {
            throw new NullPointerException("Scheduler Callable returned null");
        }
        return scheduler;
    }

    static <T, R> R a(Function<T, R> function, T t) {
        try {
            return function.apply(t);
        } catch (Throwable th) {
            throw Exceptions.a(th);
        }
    }

    private RxAndroidPlugins() {
        throw new AssertionError("No instances.");
    }
}
