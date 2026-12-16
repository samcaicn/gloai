package com.bytedance.android.live.core.rxutils.autodispose;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observer;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: HalfSerializer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
final class w {
    public static <T> boolean a(org.a.c<? super T> cVar, T t, AtomicInteger atomicInteger, b bVar) {
        org.a.c cVar2 = (org.a.c) ZeusTransformUtils.wrapperContextForParams(cVar, org.a.c.class, "com.byted.broadcast.lite");
        if (atomicInteger.get() == 0 && atomicInteger.compareAndSet(0, 1)) {
            cVar2.onNext(t);
            if (atomicInteger.decrementAndGet() != 0) {
                Throwable a2 = bVar.a();
                if (a2 != null) {
                    cVar2.onError(a2);
                } else {
                    cVar2.onComplete();
                }
                return true;
            }
        }
        return false;
    }

    public static void a(org.a.c<?> cVar, Throwable th, AtomicInteger atomicInteger, b bVar) {
        org.a.c cVar2 = (org.a.c) ZeusTransformUtils.wrapperContextForParams(cVar, org.a.c.class, "com.byted.broadcast.lite");
        if (bVar.a(th)) {
            if (atomicInteger.getAndIncrement() == 0) {
                cVar2.onError(bVar.a());
                return;
            }
            return;
        }
        RxJavaPlugins.onError(th);
    }

    public static void a(org.a.c<?> cVar, AtomicInteger atomicInteger, b bVar) {
        org.a.c cVar2 = (org.a.c) ZeusTransformUtils.wrapperContextForParams(cVar, org.a.c.class, "com.byted.broadcast.lite");
        if (atomicInteger.getAndIncrement() == 0) {
            Throwable a2 = bVar.a();
            if (a2 != null) {
                cVar2.onError(a2);
            } else {
                cVar2.onComplete();
            }
        }
    }

    public static <T> boolean a(Observer<? super T> observer, T t, AtomicInteger atomicInteger, b bVar) {
        Observer observer2 = (Observer) ZeusTransformUtils.wrapperContextForParams(observer, Observer.class, "com.byted.broadcast.lite");
        if (atomicInteger.get() == 0 && atomicInteger.compareAndSet(0, 1)) {
            observer2.onNext(t);
            if (atomicInteger.decrementAndGet() != 0) {
                Throwable a2 = bVar.a();
                if (a2 != null) {
                    observer2.onError(a2);
                } else {
                    observer2.onComplete();
                }
                return true;
            }
        }
        return false;
    }

    public static void a(Observer<?> observer, Throwable th, AtomicInteger atomicInteger, b bVar) {
        Observer observer2 = (Observer) ZeusTransformUtils.wrapperContextForParams(observer, Observer.class, "com.byted.broadcast.lite");
        if (bVar.a(th)) {
            if (atomicInteger.getAndIncrement() == 0) {
                observer2.onError(bVar.a());
                return;
            }
            return;
        }
        RxJavaPlugins.onError(th);
    }

    public static void a(Observer<?> observer, AtomicInteger atomicInteger, b bVar) {
        Observer observer2 = (Observer) ZeusTransformUtils.wrapperContextForParams(observer, Observer.class, "com.byted.broadcast.lite");
        if (atomicInteger.getAndIncrement() == 0) {
            Throwable a2 = bVar.a();
            if (a2 != null) {
                observer2.onError(a2);
            } else {
                observer2.onComplete();
            }
        }
    }
}
