package com.bytedance.android.live.core.rxutils.autodispose;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.ProtocolViolationException;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: AutoDisposeEndConsumerHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
final class g {
    public static boolean a(AtomicReference<Disposable> atomicReference, Disposable disposable, Class<?> cls) {
        Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
        n.a(disposable2, "next is null");
        if (atomicReference.compareAndSet(null, disposable2)) {
            return true;
        }
        disposable2.dispose();
        if (atomicReference.get() == c.DISPOSED) {
            return false;
        }
        a(cls);
        return false;
    }

    public static boolean a(AtomicReference<org.a.d> atomicReference, org.a.d dVar, Class<?> cls) {
        org.a.d dVar2 = (org.a.d) ZeusTransformUtils.wrapperContextForParams(dVar, org.a.d.class, "com.byted.broadcast.lite");
        n.a(dVar2, "next is null");
        if (atomicReference.compareAndSet(null, dVar2)) {
            return true;
        }
        dVar2.cancel();
        if (atomicReference.get() == s.CANCELLED) {
            return false;
        }
        a(cls);
        return false;
    }

    public static String a(String str) {
        return "It is not allowed to subscribe with a(n) " + str + " multiple times. Please create a fresh instance of " + str + " and subscribe that to the target source instead.";
    }

    public static void a(Class<?> cls) {
        RxJavaPlugins.onError(new ProtocolViolationException(a(cls.getName())));
    }
}
