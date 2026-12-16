package com.bytedance.android.livesdk.di;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.internal.Factory;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class RoomManageModuleFallback_ProvideDummyBlockControllerFactoryFactory implements Factory<com.bytedance.android.livesdk.roommanage.a> {
    private final RoomManageModuleFallback module;

    public RoomManageModuleFallback_ProvideDummyBlockControllerFactoryFactory(RoomManageModuleFallback roomManageModuleFallback) {
        this.module = roomManageModuleFallback;
    }

    /* renamed from: get, reason: merged with bridge method [inline-methods] */
    public com.bytedance.android.livesdk.roommanage.a m227get() {
        return provideInstance(this.module);
    }

    public static com.bytedance.android.livesdk.roommanage.a provideInstance(RoomManageModuleFallback roomManageModuleFallback) {
        return proxyProvideDummyBlockControllerFactory(roomManageModuleFallback);
    }

    public static RoomManageModuleFallback_ProvideDummyBlockControllerFactoryFactory create(RoomManageModuleFallback roomManageModuleFallback) {
        return new RoomManageModuleFallback_ProvideDummyBlockControllerFactoryFactory(roomManageModuleFallback);
    }

    public static com.bytedance.android.livesdk.roommanage.a proxyProvideDummyBlockControllerFactory(RoomManageModuleFallback roomManageModuleFallback) {
        return (com.bytedance.android.livesdk.roommanage.a) ZeusTransformUtils.preCheckCast(dagger.internal.d.a(roomManageModuleFallback.a(), "Cannot return null from a non-@Nullable @Provides method"), com.bytedance.android.livesdk.roommanage.a.class, "com.byted.broadcast.lite");
    }
}
