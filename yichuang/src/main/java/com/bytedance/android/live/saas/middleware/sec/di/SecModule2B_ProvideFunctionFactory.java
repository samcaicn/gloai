package com.bytedance.android.live.saas.middleware.sec.di;

import com.bytedance.android.live.saas.middleware.base.BaseFunction;
import com.bytedance.android.live.saas.middleware.sec.ISecSdk;
import com.bytedance.android.live.saas.middleware.sec.SecConfig;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.internal.Factory;
import dagger.internal.d;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class SecModule2B_ProvideFunctionFactory implements Factory<BaseFunction<ISecSdk, SecConfig>> {
    private final SecModule2B module;

    public SecModule2B_ProvideFunctionFactory(SecModule2B secModule2B) {
        this.module = secModule2B;
    }

    /* renamed from: get, reason: merged with bridge method [inline-methods] */
    public BaseFunction<ISecSdk, SecConfig> m39get() {
        return provideInstance(this.module);
    }

    public static BaseFunction<ISecSdk, SecConfig> provideInstance(SecModule2B secModule2B) {
        return proxyProvideFunction(secModule2B);
    }

    public static SecModule2B_ProvideFunctionFactory create(SecModule2B secModule2B) {
        return new SecModule2B_ProvideFunctionFactory(secModule2B);
    }

    public static BaseFunction<ISecSdk, SecConfig> proxyProvideFunction(SecModule2B secModule2B) {
        return (BaseFunction) ZeusTransformUtils.preCheckCast(d.a(secModule2B.provideFunction(), "Cannot return null from a non-@Nullable @Provides method"), BaseFunction.class, "com.byted.broadcast.lite");
    }
}
