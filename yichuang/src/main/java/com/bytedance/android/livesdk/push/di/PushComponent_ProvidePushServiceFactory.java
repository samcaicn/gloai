package com.bytedance.android.livesdk.push.di;

import com.bytedance.android.live.base.api.push.ILivePushWrapper;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.internal.Factory;
import dagger.internal.d;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class PushComponent_ProvidePushServiceFactory implements Factory<ILivePushWrapper> {
    private final PushComponent module;

    public PushComponent_ProvidePushServiceFactory(PushComponent pushComponent) {
        this.module = pushComponent;
    }

    /* renamed from: get, reason: merged with bridge method [inline-methods] */
    public ILivePushWrapper m15get() {
        return provideInstance(this.module);
    }

    public static ILivePushWrapper provideInstance(PushComponent pushComponent) {
        return proxyProvidePushService(pushComponent);
    }

    public static PushComponent_ProvidePushServiceFactory create(PushComponent pushComponent) {
        return new PushComponent_ProvidePushServiceFactory(pushComponent);
    }

    public static ILivePushWrapper proxyProvidePushService(PushComponent pushComponent) {
        return (ILivePushWrapper) ZeusTransformUtils.preCheckCast(d.a(pushComponent.a(), "Cannot return null from a non-@Nullable @Provides method"), ILivePushWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
