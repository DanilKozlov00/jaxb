package retrofit2.adapter.rxjava2;

import io.reactivex.BackpressureStrategy;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.plugins.RxJavaPlugins;
import java.lang.reflect.Type;
import javax.annotation.Nullable;
import retrofit2.Call;
import retrofit2.CallAdapter;

/* JADX INFO: loaded from: classes.dex */
final class RxJava2CallAdapter<R> implements CallAdapter<R, Object> {
    private final boolean isAsync;
    private final boolean isBody;
    private final boolean isCompletable;
    private final boolean isFlowable;
    private final boolean isMaybe;
    private final boolean isResult;
    private final boolean isSingle;
    private final Type responseType;

    @Nullable
    private final Scheduler scheduler;

    RxJava2CallAdapter(Type type, @Nullable Scheduler scheduler, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        this.responseType = type;
        this.scheduler = scheduler;
        this.isAsync = z;
        this.isResult = z2;
        this.isBody = z3;
        this.isFlowable = z4;
        this.isSingle = z5;
        this.isMaybe = z6;
        this.isCompletable = z7;
    }

    @Override // retrofit2.CallAdapter
    public Type responseType() {
        return this.responseType;
    }

    @Override // retrofit2.CallAdapter
    public Object adapt(Call<R> call) {
        Observable callExecuteObservable;
        if (this.isAsync) {
            callExecuteObservable = new CallEnqueueObservable(call);
        } else {
            callExecuteObservable = new CallExecuteObservable(call);
        }
        if (this.isResult) {
            callExecuteObservable = new ResultObservable(callExecuteObservable);
        } else if (this.isBody) {
            callExecuteObservable = new BodyObservable(callExecuteObservable);
        }
        if (this.scheduler != null) {
            callExecuteObservable = callExecuteObservable.subscribeOn(this.scheduler);
        }
        if (this.isFlowable) {
            return callExecuteObservable.toFlowable(BackpressureStrategy.LATEST);
        }
        if (this.isSingle) {
            return callExecuteObservable.singleOrError();
        }
        if (this.isMaybe) {
            return callExecuteObservable.singleElement();
        }
        if (this.isCompletable) {
            return callExecuteObservable.ignoreElements();
        }
        return RxJavaPlugins.a(callExecuteObservable);
    }
}
