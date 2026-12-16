package com.bytedance.android.livesdk.rank.entrance.di;

import com.bytedance.android.livesdk.chatroom.i;
import com.bytedance.android.livesdk.rank.IRankContext;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.internal.Factory;
import dagger.internal.d;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class RankContextModule_ProvideRankContextFactory implements Factory<IRankContext> {
    private final RankContextModule module;
    private final javax.inject.a<i> roomContextProvider;

    public RankContextModule_ProvideRankContextFactory(RankContextModule rankContextModule, javax.inject.a<i> aVar) {
        javax.inject.a<i> aVar2 = (javax.inject.a) ZeusTransformUtils.wrapperContextForParams(aVar, javax.inject.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.module = rankContextModule;
        this.roomContextProvider = aVar2;
    }

    /* renamed from: get, reason: merged with bridge method [inline-methods] */
    public IRankContext m17get() {
        return provideInstance(this.module, this.roomContextProvider);
    }

    public static IRankContext provideInstance(RankContextModule rankContextModule, javax.inject.a<i> aVar) {
        return proxyProvideRankContext(rankContextModule, (i) ZeusTransformUtils.preCheckCast(((javax.inject.a) ZeusTransformUtils.wrapperContextForParams(aVar, javax.inject.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).get(), i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public static RankContextModule_ProvideRankContextFactory create(RankContextModule rankContextModule, javax.inject.a<i> aVar) {
        return new RankContextModule_ProvideRankContextFactory(rankContextModule, (javax.inject.a) ZeusTransformUtils.wrapperContextForParams(aVar, javax.inject.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public static IRankContext proxyProvideRankContext(RankContextModule rankContextModule, i iVar) {
        return (IRankContext) ZeusTransformUtils.preCheckCast(d.a(rankContextModule.a(iVar), "Cannot return null from a non-@Nullable @Provides method"), IRankContext.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
