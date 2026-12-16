package com.bytedance.android.live.core.rxutils;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Completable;
import io.reactivex.CompletableSource;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.annotations.SchedulerSupport;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;
import kotlin.Metadata;

/* compiled from: RxCompat.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¨\u0006\b"}, d2 = {"Lcom/bytedance/android/live/core/rxutils/CompletableCompat;", "", "()V", "merge", "Lio/reactivex/Completable;", "sources", "", "Lio/reactivex/CompletableSource;", "liveutility_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.core.rxutils.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CompletableCompat {

    /* renamed from: a, reason: collision with root package name */
    public static final CompletableCompat f3476a = new CompletableCompat();

    private CompletableCompat() {
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Completable a(Iterable<? extends CompletableSource> iterable) {
        Iterable iterable2 = (Iterable) ZeusTransformUtils.wrapperContextForParams(iterable, Iterable.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(iterable2, "sources");
        ObjectHelper.requireNonNull(iterable2, "sources is null");
        Completable onAssembly = RxJavaPlugins.onAssembly((Completable) ZeusTransformUtils.preCheckCast(new d(iterable2), Completable.class, "com.byted.broadcast.lite"));
        kotlin.jvm.internal.l.b(onAssembly, "RxJavaPlugins.onAssembly…leMergeIterable(sources))");
        return onAssembly;
    }
}
