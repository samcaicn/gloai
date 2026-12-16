package com.bytedance.android.livesdk.gift.doodle.di;

import com.bytedance.android.livesdk.gift.platform.business.IGiftPlugin;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.internal.Factory;
import dagger.internal.d;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class DoodleGiftModule_ProvideDoodleGiftFactoryFactory implements Factory<IGiftPlugin.a> {
    private final DoodleGiftModule module;

    public DoodleGiftModule_ProvideDoodleGiftFactoryFactory(DoodleGiftModule doodleGiftModule) {
        this.module = doodleGiftModule;
    }

    /* renamed from: get, reason: merged with bridge method [inline-methods] */
    public IGiftPlugin.a m307get() {
        return provideInstance(this.module);
    }

    public static IGiftPlugin.a provideInstance(DoodleGiftModule doodleGiftModule) {
        return proxyProvideDoodleGiftFactory(doodleGiftModule);
    }

    public static DoodleGiftModule_ProvideDoodleGiftFactoryFactory create(DoodleGiftModule doodleGiftModule) {
        return new DoodleGiftModule_ProvideDoodleGiftFactoryFactory(doodleGiftModule);
    }

    public static IGiftPlugin.a proxyProvideDoodleGiftFactory(DoodleGiftModule doodleGiftModule) {
        return (IGiftPlugin.a) ZeusTransformUtils.preCheckCast(d.a(doodleGiftModule.a(), "Cannot return null from a non-@Nullable @Provides method"), IGiftPlugin.a.class, "com.byted.broadcast.lite");
    }
}
