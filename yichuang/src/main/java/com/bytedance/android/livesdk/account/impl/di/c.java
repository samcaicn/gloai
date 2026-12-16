package com.bytedance.android.livesdk.account.impl.di;

import com.bytedance.android.livesdk.account.impl.AuthAbilityService;
import com.bytedance.android.livesdk.account.impl.DouyinOpenSDKBrickModule;
import dagger.Component;
import javax.inject.Singleton;

/* compiled from: _DouyinOpenSDKComponent.java */
@Component(modules = {DouyinOpenSDKBrickModule.class})
@Singleton
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface c {
    void a(AuthAbilityService authAbilityService);
}
