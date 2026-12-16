package com.bytedance.android.live.saas.middleware.monitor.di;

import com.bytedance.android.live.saas.middleware.base.BaseFunction;
import com.bytedance.android.live.saas.middleware.monitor.IMonitorReport;
import com.bytedance.android.live.saas.middleware.monitor.MonitorConfig;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.internal.Factory;
import dagger.internal.d;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class MonitorModule2B_ProvideFunctionFactory implements Factory<BaseFunction<IMonitorReport, MonitorConfig>> {
    private final MonitorModule2B module;

    public MonitorModule2B_ProvideFunctionFactory(MonitorModule2B monitorModule2B) {
        this.module = monitorModule2B;
    }

    /* renamed from: get, reason: merged with bridge method [inline-methods] */
    public BaseFunction<IMonitorReport, MonitorConfig> m36get() {
        return provideInstance(this.module);
    }

    public static BaseFunction<IMonitorReport, MonitorConfig> provideInstance(MonitorModule2B monitorModule2B) {
        return proxyProvideFunction(monitorModule2B);
    }

    public static MonitorModule2B_ProvideFunctionFactory create(MonitorModule2B monitorModule2B) {
        return new MonitorModule2B_ProvideFunctionFactory(monitorModule2B);
    }

    public static BaseFunction<IMonitorReport, MonitorConfig> proxyProvideFunction(MonitorModule2B monitorModule2B) {
        return (BaseFunction) ZeusTransformUtils.preCheckCast(d.a(monitorModule2B.provideFunction(), "Cannot return null from a non-@Nullable @Provides method"), BaseFunction.class, "com.byted.broadcast.lite");
    }
}
