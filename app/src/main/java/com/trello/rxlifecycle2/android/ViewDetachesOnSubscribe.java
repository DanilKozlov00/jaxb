package com.trello.rxlifecycle2.android;

import android.view.View;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.MainThreadDisposable;
import io.reactivex.disposables.Disposable;

/* JADX INFO: loaded from: classes.dex */
final class ViewDetachesOnSubscribe implements ObservableOnSubscribe<Object> {
    static final Object a = new Object();
    final View b;

    public ViewDetachesOnSubscribe(View view) {
        this.b = view;
    }

    @Override // io.reactivex.ObservableOnSubscribe
    public void a(ObservableEmitter<Object> observableEmitter) throws Exception {
        MainThreadDisposable.b();
        EmitterListener emitterListener = new EmitterListener(observableEmitter);
        observableEmitter.a((Disposable) emitterListener);
        this.b.addOnAttachStateChangeListener(emitterListener);
    }

    class EmitterListener extends MainThreadDisposable implements View.OnAttachStateChangeListener {
        final ObservableEmitter<Object> a;

        public EmitterListener(ObservableEmitter<Object> observableEmitter) {
            this.a = observableEmitter;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            this.a.a(ViewDetachesOnSubscribe.a);
        }

        @Override // io.reactivex.android.MainThreadDisposable
        protected void a() {
            ViewDetachesOnSubscribe.this.b.removeOnAttachStateChangeListener(this);
        }
    }
}
