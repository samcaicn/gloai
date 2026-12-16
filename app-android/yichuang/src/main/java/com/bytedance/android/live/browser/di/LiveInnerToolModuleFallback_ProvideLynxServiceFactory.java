package com.bytedance.android.live.browser.di;

import com.bytedance.android.live.browser.IInnerToolService;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.internal.Factory;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LiveInnerToolModuleFallback_ProvideLynxServiceFactory implements Factory<IInnerToolService> {
    private final LiveInnerToolModuleFallback module;

    public LiveInnerToolModuleFallback_ProvideLynxServiceFactory(LiveInnerToolModuleFallback liveInnerToolModuleFallback) {
        this.module = liveInnerToolModuleFallback;
    }

    /* renamed from: get, reason: merged with bridge method [inline-methods] */
    public IInnerToolService m63get() {
        return provideInstance(this.module);
    }

    public static IInnerToolService provideInstance(LiveInnerToolModuleFallback liveInnerToolModuleFallback) {
        return proxyProvideLynxService(liveInnerToolModuleFallback);
    }

    public static LiveInnerToolModuleFallback_ProvideLynxServiceFactory create(LiveInnerToolModuleFallback liveInnerToolModuleFallback) {
        return new LiveInnerToolModuleFallback_ProvideLynxServiceFactory(liveInnerToolModuleFallback);
    }

    public static IInnerToolService proxyProvideLynxService(LiveInnerToolModuleFallback liveInnerToolModuleFallback) {
        return (IInnerToolService) ZeusTransformUtils.preCheckCast(dagger.internal.d.a(liveInnerToolModuleFallback.a(), "Cannot return null from a non-@Nullable @Provides method"), IInnerToolService.class, "com.byted.broadcast.lite");
    }
}
