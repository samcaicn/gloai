package com.bytedance.android.live.browser.di;

import com.bytedance.android.live.browser.IJsBridgeService;
import com.bytedance.android.live.browser.jsbridge.JsBridgeService;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.internal.Factory;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class JsBridgeModule_ProvideJsBridgeServiceFactory implements Factory<IJsBridgeService> {
    private final JsBridgeModule module;
    private final javax.inject.a<JsBridgeService> serviceProvider;

    public JsBridgeModule_ProvideJsBridgeServiceFactory(JsBridgeModule jsBridgeModule, javax.inject.a<JsBridgeService> aVar) {
        javax.inject.a<JsBridgeService> aVar2 = (javax.inject.a) ZeusTransformUtils.wrapperContextForParams(aVar, javax.inject.a.class, "com.byted.broadcast.lite");
        this.module = jsBridgeModule;
        this.serviceProvider = aVar2;
    }

    /* renamed from: get, reason: merged with bridge method [inline-methods] */
    public IJsBridgeService m56get() {
        return provideInstance(this.module, this.serviceProvider);
    }

    public static IJsBridgeService provideInstance(JsBridgeModule jsBridgeModule, javax.inject.a<JsBridgeService> aVar) {
        return proxyProvideJsBridgeService(jsBridgeModule, (JsBridgeService) ZeusTransformUtils.preCheckCast(((javax.inject.a) ZeusTransformUtils.wrapperContextForParams(aVar, javax.inject.a.class, "com.byted.broadcast.lite")).get(), JsBridgeService.class, "com.byted.broadcast.lite"));
    }

    public static JsBridgeModule_ProvideJsBridgeServiceFactory create(JsBridgeModule jsBridgeModule, javax.inject.a<JsBridgeService> aVar) {
        return new JsBridgeModule_ProvideJsBridgeServiceFactory(jsBridgeModule, (javax.inject.a) ZeusTransformUtils.wrapperContextForParams(aVar, javax.inject.a.class, "com.byted.broadcast.lite"));
    }

    public static IJsBridgeService proxyProvideJsBridgeService(JsBridgeModule jsBridgeModule, JsBridgeService jsBridgeService) {
        return (IJsBridgeService) ZeusTransformUtils.preCheckCast(dagger.internal.d.a(jsBridgeModule.a(jsBridgeService), "Cannot return null from a non-@Nullable @Provides method"), IJsBridgeService.class, "com.byted.broadcast.lite");
    }
}
