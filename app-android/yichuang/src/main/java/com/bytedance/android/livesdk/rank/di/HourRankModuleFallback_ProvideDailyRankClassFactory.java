package com.bytedance.android.livesdk.rank.di;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.internal.Factory;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class HourRankModuleFallback_ProvideDailyRankClassFactory implements Factory<Class<? extends LiveRecyclableWidget>> {
    private final HourRankModuleFallback module;

    public HourRankModuleFallback_ProvideDailyRankClassFactory(HourRankModuleFallback hourRankModuleFallback) {
        this.module = hourRankModuleFallback;
    }

    /* renamed from: get, reason: merged with bridge method [inline-methods] */
    public Class<? extends LiveRecyclableWidget> m16get() {
        return provideInstance(this.module);
    }

    public static Class<? extends LiveRecyclableWidget> provideInstance(HourRankModuleFallback hourRankModuleFallback) {
        return proxyProvideDailyRankClass(hourRankModuleFallback);
    }

    public static HourRankModuleFallback_ProvideDailyRankClassFactory create(HourRankModuleFallback hourRankModuleFallback) {
        return new HourRankModuleFallback_ProvideDailyRankClassFactory(hourRankModuleFallback);
    }

    public static Class<? extends LiveRecyclableWidget> proxyProvideDailyRankClass(HourRankModuleFallback hourRankModuleFallback) {
        return (Class) ZeusTransformUtils.preCheckCast(dagger.internal.d.a(hourRankModuleFallback.a(), "Cannot return null from a non-@Nullable @Provides method"), Class.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
