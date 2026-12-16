package com.bytedance.android.live.browser.di;

import com.bytedance.android.live.browser.jsbridge.IPrefetchConfigProvider;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.internal.Factory;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class JsBridgeModule_ProvideLocalPrefetchConfigFactory implements Factory<IPrefetchConfigProvider> {
    private final JsBridgeModule module;

    public JsBridgeModule_ProvideLocalPrefetchConfigFactory(JsBridgeModule jsBridgeModule) {
        this.module = jsBridgeModule;
    }

    /* renamed from: get, reason: merged with bridge method [inline-methods] */
    public IPrefetchConfigProvider m57get() {
        return provideInstance(this.module);
    }

    public static IPrefetchConfigProvider provideInstance(JsBridgeModule jsBridgeModule) {
        return proxyProvideLocalPrefetchConfig(jsBridgeModule);
    }

    public static JsBridgeModule_ProvideLocalPrefetchConfigFactory create(JsBridgeModule jsBridgeModule) {
        return new JsBridgeModule_ProvideLocalPrefetchConfigFactory(jsBridgeModule);
    }

    public static IPrefetchConfigProvider proxyProvideLocalPrefetchConfig(JsBridgeModule jsBridgeModule) {
        return (IPrefetchConfigProvider) ZeusTransformUtils.preCheckCast(dagger.internal.d.a(jsBridgeModule.f(), "Cannot return null from a non-@Nullable @Provides method"), IPrefetchConfigProvider.class, "com.byted.broadcast.lite");
    }
}
