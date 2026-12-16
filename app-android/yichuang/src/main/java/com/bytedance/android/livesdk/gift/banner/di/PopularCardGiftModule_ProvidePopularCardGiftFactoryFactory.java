package com.bytedance.android.livesdk.gift.banner.di;

import com.bytedance.android.livesdk.gift.platform.business.IGiftPlugin;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.internal.Factory;
import dagger.internal.d;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class PopularCardGiftModule_ProvidePopularCardGiftFactoryFactory implements Factory<IGiftPlugin.a> {
    private final PopularCardGiftModule module;

    public PopularCardGiftModule_ProvidePopularCardGiftFactoryFactory(PopularCardGiftModule popularCardGiftModule) {
        this.module = popularCardGiftModule;
    }

    /* renamed from: get, reason: merged with bridge method [inline-methods] */
    public IGiftPlugin.a m302get() {
        return provideInstance(this.module);
    }

    public static IGiftPlugin.a provideInstance(PopularCardGiftModule popularCardGiftModule) {
        return proxyProvidePopularCardGiftFactory(popularCardGiftModule);
    }

    public static PopularCardGiftModule_ProvidePopularCardGiftFactoryFactory create(PopularCardGiftModule popularCardGiftModule) {
        return new PopularCardGiftModule_ProvidePopularCardGiftFactoryFactory(popularCardGiftModule);
    }

    public static IGiftPlugin.a proxyProvidePopularCardGiftFactory(PopularCardGiftModule popularCardGiftModule) {
        return (IGiftPlugin.a) ZeusTransformUtils.preCheckCast(d.a(popularCardGiftModule.a(), "Cannot return null from a non-@Nullable @Provides method"), IGiftPlugin.a.class, "com.byted.broadcast.lite");
    }
}
