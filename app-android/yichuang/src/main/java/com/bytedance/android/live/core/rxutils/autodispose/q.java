package com.bytedance.android.live.core.rxutils.autodispose;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.CompletableSource;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.observers.DisposableCompletableObserver;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: AutoDisposingSingleObserverImpl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
final class q<T> implements com.bytedance.android.live.core.rxutils.autodispose.c.c<T> {

    /* renamed from: a, reason: collision with root package name */
    final AtomicReference<Disposable> f3458a;

    /* renamed from: b, reason: collision with root package name */
    final AtomicReference<Disposable> f3459b;

    /* renamed from: c, reason: collision with root package name */
    private final CompletableSource f3460c;
    private final SingleObserver<? super T> d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public q(CompletableSource completableSource, SingleObserver<? super T> singleObserver) {
        CompletableSource completableSource2 = (CompletableSource) ZeusTransformUtils.wrapperContextForParams(completableSource, CompletableSource.class, "com.byted.broadcast.lite");
        SingleObserver<? super T> singleObserver2 = (SingleObserver) ZeusTransformUtils.wrapperContextForParams(singleObserver, SingleObserver.class, "com.byted.broadcast.lite");
        this.f3458a = new AtomicReference<>();
        this.f3459b = new AtomicReference<>();
        this.f3460c = completableSource2;
        this.d = singleObserver2;
    }

    public void onSubscribe(Disposable disposable) {
        Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
        DisposableCompletableObserver disposableCompletableObserver = new DisposableCompletableObserver() { // from class: com.bytedance.android.live.core.rxutils.autodispose.q.1
            public void onError(Throwable th) {
                q.this.f3459b.lazySet(c.DISPOSED);
                q.this.onError(th);
            }

            public void onComplete() {
                q.this.f3459b.lazySet(c.DISPOSED);
                c.a(q.this.f3458a);
            }
        };
        if (g.a(this.f3459b, (Disposable) disposableCompletableObserver, getClass())) {
            this.d.onSubscribe(this);
            this.f3460c.subscribe(disposableCompletableObserver);
            g.a(this.f3458a, disposable2, getClass());
        }
    }

    public boolean isDisposed() {
        return this.f3458a.get() == c.DISPOSED;
    }

    public void dispose() {
        c.a(this.f3459b);
        c.a(this.f3458a);
    }

    public void onSuccess(T t) {
        if (isDisposed()) {
            return;
        }
        this.f3458a.lazySet(c.DISPOSED);
        c.a(this.f3459b);
        this.d.onSuccess(t);
    }

    public void onError(Throwable th) {
        if (isDisposed()) {
            return;
        }
        this.f3458a.lazySet(c.DISPOSED);
        c.a(this.f3459b);
        this.d.onError(th);
    }
}
