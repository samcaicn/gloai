package com.bytedance.android.live.browser.di;

import com.bytedance.android.live.browser.jsbridge.IStateObservingService;
import com.bytedance.android.live.browser.jsbridge.state.StateObservingService;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.internal.Factory;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class JsBridgeModule_ProvideStateObservingServiceInterfaceFactory implements Factory<IStateObservingService> {
    private final JsBridgeModule module;
    private final javax.inject.a<StateObservingService> stateObservingServiceProvider;

    public JsBridgeModule_ProvideStateObservingServiceInterfaceFactory(JsBridgeModule jsBridgeModule, javax.inject.a<StateObservingService> aVar) {
        javax.inject.a<StateObservingService> aVar2 = (javax.inject.a) ZeusTransformUtils.wrapperContextForParams(aVar, javax.inject.a.class, "com.byted.broadcast.lite");
        this.module = jsBridgeModule;
        this.stateObservingServiceProvider = aVar2;
    }

    /* renamed from: get, reason: merged with bridge method [inline-methods] */
    public IStateObservingService m61get() {
        return provideInstance(this.module, this.stateObservingServiceProvider);
    }

    public static IStateObservingService provideInstance(JsBridgeModule jsBridgeModule, javax.inject.a<StateObservingService> aVar) {
        return proxyProvideStateObservingServiceInterface(jsBridgeModule, (StateObservingService) ZeusTransformUtils.preCheckCast(((javax.inject.a) ZeusTransformUtils.wrapperContextForParams(aVar, javax.inject.a.class, "com.byted.broadcast.lite")).get(), StateObservingService.class, "com.byted.broadcast.lite"));
    }

    public static JsBridgeModule_ProvideStateObservingServiceInterfaceFactory create(JsBridgeModule jsBridgeModule, javax.inject.a<StateObservingService> aVar) {
        return new JsBridgeModule_ProvideStateObservingServiceInterfaceFactory(jsBridgeModule, (javax.inject.a) ZeusTransformUtils.wrapperContextForParams(aVar, javax.inject.a.class, "com.byted.broadcast.lite"));
    }

    public static IStateObservingService proxyProvideStateObservingServiceInterface(JsBridgeModule jsBridgeModule, StateObservingService stateObservingService) {
        return (IStateObservingService) ZeusTransformUtils.preCheckCast(dagger.internal.d.a(jsBridgeModule.a(stateObservingService), "Cannot return null from a non-@Nullable @Provides method"), IStateObservingService.class, "com.byted.broadcast.lite");
    }
}
