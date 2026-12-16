package com.bytedance.android.livesdk.rank.entrance.di;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.internal.Factory;
import dagger.internal.d;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class RankEntranceModule_ProvideRankEntranceClassFactory implements Factory<Class<? extends LiveRecyclableWidget>> {
    private final RankEntranceModule module;

    public RankEntranceModule_ProvideRankEntranceClassFactory(RankEntranceModule rankEntranceModule) {
        this.module = rankEntranceModule;
    }

    /* renamed from: get, reason: merged with bridge method [inline-methods] */
    public Class<? extends LiveRecyclableWidget> m18get() {
        return provideInstance(this.module);
    }

    public static Class<? extends LiveRecyclableWidget> provideInstance(RankEntranceModule rankEntranceModule) {
        return proxyProvideRankEntranceClass(rankEntranceModule);
    }

    public static RankEntranceModule_ProvideRankEntranceClassFactory create(RankEntranceModule rankEntranceModule) {
        return new RankEntranceModule_ProvideRankEntranceClassFactory(rankEntranceModule);
    }

    public static Class<? extends LiveRecyclableWidget> proxyProvideRankEntranceClass(RankEntranceModule rankEntranceModule) {
        return (Class) ZeusTransformUtils.preCheckCast(d.a(rankEntranceModule.a(), "Cannot return null from a non-@Nullable @Provides method"), Class.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
