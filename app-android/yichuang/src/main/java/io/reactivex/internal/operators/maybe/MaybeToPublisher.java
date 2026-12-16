package io.reactivex.internal.operators.maybe;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.MaybeSource;
import io.reactivex.functions.Function;
import org.a.b;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public enum MaybeToPublisher implements Function<MaybeSource<Object>, b<Object>> {
    INSTANCE;

    public static MaybeToPublisher valueOf(String str) {
        return (MaybeToPublisher) ZeusTransformUtils.preCheckCast(Enum.valueOf(MaybeToPublisher.class, str), MaybeToPublisher.class, "com.byted.broadcast.lite");
    }

    @Override // io.reactivex.functions.Function
    public /* synthetic */ b<Object> apply(MaybeSource<Object> maybeSource) throws Exception {
        return apply2((MaybeSource<Object>) ZeusTransformUtils.preCheckCast(maybeSource, MaybeSource.class, "com.byted.broadcast.lite"));
    }

    public static <T> Function<MaybeSource<T>, b<T>> instance() {
        return INSTANCE;
    }

    /* renamed from: apply, reason: avoid collision after fix types in other method */
    public b<Object> apply2(MaybeSource<Object> maybeSource) throws Exception {
        return new MaybeToFlowable((MaybeSource) ZeusTransformUtils.wrapperContextForParams(maybeSource, MaybeSource.class, "com.byted.broadcast.lite"));
    }
}
