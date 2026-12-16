package com.bytedance.android.live.browser.di;

import com.bytedance.android.live.browser.jsbridge.IStateObservingService;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.internal.Factory;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class JsBridgeModule_ProvideStateObserverFactory implements Factory<IStateObservingService.c> {
    private final JsBridgeModule module;

    public JsBridgeModule_ProvideStateObserverFactory(JsBridgeModule jsBridgeModule) {
        this.module = jsBridgeModule;
    }

    /* renamed from: get, reason: merged with bridge method [inline-methods] */
    public IStateObservingService.c m59get() {
        return provideInstance(this.module);
    }

    public static IStateObservingService.c provideInstance(JsBridgeModule jsBridgeModule) {
        return proxyProvideStateObserver(jsBridgeModule);
    }

    public static JsBridgeModule_ProvideStateObserverFactory create(JsBridgeModule jsBridgeModule) {
        return new JsBridgeModule_ProvideStateObserverFactory(jsBridgeModule);
    }

    public static IStateObservingService.c proxyProvideStateObserver(JsBridgeModule jsBridgeModule) {
        return (IStateObservingService.c) ZeusTransformUtils.preCheckCast(dagger.internal.d.a(jsBridgeModule.c(), "Cannot return null from a non-@Nullable @Provides method"), IStateObservingService.c.class, "com.byted.broadcast.lite");
    }
}
