package com.bytedance.android.live.saas.middleware.network.di;

import com.bytedance.android.live.saas.middleware.base.BaseFunction;
import com.bytedance.android.live.saas.middleware.network.NetworkConfig;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.internal.Factory;
import dagger.internal.d;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class CornetModule2B_ProvideFunctionFactory implements Factory<BaseFunction<Object, NetworkConfig>> {
    private final CornetModule2B module;

    public CornetModule2B_ProvideFunctionFactory(CornetModule2B cornetModule2B) {
        this.module = cornetModule2B;
    }

    /* renamed from: get, reason: merged with bridge method [inline-methods] */
    public BaseFunction<Object, NetworkConfig> m37get() {
        return provideInstance(this.module);
    }

    public static BaseFunction<Object, NetworkConfig> provideInstance(CornetModule2B cornetModule2B) {
        return proxyProvideFunction(cornetModule2B);
    }

    public static CornetModule2B_ProvideFunctionFactory create(CornetModule2B cornetModule2B) {
        return new CornetModule2B_ProvideFunctionFactory(cornetModule2B);
    }

    public static BaseFunction<Object, NetworkConfig> proxyProvideFunction(CornetModule2B cornetModule2B) {
        return (BaseFunction) ZeusTransformUtils.preCheckCast(d.a(cornetModule2B.provideFunction(), "Cannot return null from a non-@Nullable @Provides method"), BaseFunction.class, "com.byted.broadcast.lite");
    }
}
