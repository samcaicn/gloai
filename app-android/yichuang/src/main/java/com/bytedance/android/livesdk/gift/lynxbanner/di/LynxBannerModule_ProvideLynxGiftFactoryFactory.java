package com.bytedance.android.livesdk.gift.lynxbanner.di;

import com.bytedance.android.livesdk.gift.platform.business.IGiftPlugin;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.internal.Factory;
import dagger.internal.d;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LynxBannerModule_ProvideLynxGiftFactoryFactory implements Factory<IGiftPlugin.a> {
    private final LynxBannerModule module;

    public LynxBannerModule_ProvideLynxGiftFactoryFactory(LynxBannerModule lynxBannerModule) {
        this.module = lynxBannerModule;
    }

    /* renamed from: get, reason: merged with bridge method [inline-methods] */
    public IGiftPlugin.a m317get() {
        return provideInstance(this.module);
    }

    public static IGiftPlugin.a provideInstance(LynxBannerModule lynxBannerModule) {
        return proxyProvideLynxGiftFactory(lynxBannerModule);
    }

    public static LynxBannerModule_ProvideLynxGiftFactoryFactory create(LynxBannerModule lynxBannerModule) {
        return new LynxBannerModule_ProvideLynxGiftFactoryFactory(lynxBannerModule);
    }

    public static IGiftPlugin.a proxyProvideLynxGiftFactory(LynxBannerModule lynxBannerModule) {
        return (IGiftPlugin.a) ZeusTransformUtils.preCheckCast(d.a(lynxBannerModule.a(), "Cannot return null from a non-@Nullable @Provides method"), IGiftPlugin.a.class, "com.byted.broadcast.lite");
    }
}
