package com.bytedance.android.live.pushstream.di;

import com.bytedance.android.live.pushstream.IStreamInHouseService;
import dagger.internal.Factory;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class InHousePushStreamModuleFallback_ProvideInHousePushStreamServiceFactory implements Factory<IStreamInHouseService> {
    private final InHousePushStreamModuleFallback module;

    public InHousePushStreamModuleFallback_ProvideInHousePushStreamServiceFactory(InHousePushStreamModuleFallback inHousePushStreamModuleFallback) {
        this.module = inHousePushStreamModuleFallback;
    }

    /* renamed from: get, reason: merged with bridge method [inline-methods] */
    public IStreamInHouseService m25get() {
        return provideInstance(this.module);
    }

    public static IStreamInHouseService provideInstance(InHousePushStreamModuleFallback inHousePushStreamModuleFallback) {
        return proxyProvideInHousePushStreamService(inHousePushStreamModuleFallback);
    }

    public static InHousePushStreamModuleFallback_ProvideInHousePushStreamServiceFactory create(InHousePushStreamModuleFallback inHousePushStreamModuleFallback) {
        return new InHousePushStreamModuleFallback_ProvideInHousePushStreamServiceFactory(inHousePushStreamModuleFallback);
    }

    public static IStreamInHouseService proxyProvideInHousePushStreamService(InHousePushStreamModuleFallback inHousePushStreamModuleFallback) {
        return inHousePushStreamModuleFallback.a();
    }
}
