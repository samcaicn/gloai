package com.bytedance.android.livesdk.account.impl;

import com.bytedance.android.livesdk.account.api.IAuthAbility;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: AuthAbilityService_MembersInjector.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class a implements dagger.b<AuthAbilityService> {
    public static void a(AuthAbilityService authAbilityService, IAuthAbility iAuthAbility) {
        authAbilityService.douyinOpenSDKService = (IAuthAbility) ZeusTransformUtils.wrapperContextForParams(iAuthAbility, IAuthAbility.class, "com.byted.broadcast.lite");
    }
}
