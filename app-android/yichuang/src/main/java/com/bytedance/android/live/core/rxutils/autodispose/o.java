package com.bytedance.android.live.core.rxutils.autodispose;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.CompletableSource;
import io.reactivex.MaybeObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.observers.DisposableCompletableObserver;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: AutoDisposingMaybeObserverImpl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
final class o<T> implements com.bytedance.android.live.core.rxutils.autodispose.c.a<T> {

    /* renamed from: a, reason: collision with root package name */
    final AtomicReference<Disposable> f3450a;

    /* renamed from: b, reason: collision with root package name */
    final AtomicReference<Disposable> f3451b;

    /* renamed from: c, reason: collision with root package name */
    private final CompletableSource f3452c;
    private final MaybeObserver<? super T> d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public o(CompletableSource completableSource, MaybeObserver<? super T> maybeObserver) {
        CompletableSource completableSource2 = (CompletableSource) ZeusTransformUtils.wrapperContextForParams(completableSource, CompletableSource.class, "com.byted.broadcast.lite");
        MaybeObserver<? super T> maybeObserver2 = (MaybeObserver) ZeusTransformUtils.wrapperContextForParams(maybeObserver, MaybeObserver.class, "com.byted.broadcast.lite");
        this.f3450a = new AtomicReference<>();
        this.f3451b = new AtomicReference<>();
        this.f3452c = completableSource2;
        this.d = maybeObserver2;
    }

    public void onSubscribe(Disposable disposable) {
        Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
        DisposableCompletableObserver disposableCompletableObserver = new DisposableCompletableObserver() { // from class: com.bytedance.android.live.core.rxutils.autodispose.o.1
            public void onError(Throwable th) {
                o.this.f3451b.lazySet(c.DISPOSED);
                o.this.onError(th);
            }

            public void onComplete() {
                o.this.f3451b.lazySet(c.DISPOSED);
                c.a(o.this.f3450a);
            }
        };
        if (g.a(this.f3451b, (Disposable) disposableCompletableObserver, getClass())) {
            this.d.onSubscribe(this);
            this.f3452c.subscribe(disposableCompletableObserver);
            g.a(this.f3450a, disposable2, getClass());
        }
    }

    public boolean isDisposed() {
        return this.f3450a.get() == c.DISPOSED;
    }

    public void dispose() {
        c.a(this.f3451b);
        c.a(this.f3450a);
    }

    public void onSuccess(T t) {
        if (isDisposed()) {
            return;
        }
        this.f3450a.lazySet(c.DISPOSED);
        c.a(this.f3451b);
        this.d.onSuccess(t);
    }

    public void onError(Throwable th) {
        if (isDisposed()) {
            return;
        }
        this.f3450a.lazySet(c.DISPOSED);
        c.a(this.f3451b);
        this.d.onError(th);
    }

    public void onComplete() {
        if (isDisposed()) {
            return;
        }
        this.f3450a.lazySet(c.DISPOSED);
        c.a(this.f3451b);
        this.d.onComplete();
    }
}
