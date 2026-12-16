package com.bytedance.android.live.core.rxutils.autodispose;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.observers.DisposableCompletableObserver;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: AutoDisposingSubscriberImpl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
final class r<T> extends AtomicInteger implements com.bytedance.android.live.core.rxutils.autodispose.c.d<T> {

    /* renamed from: a, reason: collision with root package name */
    final AtomicReference<org.a.d> f3462a;

    /* renamed from: b, reason: collision with root package name */
    final AtomicReference<Disposable> f3463b;

    /* renamed from: c, reason: collision with root package name */
    private final b f3464c;
    private final AtomicReference<org.a.d> d;
    private final AtomicLong e;
    private final CompletableSource f;
    private final org.a.c<? super T> g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public r(CompletableSource completableSource, org.a.c<? super T> cVar) {
        CompletableSource completableSource2 = (CompletableSource) ZeusTransformUtils.wrapperContextForParams(completableSource, CompletableSource.class, "com.byted.broadcast.lite");
        org.a.c<? super T> cVar2 = (org.a.c) ZeusTransformUtils.wrapperContextForParams(cVar, org.a.c.class, "com.byted.broadcast.lite");
        this.f3462a = new AtomicReference<>();
        this.f3463b = new AtomicReference<>();
        this.f3464c = new b();
        this.d = new AtomicReference<>();
        this.e = new AtomicLong();
        this.f = completableSource2;
        this.g = cVar2;
    }

    public void onSubscribe(org.a.d dVar) {
        org.a.d dVar2 = (org.a.d) ZeusTransformUtils.wrapperContextForParams(dVar, org.a.d.class, "com.byted.broadcast.lite");
        DisposableCompletableObserver disposableCompletableObserver = new DisposableCompletableObserver() { // from class: com.bytedance.android.live.core.rxutils.autodispose.r.1
            public void onError(Throwable th) {
                r.this.f3463b.lazySet(c.DISPOSED);
                r.this.onError(th);
            }

            public void onComplete() {
                r.this.f3463b.lazySet(c.DISPOSED);
                s.a(r.this.f3462a);
            }
        };
        if (g.a(this.f3463b, (Disposable) disposableCompletableObserver, getClass())) {
            this.g.onSubscribe(this);
            this.f.subscribe(disposableCompletableObserver);
            if (g.a(this.f3462a, dVar2, getClass())) {
                s.a(this.d, this.e, dVar2);
            }
        }
    }

    public void request(long j) {
        s.a(this.d, this.e, j);
    }

    public void cancel() {
        c.a(this.f3463b);
        s.a(this.f3462a);
    }

    public boolean isDisposed() {
        return this.f3462a.get() == s.CANCELLED;
    }

    public void dispose() {
        cancel();
    }

    public void onNext(T t) {
        if (isDisposed() || !w.a(this.g, t, this, this.f3464c)) {
            return;
        }
        this.f3462a.lazySet(s.CANCELLED);
        c.a(this.f3463b);
    }

    public void onError(Throwable th) {
        if (isDisposed()) {
            return;
        }
        this.f3462a.lazySet(s.CANCELLED);
        c.a(this.f3463b);
        w.a((org.a.c<?>) this.g, th, (AtomicInteger) this, this.f3464c);
    }

    public void onComplete() {
        if (isDisposed()) {
            return;
        }
        this.f3462a.lazySet(s.CANCELLED);
        c.a(this.f3463b);
        w.a(this.g, this, this.f3464c);
    }
}
