package dagger.internal;

import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class ProviderOfLazy<T> implements javax.inject.a<dagger.a<T>> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final javax.inject.a<T> provider;

    private ProviderOfLazy(javax.inject.a<T> aVar) {
        this.provider = (javax.inject.a) ZeusTransformUtils.wrapperContextForParams(aVar, javax.inject.a.class, "com.byted.broadcast.lite");
    }

    @Override // javax.inject.a
    public dagger.a<T> get() {
        return DoubleCheck.lazy(this.provider);
    }

    public static <T> javax.inject.a<dagger.a<T>> create(javax.inject.a<T> aVar) {
        return new ProviderOfLazy((javax.inject.a) ZeusTransformUtils.preCheckCast(d.a((javax.inject.a) ZeusTransformUtils.wrapperContextForParams(aVar, javax.inject.a.class, "com.byted.broadcast.lite")), javax.inject.a.class, "com.byted.broadcast.lite"));
    }
}
