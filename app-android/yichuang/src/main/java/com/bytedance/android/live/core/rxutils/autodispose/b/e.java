package com.bytedance.android.live.core.rxutils.autodispose.b;

import com.bytedance.android.live.core.rxutils.autodispose.l;
import com.bytedance.android.live.core.rxutils.autodispose.z;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Completable;
import io.reactivex.CompletableSource;
import io.reactivex.Observable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Predicate;
import java.util.Comparator;

/* compiled from: LifecycleScopes.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    private static final Comparator<Comparable<Object>> f3423a = new Comparator() { // from class: com.bytedance.android.live.core.rxutils.autodispose.b.-$$Lambda$G_fAz6EQL9-I11aIHB8VCNnlyvA
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ((Comparable) obj).compareTo((Comparable) obj2);
        }
    };

    public static <E> CompletableSource a(d<E> dVar) throws z {
        return a((d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite"), true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <E> CompletableSource a(d<E> dVar, boolean z) throws z {
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        Object d = dVar2.d();
        a b2 = dVar2.b();
        if (d == null) {
            throw new c();
        }
        try {
            return a((Observable<Object>) dVar2.a(), b2.apply(d));
        } catch (Exception e) {
            if (z && ZeusTransformUtils.instanceOf(e, b.class)) {
                Consumer<? super z> b3 = l.b();
                if (b3 != null) {
                    try {
                        b3.accept((b) ZeusTransformUtils.preCheckCast(e, b.class, "com.byted.broadcast.lite"));
                        return Completable.complete();
                    } catch (Exception e2) {
                        return Completable.error(e2);
                    }
                }
                throw e;
            }
            return Completable.error(e);
        }
    }

    public static <E> CompletableSource a(Observable<E> observable, E e) {
        return a(observable, e, ZeusTransformUtils.instanceOf(e, Comparable.class) ? f3423a : null);
    }

    public static <E> CompletableSource a(Observable<E> observable, final E e, Comparator<E> comparator) {
        Predicate predicate;
        final Comparator comparator2 = (Comparator) ZeusTransformUtils.wrapperContextForParams(comparator, Comparator.class, "com.byted.broadcast.lite");
        if (comparator2 != null) {
            predicate = new Predicate() { // from class: com.bytedance.android.live.core.rxutils.autodispose.b.-$$Lambda$e$L_droGx9fmbeQe2WBlTOk3zvr4E
                public final boolean test(Object obj) {
                    boolean a2;
                    a2 = e.a(comparator2, e, obj);
                    return a2;
                }
            };
        } else {
            predicate = new Predicate() { // from class: com.bytedance.android.live.core.rxutils.autodispose.b.-$$Lambda$e$-QbljxcHoxVyp4U19k-ebQ6tg2U
                public final boolean test(Object obj) {
                    boolean a2;
                    a2 = e.a(e, obj);
                    return a2;
                }
            };
        }
        return observable.skip(1L).takeUntil(predicate).ignoreElements();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean a(Comparator comparator, Object obj, Object obj2) throws Exception {
        return ((Comparator) ZeusTransformUtils.wrapperContextForParams(comparator, Comparator.class, "com.byted.broadcast.lite")).compare(obj2, obj) >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean a(Object obj, Object obj2) throws Exception {
        return obj2.equals(obj);
    }
}
