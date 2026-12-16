package com.bytedance.android.livesdk.gift.platform.business.di;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.internal.Factory;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class GiftDummyModule_ProvideDummyGiftInterceptorFactory implements Factory<GiftDummyInterceptor> {
    private final GiftDummyModule module;

    public GiftDummyModule_ProvideDummyGiftInterceptorFactory(GiftDummyModule giftDummyModule) {
        this.module = giftDummyModule;
    }

    /* renamed from: get, reason: merged with bridge method [inline-methods] */
    public GiftDummyInterceptor m346get() {
        return provideInstance(this.module);
    }

    public static GiftDummyInterceptor provideInstance(GiftDummyModule giftDummyModule) {
        return proxyProvideDummyGiftInterceptor(giftDummyModule);
    }

    public static GiftDummyModule_ProvideDummyGiftInterceptorFactory create(GiftDummyModule giftDummyModule) {
        return new GiftDummyModule_ProvideDummyGiftInterceptorFactory(giftDummyModule);
    }

    public static GiftDummyInterceptor proxyProvideDummyGiftInterceptor(GiftDummyModule giftDummyModule) {
        return (GiftDummyInterceptor) ZeusTransformUtils.preCheckCast(dagger.internal.d.a(giftDummyModule.a(), "Cannot return null from a non-@Nullable @Provides method"), GiftDummyInterceptor.class, "com.byted.broadcast.lite");
    }
}
