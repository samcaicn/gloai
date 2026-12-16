package com.bytedance.android.live.browser.di;

import com.bytedance.android.live.browser.jsbridge.IPrefetchProcessor;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.internal.Factory;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class JsBridgeModule_ProvideWebPrefetchProcessorFactory implements Factory<IPrefetchProcessor> {
    private final JsBridgeModule module;

    public JsBridgeModule_ProvideWebPrefetchProcessorFactory(JsBridgeModule jsBridgeModule) {
        this.module = jsBridgeModule;
    }

    /* renamed from: get, reason: merged with bridge method [inline-methods] */
    public IPrefetchProcessor m62get() {
        return provideInstance(this.module);
    }

    public static IPrefetchProcessor provideInstance(JsBridgeModule jsBridgeModule) {
        return proxyProvideWebPrefetchProcessor(jsBridgeModule);
    }

    public static JsBridgeModule_ProvideWebPrefetchProcessorFactory create(JsBridgeModule jsBridgeModule) {
        return new JsBridgeModule_ProvideWebPrefetchProcessorFactory(jsBridgeModule);
    }

    public static IPrefetchProcessor proxyProvideWebPrefetchProcessor(JsBridgeModule jsBridgeModule) {
        return (IPrefetchProcessor) ZeusTransformUtils.preCheckCast(dagger.internal.d.a(jsBridgeModule.a(), "Cannot return null from a non-@Nullable @Provides method"), IPrefetchProcessor.class, "com.byted.broadcast.lite");
    }
}
