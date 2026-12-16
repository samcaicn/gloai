package com.bytedance.android.livesdk.gift.defaultbanner.di;

import com.bytedance.android.livesdk.gift.platform.business.IGiftPlugin;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.internal.Factory;
import dagger.internal.d;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class NormalBannerModule_ProvidePortalGiftFactoryFactory implements Factory<IGiftPlugin.a> {
    private final NormalBannerModule module;

    public NormalBannerModule_ProvidePortalGiftFactoryFactory(NormalBannerModule normalBannerModule) {
        this.module = normalBannerModule;
    }

    /* renamed from: get, reason: merged with bridge method [inline-methods] */
    public IGiftPlugin.a m303get() {
        return provideInstance(this.module);
    }

    public static IGiftPlugin.a provideInstance(NormalBannerModule normalBannerModule) {
        return proxyProvidePortalGiftFactory(normalBannerModule);
    }

    public static NormalBannerModule_ProvidePortalGiftFactoryFactory create(NormalBannerModule normalBannerModule) {
        return new NormalBannerModule_ProvidePortalGiftFactoryFactory(normalBannerModule);
    }

    public static IGiftPlugin.a proxyProvidePortalGiftFactory(NormalBannerModule normalBannerModule) {
        return (IGiftPlugin.a) ZeusTransformUtils.preCheckCast(d.a(normalBannerModule.a(), "Cannot return null from a non-@Nullable @Provides method"), IGiftPlugin.a.class, "com.byted.broadcast.lite");
    }
}
