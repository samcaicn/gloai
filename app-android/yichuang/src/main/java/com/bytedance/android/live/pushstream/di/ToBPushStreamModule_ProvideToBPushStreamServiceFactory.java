package com.bytedance.android.live.pushstream.di;

import com.bytedance.android.live.pushstream.IStreamToBService;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.internal.Factory;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ToBPushStreamModule_ProvideToBPushStreamServiceFactory implements Factory<IStreamToBService> {
    private final ToBPushStreamModule module;

    public ToBPushStreamModule_ProvideToBPushStreamServiceFactory(ToBPushStreamModule toBPushStreamModule) {
        this.module = toBPushStreamModule;
    }

    /* renamed from: get, reason: merged with bridge method [inline-methods] */
    public IStreamToBService m27get() {
        return provideInstance(this.module);
    }

    public static IStreamToBService provideInstance(ToBPushStreamModule toBPushStreamModule) {
        return proxyProvideToBPushStreamService(toBPushStreamModule);
    }

    public static ToBPushStreamModule_ProvideToBPushStreamServiceFactory create(ToBPushStreamModule toBPushStreamModule) {
        return new ToBPushStreamModule_ProvideToBPushStreamServiceFactory(toBPushStreamModule);
    }

    public static IStreamToBService proxyProvideToBPushStreamService(ToBPushStreamModule toBPushStreamModule) {
        return (IStreamToBService) ZeusTransformUtils.preCheckCast(dagger.internal.d.a(toBPushStreamModule.a(), "Cannot return null from a non-@Nullable @Provides method"), IStreamToBService.class, "com.byted.broadcast.lite");
    }
}
