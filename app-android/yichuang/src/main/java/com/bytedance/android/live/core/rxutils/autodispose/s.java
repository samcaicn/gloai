package com.bytedance.android.live.core.rxutils.autodispose;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: AutoSubscriptionHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
enum s implements org.a.d {
    CANCELLED;

    public void cancel() {
    }

    public void request(long j) {
    }

    public static s valueOf(String str) {
        return (s) ZeusTransformUtils.preCheckCast(Enum.valueOf(s.class, str), s.class, "com.byted.broadcast.lite");
    }

    static void a() {
        RxJavaPlugins.onError(new IllegalStateException("Subscription already set!"));
    }

    static boolean a(long j) {
        if (j > 0) {
            return true;
        }
        RxJavaPlugins.onError(new IllegalArgumentException("n > 0 required but it was " + j));
        return false;
    }

    static boolean a(AtomicReference<org.a.d> atomicReference, org.a.d dVar) {
        org.a.d dVar2 = (org.a.d) ZeusTransformUtils.wrapperContextForParams(dVar, org.a.d.class, "com.byted.broadcast.lite");
        n.a(dVar2, "s is null");
        if (atomicReference.compareAndSet(null, dVar2)) {
            return true;
        }
        dVar2.cancel();
        if (atomicReference.get() == CANCELLED) {
            return false;
        }
        a();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean a(AtomicReference<org.a.d> atomicReference) {
        org.a.d dVar;
        org.a.d dVar2 = (org.a.d) ZeusTransformUtils.preCheckCast(atomicReference.get(), org.a.d.class, "com.byted.broadcast.lite");
        s sVar = CANCELLED;
        if (dVar2 == sVar || (dVar = (org.a.d) ZeusTransformUtils.preCheckCast(atomicReference.getAndSet(sVar), org.a.d.class, "com.byted.broadcast.lite")) == sVar) {
            return false;
        }
        if (dVar == null) {
            return true;
        }
        dVar.cancel();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean a(AtomicReference<org.a.d> atomicReference, AtomicLong atomicLong, org.a.d dVar) {
        org.a.d dVar2 = (org.a.d) ZeusTransformUtils.wrapperContextForParams(dVar, org.a.d.class, "com.byted.broadcast.lite");
        if (!a(atomicReference, dVar2)) {
            return false;
        }
        long andSet = atomicLong.getAndSet(0L);
        if (andSet == 0) {
            return true;
        }
        dVar2.request(andSet);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(AtomicReference<org.a.d> atomicReference, AtomicLong atomicLong, long j) {
        org.a.d dVar = (org.a.d) ZeusTransformUtils.preCheckCast(atomicReference.get(), org.a.d.class, "com.byted.broadcast.lite");
        if (dVar != null) {
            dVar.request(j);
            return;
        }
        if (a(j)) {
            e.a(atomicLong, j);
            org.a.d dVar2 = (org.a.d) ZeusTransformUtils.preCheckCast(atomicReference.get(), org.a.d.class, "com.byted.broadcast.lite");
            if (dVar2 != null) {
                long andSet = atomicLong.getAndSet(0L);
                if (andSet != 0) {
                    dVar2.request(andSet);
                }
            }
        }
    }
}
