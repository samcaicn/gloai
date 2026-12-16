package io.reactivex.parallel;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.BiFunction;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public enum ParallelFailureHandling implements BiFunction<Long, Throwable, ParallelFailureHandling> {
    STOP,
    ERROR,
    SKIP,
    RETRY;

    /* renamed from: apply, reason: avoid collision after fix types in other method */
    public ParallelFailureHandling apply2(Long l, Throwable th) {
        return this;
    }

    public static ParallelFailureHandling valueOf(String str) {
        return (ParallelFailureHandling) ZeusTransformUtils.preCheckCast(Enum.valueOf(ParallelFailureHandling.class, str), ParallelFailureHandling.class, "com.byted.broadcast.lite");
    }

    @Override // io.reactivex.functions.BiFunction
    public /* synthetic */ ParallelFailureHandling apply(Long l, Throwable th) throws Exception {
        return apply2((Long) ZeusTransformUtils.preCheckCast(l, Long.class, "com.byted.broadcast.lite"), (Throwable) ZeusTransformUtils.preCheckCast(th, Throwable.class, "com.byted.broadcast.lite"));
    }
}
