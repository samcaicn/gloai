package com.bytedance.android.live.browser.di;

import com.bytedance.android.live.browser.jsbridge.JsBridgeService;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.internal.Factory;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class JsBridgeModule_ProvideJsBridgeInternalServiceFactory implements Factory<JsBridgeService> {
    private final JsBridgeModule module;

    public JsBridgeModule_ProvideJsBridgeInternalServiceFactory(JsBridgeModule jsBridgeModule) {
        this.module = jsBridgeModule;
    }

    /* renamed from: get, reason: merged with bridge method [inline-methods] */
    public JsBridgeService m55get() {
        return provideInstance(this.module);
    }

    public static JsBridgeService provideInstance(JsBridgeModule jsBridgeModule) {
        return proxyProvideJsBridgeInternalService(jsBridgeModule);
    }

    public static JsBridgeModule_ProvideJsBridgeInternalServiceFactory create(JsBridgeModule jsBridgeModule) {
        return new JsBridgeModule_ProvideJsBridgeInternalServiceFactory(jsBridgeModule);
    }

    public static JsBridgeService proxyProvideJsBridgeInternalService(JsBridgeModule jsBridgeModule) {
        return (JsBridgeService) ZeusTransformUtils.preCheckCast(dagger.internal.d.a(jsBridgeModule.d(), "Cannot return null from a non-@Nullable @Provides method"), JsBridgeService.class, "com.byted.broadcast.lite");
    }
}
