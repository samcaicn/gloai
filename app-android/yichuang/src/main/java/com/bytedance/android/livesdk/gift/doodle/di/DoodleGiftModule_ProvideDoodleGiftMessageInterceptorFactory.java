package com.bytedance.android.livesdk.gift.doodle.di;

import com.bytedance.android.livesdk.message.c;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.internal.Factory;
import dagger.internal.d;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class DoodleGiftModule_ProvideDoodleGiftMessageInterceptorFactory implements Factory<c> {
    private final DoodleGiftModule module;

    public DoodleGiftModule_ProvideDoodleGiftMessageInterceptorFactory(DoodleGiftModule doodleGiftModule) {
        this.module = doodleGiftModule;
    }

    /* renamed from: get, reason: merged with bridge method [inline-methods] */
    public c m308get() {
        return provideInstance(this.module);
    }

    public static c provideInstance(DoodleGiftModule doodleGiftModule) {
        return proxyProvideDoodleGiftMessageInterceptor(doodleGiftModule);
    }

    public static DoodleGiftModule_ProvideDoodleGiftMessageInterceptorFactory create(DoodleGiftModule doodleGiftModule) {
        return new DoodleGiftModule_ProvideDoodleGiftMessageInterceptorFactory(doodleGiftModule);
    }

    public static c proxyProvideDoodleGiftMessageInterceptor(DoodleGiftModule doodleGiftModule) {
        return (c) ZeusTransformUtils.preCheckCast(d.a(doodleGiftModule.b(), "Cannot return null from a non-@Nullable @Provides method"), c.class, "com.byted.broadcast.lite");
    }
}
