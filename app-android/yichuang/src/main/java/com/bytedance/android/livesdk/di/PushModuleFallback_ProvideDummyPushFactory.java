package com.bytedance.android.livesdk.di;

import com.bytedance.android.live.base.api.push.ILivePushWrapper;
import dagger.internal.Factory;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class PushModuleFallback_ProvideDummyPushFactory implements Factory<ILivePushWrapper> {
    private final PushModuleFallback module;

    public PushModuleFallback_ProvideDummyPushFactory(PushModuleFallback pushModuleFallback) {
        this.module = pushModuleFallback;
    }

    /* renamed from: get, reason: merged with bridge method [inline-methods] */
    public ILivePushWrapper m226get() {
        return provideInstance(this.module);
    }

    public static ILivePushWrapper provideInstance(PushModuleFallback pushModuleFallback) {
        return proxyProvideDummyPush(pushModuleFallback);
    }

    public static PushModuleFallback_ProvideDummyPushFactory create(PushModuleFallback pushModuleFallback) {
        return new PushModuleFallback_ProvideDummyPushFactory(pushModuleFallback);
    }

    public static ILivePushWrapper proxyProvideDummyPush(PushModuleFallback pushModuleFallback) {
        return pushModuleFallback.a();
    }
}
