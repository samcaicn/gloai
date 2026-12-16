package com.bytedance.applog.strategy;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.util.AbsSingleton;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class DefaultReportDropStrategy implements IReportDropStrategy {
    private static final AbsSingleton<IReportDropStrategy> DEFAULT_STRATEGY = new AbsSingleton<IReportDropStrategy>() { // from class: com.bytedance.applog.strategy.DefaultReportDropStrategy.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.bytedance.applog.util.AbsSingleton
        public IReportDropStrategy create(Object... objArr) {
            return new DefaultReportDropStrategy();
        }
    };

    @Override // com.bytedance.applog.strategy.IReportDropStrategy
    public int getMaxRetryTimes() {
        return -1;
    }

    @Override // com.bytedance.applog.strategy.IReportDropStrategy
    public long getTimeoutInMills() {
        return 1209600000L;
    }

    public static IReportDropStrategy getDefault() {
        return (IReportDropStrategy) ZeusTransformUtils.preCheckCast(DEFAULT_STRATEGY.get(new Object[0]), IReportDropStrategy.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
