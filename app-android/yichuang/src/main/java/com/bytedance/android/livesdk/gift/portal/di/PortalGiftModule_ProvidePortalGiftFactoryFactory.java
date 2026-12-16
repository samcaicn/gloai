package com.bytedance.android.livesdk.gift.portal.di;

import com.bytedance.android.livesdk.gift.platform.business.IGiftPlugin;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.internal.Factory;
import dagger.internal.d;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class PortalGiftModule_ProvidePortalGiftFactoryFactory implements Factory<IGiftPlugin.a> {
    private final PortalGiftModule module;

    public PortalGiftModule_ProvidePortalGiftFactoryFactory(PortalGiftModule portalGiftModule) {
        this.module = portalGiftModule;
    }

    /* renamed from: get, reason: merged with bridge method [inline-methods] */
    public IGiftPlugin.a m371get() {
        return provideInstance(this.module);
    }

    public static IGiftPlugin.a provideInstance(PortalGiftModule portalGiftModule) {
        return proxyProvidePortalGiftFactory(portalGiftModule);
    }

    public static PortalGiftModule_ProvidePortalGiftFactoryFactory create(PortalGiftModule portalGiftModule) {
        return new PortalGiftModule_ProvidePortalGiftFactoryFactory(portalGiftModule);
    }

    public static IGiftPlugin.a proxyProvidePortalGiftFactory(PortalGiftModule portalGiftModule) {
        return (IGiftPlugin.a) ZeusTransformUtils.preCheckCast(d.a(portalGiftModule.a(), "Cannot return null from a non-@Nullable @Provides method"), IGiftPlugin.a.class, "com.byted.broadcast.lite");
    }
}
