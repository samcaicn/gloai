package com.bytedance.android.livesdk.broadcast.di;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.internal.Factory;
import dagger.internal.d;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class OpenBroadcastModule_ProvideOpenBroadcastServiceFactory implements Factory<com.bytedance.android.livesdk.z.a> {
    private final OpenBroadcastModule module;

    public OpenBroadcastModule_ProvideOpenBroadcastServiceFactory(OpenBroadcastModule openBroadcastModule) {
        this.module = openBroadcastModule;
    }

    /* renamed from: get, reason: merged with bridge method [inline-methods] */
    public com.bytedance.android.livesdk.z.a m75get() {
        return provideInstance(this.module);
    }

    public static com.bytedance.android.livesdk.z.a provideInstance(OpenBroadcastModule openBroadcastModule) {
        return proxyProvideOpenBroadcastService(openBroadcastModule);
    }

    public static OpenBroadcastModule_ProvideOpenBroadcastServiceFactory create(OpenBroadcastModule openBroadcastModule) {
        return new OpenBroadcastModule_ProvideOpenBroadcastServiceFactory(openBroadcastModule);
    }

    public static com.bytedance.android.livesdk.z.a proxyProvideOpenBroadcastService(OpenBroadcastModule openBroadcastModule) {
        return (com.bytedance.android.livesdk.z.a) ZeusTransformUtils.preCheckCast(d.a(openBroadcastModule.a(), "Cannot return null from a non-@Nullable @Provides method"), com.bytedance.android.livesdk.z.a.class, "com.byted.broadcast.lite");
    }
}
