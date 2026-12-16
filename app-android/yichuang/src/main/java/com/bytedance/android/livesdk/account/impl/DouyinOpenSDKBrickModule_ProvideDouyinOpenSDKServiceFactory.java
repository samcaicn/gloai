package com.bytedance.android.livesdk.account.impl;

import com.bytedance.android.livesdk.account.api.IAuthAbility;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.internal.Factory;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class DouyinOpenSDKBrickModule_ProvideDouyinOpenSDKServiceFactory implements Factory<IAuthAbility> {
    private final DouyinOpenSDKBrickModule module;

    public DouyinOpenSDKBrickModule_ProvideDouyinOpenSDKServiceFactory(DouyinOpenSDKBrickModule douyinOpenSDKBrickModule) {
        this.module = douyinOpenSDKBrickModule;
    }

    /* renamed from: get, reason: merged with bridge method [inline-methods] */
    public IAuthAbility m55get() {
        return provideInstance(this.module);
    }

    public static IAuthAbility provideInstance(DouyinOpenSDKBrickModule douyinOpenSDKBrickModule) {
        return proxyProvideDouyinOpenSDKService(douyinOpenSDKBrickModule);
    }

    public static DouyinOpenSDKBrickModule_ProvideDouyinOpenSDKServiceFactory create(DouyinOpenSDKBrickModule douyinOpenSDKBrickModule) {
        return new DouyinOpenSDKBrickModule_ProvideDouyinOpenSDKServiceFactory(douyinOpenSDKBrickModule);
    }

    public static IAuthAbility proxyProvideDouyinOpenSDKService(DouyinOpenSDKBrickModule douyinOpenSDKBrickModule) {
        return (IAuthAbility) ZeusTransformUtils.preCheckCast(dagger.internal.d.a(douyinOpenSDKBrickModule.a(), "Cannot return null from a non-@Nullable @Provides method"), IAuthAbility.class, "com.byted.broadcast.lite");
    }
}
