package com.bytedance.android.live.core.rxutils.autodispose;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.CompletableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.observers.DisposableCompletableObserver;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: AutoDisposingObserverImpl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
final class p<T> extends AtomicInteger implements com.bytedance.android.live.core.rxutils.autodispose.c.b<T> {

    /* renamed from: a, reason: collision with root package name */
    final AtomicReference<Disposable> f3454a;

    /* renamed from: b, reason: collision with root package name */
    final AtomicReference<Disposable> f3455b;

    /* renamed from: c, reason: collision with root package name */
    private final b f3456c;
    private final CompletableSource d;
    private final Observer<? super T> e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public p(CompletableSource completableSource, Observer<? super T> observer) {
        CompletableSource completableSource2 = (CompletableSource) ZeusTransformUtils.wrapperContextForParams(completableSource, CompletableSource.class, "com.byted.broadcast.lite");
        Observer<? super T> observer2 = (Observer) ZeusTransformUtils.wrapperContextForParams(observer, Observer.class, "com.byted.broadcast.lite");
        this.f3454a = new AtomicReference<>();
        this.f3455b = new AtomicReference<>();
        this.f3456c = new b();
        this.d = completableSource2;
        this.e = observer2;
    }

    public void onSubscribe(Disposable disposable) {
        Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
        DisposableCompletableObserver disposableCompletableObserver = new DisposableCompletableObserver() { // from class: com.bytedance.android.live.core.rxutils.autodispose.p.1
            public void onError(Throwable th) {
                p.this.f3455b.lazySet(c.DISPOSED);
                p.this.onError(th);
            }

            public void onComplete() {
                p.this.f3455b.lazySet(c.DISPOSED);
                c.a(p.this.f3454a);
            }
        };
        if (g.a(this.f3455b, (Disposable) disposableCompletableObserver, getClass())) {
            this.e.onSubscribe(this);
            this.d.subscribe(disposableCompletableObserver);
            g.a(this.f3454a, disposable2, getClass());
        }
    }

    public boolean isDisposed() {
        return this.f3454a.get() == c.DISPOSED;
    }

    public void dispose() {
        c.a(this.f3455b);
        c.a(this.f3454a);
    }

    public void onNext(T t) {
        if (isDisposed() || !w.a(this.e, t, this, this.f3456c)) {
            return;
        }
        this.f3454a.lazySet(c.DISPOSED);
        c.a(this.f3455b);
    }

    public void onError(Throwable th) {
        if (isDisposed()) {
            return;
        }
        this.f3454a.lazySet(c.DISPOSED);
        c.a(this.f3455b);
        w.a((Observer<?>) this.e, th, (AtomicInteger) this, this.f3456c);
    }

    public void onComplete() {
        if (isDisposed()) {
            return;
        }
        this.f3454a.lazySet(c.DISPOSED);
        c.a(this.f3455b);
        w.a(this.e, this, this.f3456c);
    }
}
