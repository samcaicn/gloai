package com.bytedance.android.live.saas.middleware.fresco.di;

import com.bytedance.android.live.saas.middleware.base.BaseFunction;
import com.bytedance.android.live.saas.middleware.fresco.FrescoConfig;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.internal.Factory;
import dagger.internal.d;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class FrescoModule2B_ProvideFunctionFactory implements Factory<BaseFunction<Object, FrescoConfig>> {
    private final FrescoModule2B module;

    public FrescoModule2B_ProvideFunctionFactory(FrescoModule2B frescoModule2B) {
        this.module = frescoModule2B;
    }

    /* renamed from: get, reason: merged with bridge method [inline-methods] */
    public BaseFunction<Object, FrescoConfig> m34get() {
        return provideInstance(this.module);
    }

    public static BaseFunction<Object, FrescoConfig> provideInstance(FrescoModule2B frescoModule2B) {
        return proxyProvideFunction(frescoModule2B);
    }

    public static FrescoModule2B_ProvideFunctionFactory create(FrescoModule2B frescoModule2B) {
        return new FrescoModule2B_ProvideFunctionFactory(frescoModule2B);
    }

    public static BaseFunction<Object, FrescoConfig> proxyProvideFunction(FrescoModule2B frescoModule2B) {
        return (BaseFunction) ZeusTransformUtils.preCheckCast(d.a(frescoModule2B.provideFunction(), "Cannot return null from a non-@Nullable @Provides method"), BaseFunction.class, "com.byted.broadcast.lite");
    }
}
