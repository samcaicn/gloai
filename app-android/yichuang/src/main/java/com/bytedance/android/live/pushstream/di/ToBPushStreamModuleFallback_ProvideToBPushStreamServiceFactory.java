package com.bytedance.android.live.pushstream.di;

import com.bytedance.android.live.pushstream.IStreamToBService;
import dagger.internal.Factory;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ToBPushStreamModuleFallback_ProvideToBPushStreamServiceFactory implements Factory<IStreamToBService> {
    private final ToBPushStreamModuleFallback module;

    public ToBPushStreamModuleFallback_ProvideToBPushStreamServiceFactory(ToBPushStreamModuleFallback toBPushStreamModuleFallback) {
        this.module = toBPushStreamModuleFallback;
    }

    /* renamed from: get, reason: merged with bridge method [inline-methods] */
    public IStreamToBService m26get() {
        return provideInstance(this.module);
    }

    public static IStreamToBService provideInstance(ToBPushStreamModuleFallback toBPushStreamModuleFallback) {
        return proxyProvideToBPushStreamService(toBPushStreamModuleFallback);
    }

    public static ToBPushStreamModuleFallback_ProvideToBPushStreamServiceFactory create(ToBPushStreamModuleFallback toBPushStreamModuleFallback) {
        return new ToBPushStreamModuleFallback_ProvideToBPushStreamServiceFactory(toBPushStreamModuleFallback);
    }

    public static IStreamToBService proxyProvideToBPushStreamService(ToBPushStreamModuleFallback toBPushStreamModuleFallback) {
        return toBPushStreamModuleFallback.a();
    }
}
