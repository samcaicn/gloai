package com.bytedance.android.livesdk.account.impl.di;

import com.bytedance.android.livesdk.account.api.IAuthAbility;
import com.bytedance.android.livesdk.account.impl.AuthAbilityService;
import com.bytedance.android.livesdk.account.impl.DouyinOpenSDKBrickModule;
import com.bytedance.android.livesdk.account.impl.DouyinOpenSDKBrickModule_ProvideDouyinOpenSDKServiceFactory;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.internal.DoubleCheck;

/* compiled from: Dagger_DouyinOpenSDKComponent.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class a implements c {
    private javax.inject.a<IAuthAbility> a;

    private a(C0034a c0034a) {
        a(c0034a);
    }

    public static c a() {
        return new C0034a().a();
    }

    private void a(C0034a c0034a) {
        this.a = DoubleCheck.provider(DouyinOpenSDKBrickModule_ProvideDouyinOpenSDKServiceFactory.create(c0034a.a));
    }

    @Override // com.bytedance.android.livesdk.account.impl.di.c
    public void a(AuthAbilityService authAbilityService) {
        b(authAbilityService);
    }

    private AuthAbilityService b(AuthAbilityService authAbilityService) {
        com.bytedance.android.livesdk.account.impl.a.a(authAbilityService, (IAuthAbility) ZeusTransformUtils.preCheckCast(this.a.get(), IAuthAbility.class, "com.byted.broadcast.lite"));
        return authAbilityService;
    }

    /* compiled from: Dagger_DouyinOpenSDKComponent.java */
    /* renamed from: com.bytedance.android.livesdk.account.impl.a.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class C0034a {
        private DouyinOpenSDKBrickModule a;

        private C0034a() {
        }

        public c a() {
            if (this.a == null) {
                this.a = new DouyinOpenSDKBrickModule();
            }
            return new a(this);
        }
    }
}
