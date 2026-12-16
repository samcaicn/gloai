package com.bytedance.android.livesdk.gift.redpacket.di;

import com.bytedance.android.livesdk.gift.platform.business.IGiftPlugin;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.internal.Factory;
import dagger.internal.d;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class RedPacketGiftModule_ProvideRedPacketGiftFactoryFactory implements Factory<IGiftPlugin.a> {
    private final RedPacketGiftModule module;

    public RedPacketGiftModule_ProvideRedPacketGiftFactoryFactory(RedPacketGiftModule redPacketGiftModule) {
        this.module = redPacketGiftModule;
    }

    /* renamed from: get, reason: merged with bridge method [inline-methods] */
    public IGiftPlugin.a m372get() {
        return provideInstance(this.module);
    }

    public static IGiftPlugin.a provideInstance(RedPacketGiftModule redPacketGiftModule) {
        return proxyProvideRedPacketGiftFactory(redPacketGiftModule);
    }

    public static RedPacketGiftModule_ProvideRedPacketGiftFactoryFactory create(RedPacketGiftModule redPacketGiftModule) {
        return new RedPacketGiftModule_ProvideRedPacketGiftFactoryFactory(redPacketGiftModule);
    }

    public static IGiftPlugin.a proxyProvideRedPacketGiftFactory(RedPacketGiftModule redPacketGiftModule) {
        return (IGiftPlugin.a) ZeusTransformUtils.preCheckCast(d.a(redPacketGiftModule.a(), "Cannot return null from a non-@Nullable @Provides method"), IGiftPlugin.a.class, "com.byted.broadcast.lite");
    }
}
