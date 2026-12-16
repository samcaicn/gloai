package com.bytedance.android.live.saas.middleware.vlog.di;

import com.bytedance.android.live.saas.middleware.alog.ALogConfig;
import com.bytedance.android.live.saas.middleware.alog.ILogProtocol;
import com.bytedance.android.live.saas.middleware.base.BaseFunction;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.internal.Factory;
import dagger.internal.d;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class VLogModule2B_ProvideFunctionFactory implements Factory<BaseFunction<ILogProtocol, ALogConfig>> {
    private final VLogModule2B module;

    public VLogModule2B_ProvideFunctionFactory(VLogModule2B vLogModule2B) {
        this.module = vLogModule2B;
    }

    /* renamed from: get, reason: merged with bridge method [inline-methods] */
    public BaseFunction<ILogProtocol, ALogConfig> m42get() {
        return provideInstance(this.module);
    }

    public static BaseFunction<ILogProtocol, ALogConfig> provideInstance(VLogModule2B vLogModule2B) {
        return proxyProvideFunction(vLogModule2B);
    }

    public static VLogModule2B_ProvideFunctionFactory create(VLogModule2B vLogModule2B) {
        return new VLogModule2B_ProvideFunctionFactory(vLogModule2B);
    }

    public static BaseFunction<ILogProtocol, ALogConfig> proxyProvideFunction(VLogModule2B vLogModule2B) {
        return (BaseFunction) ZeusTransformUtils.preCheckCast(d.a(vLogModule2B.provideFunction(), "Cannot return null from a non-@Nullable @Provides method"), BaseFunction.class, "com.byted.broadcast.lite");
    }
}
