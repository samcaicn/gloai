package com.bytedance.android.live.saas.middleware.applog.di;

import com.bytedance.android.live.saas.middleware.applog.AppLogConfig;
import com.bytedance.android.live.saas.middleware.applog.IAppLog;
import com.bytedance.android.live.saas.middleware.base.BaseFunction;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.internal.Factory;
import dagger.internal.d;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class AppLogModule2B_ProvideFunctionFactory implements Factory<BaseFunction<IAppLog, AppLogConfig>> {
    private final AppLogModule2B module;

    public AppLogModule2B_ProvideFunctionFactory(AppLogModule2B appLogModule2B) {
        this.module = appLogModule2B;
    }

    /* renamed from: get, reason: merged with bridge method [inline-methods] */
    public BaseFunction<IAppLog, AppLogConfig> m31get() {
        return provideInstance(this.module);
    }

    public static BaseFunction<IAppLog, AppLogConfig> provideInstance(AppLogModule2B appLogModule2B) {
        return proxyProvideFunction(appLogModule2B);
    }

    public static AppLogModule2B_ProvideFunctionFactory create(AppLogModule2B appLogModule2B) {
        return new AppLogModule2B_ProvideFunctionFactory(appLogModule2B);
    }

    public static BaseFunction<IAppLog, AppLogConfig> proxyProvideFunction(AppLogModule2B appLogModule2B) {
        return (BaseFunction) ZeusTransformUtils.preCheckCast(d.a(appLogModule2B.provideFunction(), "Cannot return null from a non-@Nullable @Provides method"), BaseFunction.class, "com.byted.broadcast.lite");
    }
}
