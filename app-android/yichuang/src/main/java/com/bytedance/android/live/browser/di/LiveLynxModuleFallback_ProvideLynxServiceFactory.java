package com.bytedance.android.live.browser.di;

import com.bytedance.android.live.browser.ILynxService;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.internal.Factory;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LiveLynxModuleFallback_ProvideLynxServiceFactory implements Factory<ILynxService> {
    private final LiveLynxModuleFallback module;

    public LiveLynxModuleFallback_ProvideLynxServiceFactory(LiveLynxModuleFallback liveLynxModuleFallback) {
        this.module = liveLynxModuleFallback;
    }

    /* renamed from: get, reason: merged with bridge method [inline-methods] */
    public ILynxService m64get() {
        return provideInstance(this.module);
    }

    public static ILynxService provideInstance(LiveLynxModuleFallback liveLynxModuleFallback) {
        return proxyProvideLynxService(liveLynxModuleFallback);
    }

    public static LiveLynxModuleFallback_ProvideLynxServiceFactory create(LiveLynxModuleFallback liveLynxModuleFallback) {
        return new LiveLynxModuleFallback_ProvideLynxServiceFactory(liveLynxModuleFallback);
    }

    public static ILynxService proxyProvideLynxService(LiveLynxModuleFallback liveLynxModuleFallback) {
        return (ILynxService) ZeusTransformUtils.preCheckCast(dagger.internal.d.a(liveLynxModuleFallback.a(), "Cannot return null from a non-@Nullable @Provides method"), ILynxService.class, "com.byted.broadcast.lite");
    }
}
