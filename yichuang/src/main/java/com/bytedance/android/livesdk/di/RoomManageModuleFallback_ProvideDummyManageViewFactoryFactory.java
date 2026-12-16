package com.bytedance.android.livesdk.di;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.internal.Factory;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class RoomManageModuleFallback_ProvideDummyManageViewFactoryFactory implements Factory<com.bytedance.android.livesdk.roommanage.g> {
    private final RoomManageModuleFallback module;

    public RoomManageModuleFallback_ProvideDummyManageViewFactoryFactory(RoomManageModuleFallback roomManageModuleFallback) {
        this.module = roomManageModuleFallback;
    }

    /* renamed from: get, reason: merged with bridge method [inline-methods] */
    public com.bytedance.android.livesdk.roommanage.g m228get() {
        return provideInstance(this.module);
    }

    public static com.bytedance.android.livesdk.roommanage.g provideInstance(RoomManageModuleFallback roomManageModuleFallback) {
        return proxyProvideDummyManageViewFactory(roomManageModuleFallback);
    }

    public static RoomManageModuleFallback_ProvideDummyManageViewFactoryFactory create(RoomManageModuleFallback roomManageModuleFallback) {
        return new RoomManageModuleFallback_ProvideDummyManageViewFactoryFactory(roomManageModuleFallback);
    }

    public static com.bytedance.android.livesdk.roommanage.g proxyProvideDummyManageViewFactory(RoomManageModuleFallback roomManageModuleFallback) {
        return (com.bytedance.android.livesdk.roommanage.g) ZeusTransformUtils.preCheckCast(dagger.internal.d.a(roomManageModuleFallback.b(), "Cannot return null from a non-@Nullable @Provides method"), com.bytedance.android.livesdk.roommanage.g.class, "com.byted.broadcast.lite");
    }
}
