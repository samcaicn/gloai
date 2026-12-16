package com.bytedance.android.live.core.rxutils;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: CompletableMergeIterable.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class d extends Completable {

    /* renamed from: a, reason: collision with root package name */
    final Iterable<? extends CompletableSource> f3477a;

    public d(Iterable<? extends CompletableSource> iterable) {
        this.f3477a = (Iterable) ZeusTransformUtils.wrapperContextForParams(iterable, Iterable.class, "com.byted.broadcast.lite");
    }

    public void subscribeActual(CompletableObserver completableObserver) {
        CompletableObserver completableObserver2 = (CompletableObserver) ZeusTransformUtils.wrapperContextForParams(completableObserver, CompletableObserver.class, "com.byted.broadcast.lite");
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        completableObserver2.onSubscribe(compositeDisposable);
        try {
            Iterator it = (Iterator) ZeusTransformUtils.preCheckCast(ObjectHelper.requireNonNull(this.f3477a.iterator(), "The source iterator returned is null"), Iterator.class, "com.byted.broadcast.lite");
            AtomicInteger atomicInteger = new AtomicInteger(1);
            a aVar = new a(completableObserver2, compositeDisposable, atomicInteger);
            while (!compositeDisposable.isDisposed()) {
                try {
                    if (it.hasNext()) {
                        if (compositeDisposable.isDisposed()) {
                            return;
                        }
                        try {
                            CompletableSource completableSource = (CompletableSource) ZeusTransformUtils.preCheckCast(ObjectHelper.requireNonNull(it.next(), "The iterator returned a null CompletableSource"), CompletableSource.class, "com.byted.broadcast.lite");
                            if (compositeDisposable.isDisposed()) {
                                return;
                            }
                            atomicInteger.getAndIncrement();
                            completableSource.subscribe(aVar);
                        } catch (Throwable th) {
                            Exceptions.throwIfFatal(th);
                            compositeDisposable.dispose();
                            aVar.onError(th);
                            return;
                        }
                    } else {
                        aVar.onComplete();
                        return;
                    }
                } catch (Throwable th2) {
                    Exceptions.throwIfFatal(th2);
                    compositeDisposable.dispose();
                    aVar.onError(th2);
                    return;
                }
            }
        } catch (Throwable th3) {
            Exceptions.throwIfFatal(th3);
            completableObserver2.onError(th3);
        }
    }

    /* compiled from: CompletableMergeIterable.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class a extends AtomicBoolean implements CompletableObserver {

        /* renamed from: a, reason: collision with root package name */
        final CompositeDisposable f3478a;

        /* renamed from: b, reason: collision with root package name */
        final CompletableObserver f3479b;

        /* renamed from: c, reason: collision with root package name */
        final AtomicInteger f3480c;

        a(CompletableObserver completableObserver, CompositeDisposable compositeDisposable, AtomicInteger atomicInteger) {
            this.f3479b = (CompletableObserver) ZeusTransformUtils.wrapperContextForParams(completableObserver, CompletableObserver.class, "com.byted.broadcast.lite");
            this.f3478a = compositeDisposable;
            this.f3480c = atomicInteger;
        }

        public void onSubscribe(Disposable disposable) {
            this.f3478a.add((Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite"));
        }

        public void onError(Throwable th) {
            this.f3478a.dispose();
            if (compareAndSet(false, true)) {
                this.f3479b.onError(th);
            } else {
                RxJavaPlugins.onError(th);
            }
        }

        public void onComplete() {
            if (this.f3480c.decrementAndGet() == 0 && compareAndSet(false, true)) {
                this.f3479b.onComplete();
            }
        }
    }
}
