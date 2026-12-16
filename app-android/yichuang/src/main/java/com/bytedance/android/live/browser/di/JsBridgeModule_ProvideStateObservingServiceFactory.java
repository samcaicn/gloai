package com.bytedance.android.live.browser.di;

import com.bytedance.android.live.browser.jsbridge.state.StateObservingService;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.internal.Factory;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class JsBridgeModule_ProvideStateObservingServiceFactory implements Factory<StateObservingService> {
    private final JsBridgeModule module;

    public JsBridgeModule_ProvideStateObservingServiceFactory(JsBridgeModule jsBridgeModule) {
        this.module = jsBridgeModule;
    }

    /* renamed from: get, reason: merged with bridge method [inline-methods] */
    public StateObservingService m60get() {
        return provideInstance(this.module);
    }

    public static StateObservingService provideInstance(JsBridgeModule jsBridgeModule) {
        return proxyProvideStateObservingService(jsBridgeModule);
    }

    public static JsBridgeModule_ProvideStateObservingServiceFactory create(JsBridgeModule jsBridgeModule) {
        return new JsBridgeModule_ProvideStateObservingServiceFactory(jsBridgeModule);
    }

    public static StateObservingService proxyProvideStateObservingService(JsBridgeModule jsBridgeModule) {
        return (StateObservingService) ZeusTransformUtils.preCheckCast(dagger.internal.d.a(jsBridgeModule.b(), "Cannot return null from a non-@Nullable @Provides method"), StateObservingService.class, "com.byted.broadcast.lite");
    }
}
