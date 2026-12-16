package com.bytedance.android.live.saas.middleware.npth.di;

import com.bytedance.android.live.saas.middleware.base.BaseFunction;
import com.bytedance.android.live.saas.middleware.npth.NpthConfig;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.internal.Factory;
import dagger.internal.d;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class NpthModule2B_ProvideFunctionFactory implements Factory<BaseFunction<Object, NpthConfig>> {
    private final NpthModule2B module;

    public NpthModule2B_ProvideFunctionFactory(NpthModule2B npthModule2B) {
        this.module = npthModule2B;
    }

    /* renamed from: get, reason: merged with bridge method [inline-methods] */
    public BaseFunction<Object, NpthConfig> m38get() {
        return provideInstance(this.module);
    }

    public static BaseFunction<Object, NpthConfig> provideInstance(NpthModule2B npthModule2B) {
        return proxyProvideFunction(npthModule2B);
    }

    public static NpthModule2B_ProvideFunctionFactory create(NpthModule2B npthModule2B) {
        return new NpthModule2B_ProvideFunctionFactory(npthModule2B);
    }

    public static BaseFunction<Object, NpthConfig> proxyProvideFunction(NpthModule2B npthModule2B) {
        return (BaseFunction) ZeusTransformUtils.preCheckCast(d.a(npthModule2B.provideFunction(), "Cannot return null from a non-@Nullable @Provides method"), BaseFunction.class, "com.byted.broadcast.lite");
    }
}
