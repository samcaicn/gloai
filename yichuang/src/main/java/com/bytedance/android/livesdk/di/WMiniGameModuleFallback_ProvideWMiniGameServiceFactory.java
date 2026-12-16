package com.bytedance.android.livesdk.di;

import com.bytedance.android.livesdk.wminigame.IWMiniGameService;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.internal.Factory;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class WMiniGameModuleFallback_ProvideWMiniGameServiceFactory implements Factory<IWMiniGameService> {
    private final WMiniGameModuleFallback module;

    public WMiniGameModuleFallback_ProvideWMiniGameServiceFactory(WMiniGameModuleFallback wMiniGameModuleFallback) {
        this.module = wMiniGameModuleFallback;
    }

    /* renamed from: get, reason: merged with bridge method [inline-methods] */
    public IWMiniGameService m229get() {
        return provideInstance(this.module);
    }

    public static IWMiniGameService provideInstance(WMiniGameModuleFallback wMiniGameModuleFallback) {
        return proxyProvideWMiniGameService(wMiniGameModuleFallback);
    }

    public static WMiniGameModuleFallback_ProvideWMiniGameServiceFactory create(WMiniGameModuleFallback wMiniGameModuleFallback) {
        return new WMiniGameModuleFallback_ProvideWMiniGameServiceFactory(wMiniGameModuleFallback);
    }

    public static IWMiniGameService proxyProvideWMiniGameService(WMiniGameModuleFallback wMiniGameModuleFallback) {
        return (IWMiniGameService) ZeusTransformUtils.preCheckCast(dagger.internal.d.a(wMiniGameModuleFallback.a(), "Cannot return null from a non-@Nullable @Provides method"), IWMiniGameService.class, "com.byted.broadcast.lite");
    }
}
