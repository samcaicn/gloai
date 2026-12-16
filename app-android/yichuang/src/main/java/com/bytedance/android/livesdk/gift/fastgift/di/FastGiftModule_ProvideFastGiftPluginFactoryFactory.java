package com.bytedance.android.livesdk.gift.fastgift.di;

import com.bytedance.android.livesdk.gift.platform.business.IGiftPlugin;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.internal.Factory;
import dagger.internal.d;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class FastGiftModule_ProvideFastGiftPluginFactoryFactory implements Factory<IGiftPlugin.a> {
    private final FastGiftModule module;

    public FastGiftModule_ProvideFastGiftPluginFactoryFactory(FastGiftModule fastGiftModule) {
        this.module = fastGiftModule;
    }

    /* renamed from: get, reason: merged with bridge method [inline-methods] */
    public IGiftPlugin.a m310get() {
        return provideInstance(this.module);
    }

    public static IGiftPlugin.a provideInstance(FastGiftModule fastGiftModule) {
        return proxyProvideFastGiftPluginFactory(fastGiftModule);
    }

    public static FastGiftModule_ProvideFastGiftPluginFactoryFactory create(FastGiftModule fastGiftModule) {
        return new FastGiftModule_ProvideFastGiftPluginFactoryFactory(fastGiftModule);
    }

    public static IGiftPlugin.a proxyProvideFastGiftPluginFactory(FastGiftModule fastGiftModule) {
        return (IGiftPlugin.a) ZeusTransformUtils.preCheckCast(d.a(fastGiftModule.b(), "Cannot return null from a non-@Nullable @Provides method"), IGiftPlugin.a.class, "com.byted.broadcast.lite");
    }
}
