package com.bytedance.android.livesdk.gift.banner.di;

import com.bytedance.android.livesdk.gift.platform.business.IGiftPlugin;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.internal.Factory;
import dagger.internal.d;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class BannerGiftModule_ProvideBannerGiftFactoryFactory implements Factory<IGiftPlugin.a> {
    private final BannerGiftModule module;

    public BannerGiftModule_ProvideBannerGiftFactoryFactory(BannerGiftModule bannerGiftModule) {
        this.module = bannerGiftModule;
    }

    /* renamed from: get, reason: merged with bridge method [inline-methods] */
    public IGiftPlugin.a m301get() {
        return provideInstance(this.module);
    }

    public static IGiftPlugin.a provideInstance(BannerGiftModule bannerGiftModule) {
        return proxyProvideBannerGiftFactory(bannerGiftModule);
    }

    public static BannerGiftModule_ProvideBannerGiftFactoryFactory create(BannerGiftModule bannerGiftModule) {
        return new BannerGiftModule_ProvideBannerGiftFactoryFactory(bannerGiftModule);
    }

    public static IGiftPlugin.a proxyProvideBannerGiftFactory(BannerGiftModule bannerGiftModule) {
        return (IGiftPlugin.a) ZeusTransformUtils.preCheckCast(d.a(bannerGiftModule.a(), "Cannot return null from a non-@Nullable @Provides method"), IGiftPlugin.a.class, "com.byted.broadcast.lite");
    }
}
