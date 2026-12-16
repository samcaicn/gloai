package com.bytedance.android.live.core.rxutils;

import io.reactivex.functions.BiFunction;
import kotlin.Metadata;
import kotlin.t;

/* compiled from: RxUtil.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022 \u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u00040\u0003B\u0005¢\u0006\u0002\u0010\u0005J)\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00042\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\b\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"Lcom/bytedance/android/live/core/rxutils/PairZipper;", "T1", "T2", "Lio/reactivex/functions/BiFunction;", "Lkotlin/Pair;", "()V", "apply", "t1", "t2", "(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;", "liveutility_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.core.rxutils.i, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class PairZipper<T1, T2> implements BiFunction<T1, T2, kotlin.n<? extends T1, ? extends T2>> {
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public kotlin.n<T1, T2> apply(T1 t1, T2 t2) {
        return t.a(t1, t2);
    }
}
