package io.reactivex.internal.subscriptions;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.exceptions.ProtocolViolationException;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.a.d;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public enum SubscriptionHelper implements d {
    CANCELLED;

    @Override // org.a.d
    public void cancel() {
    }

    @Override // org.a.d
    public void request(long j) {
    }

    public static SubscriptionHelper valueOf(String str) {
        return (SubscriptionHelper) ZeusTransformUtils.preCheckCast(Enum.valueOf(SubscriptionHelper.class, str), SubscriptionHelper.class, "com.byted.broadcast.lite");
    }

    public static boolean validate(d dVar, d dVar2) {
        d dVar3 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        d dVar4 = (d) ZeusTransformUtils.wrapperContextForParams(dVar2, d.class, "com.byted.broadcast.lite");
        if (dVar4 == null) {
            RxJavaPlugins.onError(new NullPointerException("next is null"));
            return false;
        }
        if (dVar3 == null) {
            return true;
        }
        dVar4.cancel();
        reportSubscriptionSet();
        return false;
    }

    public static void reportSubscriptionSet() {
        RxJavaPlugins.onError(new ProtocolViolationException("Subscription already set!"));
    }

    public static boolean validate(long j) {
        if (j > 0) {
            return true;
        }
        RxJavaPlugins.onError(new IllegalArgumentException("n > 0 required but it was " + j));
        return false;
    }

    public static void reportMoreProduced(long j) {
        RxJavaPlugins.onError(new ProtocolViolationException("More produced than requested: " + j));
    }

    public static boolean set(AtomicReference<d> atomicReference, d dVar) {
        d dVar2;
        d dVar3 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        do {
            dVar2 = (d) ZeusTransformUtils.preCheckCast(atomicReference.get(), d.class, "com.byted.broadcast.lite");
            if (dVar2 == CANCELLED) {
                if (dVar3 == null) {
                    return false;
                }
                dVar3.cancel();
                return false;
            }
        } while (!atomicReference.compareAndSet(dVar2, dVar3));
        if (dVar2 == null) {
            return true;
        }
        dVar2.cancel();
        return true;
    }

    public static boolean setOnce(AtomicReference<d> atomicReference, d dVar) {
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(dVar2, "s is null");
        if (atomicReference.compareAndSet(null, dVar2)) {
            return true;
        }
        dVar2.cancel();
        if (atomicReference.get() == CANCELLED) {
            return false;
        }
        reportSubscriptionSet();
        return false;
    }

    public static boolean replace(AtomicReference<d> atomicReference, d dVar) {
        d dVar2;
        d dVar3 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        do {
            dVar2 = (d) ZeusTransformUtils.preCheckCast(atomicReference.get(), d.class, "com.byted.broadcast.lite");
            if (dVar2 == CANCELLED) {
                if (dVar3 == null) {
                    return false;
                }
                dVar3.cancel();
                return false;
            }
        } while (!atomicReference.compareAndSet(dVar2, dVar3));
        return true;
    }

    public static boolean cancel(AtomicReference<d> atomicReference) {
        d dVar;
        d dVar2 = (d) ZeusTransformUtils.preCheckCast(atomicReference.get(), d.class, "com.byted.broadcast.lite");
        SubscriptionHelper subscriptionHelper = CANCELLED;
        if (dVar2 == subscriptionHelper || (dVar = (d) ZeusTransformUtils.preCheckCast(atomicReference.getAndSet(subscriptionHelper), d.class, "com.byted.broadcast.lite")) == subscriptionHelper) {
            return false;
        }
        if (dVar == null) {
            return true;
        }
        dVar.cancel();
        return true;
    }

    public static boolean deferredSetOnce(AtomicReference<d> atomicReference, AtomicLong atomicLong, d dVar) {
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        if (!setOnce(atomicReference, dVar2)) {
            return false;
        }
        long andSet = atomicLong.getAndSet(0L);
        if (andSet == 0) {
            return true;
        }
        dVar2.request(andSet);
        return true;
    }

    public static void deferredRequest(AtomicReference<d> atomicReference, AtomicLong atomicLong, long j) {
        d dVar = (d) ZeusTransformUtils.preCheckCast(atomicReference.get(), d.class, "com.byted.broadcast.lite");
        if (dVar != null) {
            dVar.request(j);
            return;
        }
        if (validate(j)) {
            BackpressureHelper.add(atomicLong, j);
            d dVar2 = (d) ZeusTransformUtils.preCheckCast(atomicReference.get(), d.class, "com.byted.broadcast.lite");
            if (dVar2 != null) {
                long andSet = atomicLong.getAndSet(0L);
                if (andSet != 0) {
                    dVar2.request(andSet);
                }
            }
        }
    }

    public static boolean setOnce(AtomicReference<d> atomicReference, d dVar, long j) {
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        if (!setOnce(atomicReference, dVar2)) {
            return false;
        }
        dVar2.request(j);
        return true;
    }
}
