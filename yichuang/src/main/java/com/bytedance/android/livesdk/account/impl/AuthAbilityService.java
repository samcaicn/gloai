package com.bytedance.android.livesdk.account.impl;

import android.app.Activity;
import android.content.Context;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.saas.middleware.BDLiveSdk;
import com.bytedance.android.live.saas.middleware.login.ILogin;
import com.bytedance.android.livehostapi.TTLiveSDK;
import com.bytedance.android.livehostapi.platform.IHostAccountAuth;
import com.bytedance.android.livehostapi.platform.IHostTokenInjectionAuthWrapper;
import com.bytedance.android.livehostapi.platform.IHostUser;
import com.bytedance.android.livehostapi.platform.TokenInfoWrapper;
import com.bytedance.android.livesdk.account.api.AuthScope;
import com.bytedance.android.livesdk.account.api.IAuthAbility;
import com.bytedance.android.livesdk.account.api.IAuthAbilityWrapper;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.user.LoginParams;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.u;

/* compiled from: AuthAbilityService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\b\u0017\u0018\u0000 ,2\u00020\u0001:\u0001,B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\n\u001a\u00020\u000bH\u0016J\n\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\n\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016J\n\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u000bH\u0016J\b\u0010\u0016\u001a\u00020\u000bH\u0016J.\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001f\u001a\u00020\u000bH\u0016J<\u0010 \u001a\u00020\u00182\u0006\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00180&2\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u00180(H\u0016J\b\u0010*\u001a\u00020\u0018H\u0016J\b\u0010+\u001a\u00020\u000bH\u0016R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/bytedance/android/livesdk/account/impl/AuthAbilityService;", "Lcom/bytedance/android/livesdk/account/api/IAuthAbilityWrapper;", "()V", "douyinOpenSDKService", "Lcom/bytedance/android/livesdk/account/api/IAuthAbility;", "getDouyinOpenSDKService", "()Lcom/bytedance/android/livesdk/account/api/IAuthAbility;", "setDouyinOpenSDKService", "(Lcom/bytedance/android/livesdk/account/api/IAuthAbility;)V", "realImpl", "enableRevokeAuthorizationInRoom", "", "getAccessToken", "", "getOpenId", "getTokenInfo", "Lcom/bytedance/android/livehostapi/platform/TokenInfoWrapper;", "getUserCenter", "Lcom/bytedance/android/livesdk/user/IUserCenter;", "hostUser", "Lcom/bytedance/android/livehostapi/platform/IHostUser;", "hostIsLogin", "interceptEnterRoom", "requestRefresh", "", "authScope", "Lcom/bytedance/android/livesdk/account/api/AuthScope;", "callback", "Lcom/bytedance/android/livesdk/account/api/IAuthAbility$RefreshCallback;", "activity", "Landroid/app/Activity;", "forceNewToken", "requestUserLogIn", "context", "Landroid/content/Context;", "loginParams", "Lcom/bytedance/android/livesdk/user/LoginParams;", "onSuccess", "Lkotlin/Function0;", "onFailed", "Lkotlin/Function1;", "", "revokeAuthorization", "shouldTreatAsLoggedIn", "Companion", "account-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class AuthAbilityService implements IAuthAbilityWrapper {
    private static final com.bytedance.android.livesdk.account.impl.di.c diComponent;

    @Inject
    public IAuthAbility douyinOpenSDKService;
    private IAuthAbility realImpl;

    /* compiled from: AuthAbilityService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b extends m implements Function0<ab> {
        final /* synthetic */ AuthAbilityService a;
        final /* synthetic */ Function0 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(AuthAbilityService authAbilityService, Function0 function0) {
            super(0);
            Function0 function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
            this.a = authAbilityService;
            this.b = function02;
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            ILogin iLogin = (ILogin) ZeusTransformUtils.preCheckCast(BDLiveSdk.getImp(ILogin.class), ILogin.class, "com.byted.broadcast.lite");
            if (iLogin != null) {
                iLogin.updateCurrentAuthUserOpenId(this.a.getOpenId());
            }
            this.b.invoke();
        }
    }

    public AuthAbilityService() {
        com.bytedance.android.live.m.e.a((Class<IService>) IAuthAbility.class, (IService) ZeusTransformUtils.preCheckCast(this, IService.class, "com.byted.broadcast.lite"));
        if (TTLiveSDK.hostService().douyinOpenSDKAuth() != null) {
            diComponent.a(this);
            IAuthAbility iAuthAbility = this.douyinOpenSDKService;
            if (iAuthAbility == null) {
                l.c("douyinOpenSDKService");
            }
            this.realImpl = iAuthAbility;
        }
        IHostAccountAuth account = TTLiveSDK.hostService().account();
        if (account != null) {
            this.realImpl = (IAuthAbility) ZeusTransformUtils.preCheckCast(new BindAccountAuthAbility(account), IAuthAbility.class, "com.byted.broadcast.lite");
        }
        IHostTokenInjectionAuthWrapper injectAccount = TTLiveSDK.hostService().injectAccount();
        if (injectAccount != null) {
            this.realImpl = (IAuthAbility) ZeusTransformUtils.preCheckCast(new ShadowAccountAuthAbility(injectAccount), IAuthAbility.class, "com.byted.broadcast.lite");
        }
    }

    static {
        com.bytedance.android.livesdk.account.impl.di.c a = com.bytedance.android.livesdk.account.impl.di.a.a();
        l.b(a, "Dagger_DouyinOpenSDKComponent.create()");
        diComponent = a;
    }

    public final IAuthAbility getDouyinOpenSDKService() {
        IAuthAbility iAuthAbility = this.douyinOpenSDKService;
        if (iAuthAbility == null) {
            l.c("douyinOpenSDKService");
        }
        return iAuthAbility;
    }

    public final void setDouyinOpenSDKService(IAuthAbility iAuthAbility) {
        IAuthAbility iAuthAbility2 = (IAuthAbility) ZeusTransformUtils.wrapperContextForParams(iAuthAbility, IAuthAbility.class, "com.byted.broadcast.lite");
        l.d(iAuthAbility2, "<set-?>");
        this.douyinOpenSDKService = iAuthAbility2;
    }

    @Override // com.bytedance.android.livesdk.account.api.IAuthAbilityWrapper
    public TokenInfoWrapper getTokenInfo() {
        IAuthAbility iAuthAbility = this.realImpl;
        if (iAuthAbility == null) {
            l.c("realImpl");
        }
        if (!ZeusTransformUtils.instanceOf(iAuthAbility, IAuthAbilityWrapper.class)) {
            return null;
        }
        IAuthAbility iAuthAbility2 = this.realImpl;
        if (iAuthAbility2 == null) {
            l.c("realImpl");
        }
        if (iAuthAbility2 != null) {
            return ((IAuthAbilityWrapper) ZeusTransformUtils.preCheckCast(iAuthAbility2, IAuthAbilityWrapper.class, "com.byted.broadcast.lite")).getTokenInfo();
        }
        throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.account.api.IAuthAbilityWrapper");
    }

    @Override // com.bytedance.android.livesdk.account.api.IAuthAbility
    public com.bytedance.android.livesdk.user.f getUserCenter(IHostUser iHostUser) {
        IHostUser iHostUser2 = (IHostUser) ZeusTransformUtils.wrapperContextForParams(iHostUser, IHostUser.class, "com.byted.broadcast.lite");
        l.d(iHostUser2, "hostUser");
        return (com.bytedance.android.livesdk.user.f) ZeusTransformUtils.preCheckCast(new com.bytedance.android.livesdk.user.l(iHostUser2), com.bytedance.android.livesdk.user.f.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.account.api.IAuthAbility
    public String getAccessToken() {
        IAuthAbility iAuthAbility = this.realImpl;
        if (iAuthAbility == null) {
            l.c("realImpl");
        }
        return iAuthAbility.getAccessToken();
    }

    @Override // com.bytedance.android.livesdk.account.api.IAuthAbility
    public String getOpenId() {
        IAuthAbility iAuthAbility = this.realImpl;
        if (iAuthAbility == null) {
            l.c("realImpl");
        }
        return iAuthAbility.getOpenId();
    }

    @Override // com.bytedance.android.livesdk.account.api.IAuthAbility
    public void requestRefresh(AuthScope authScope, IAuthAbility.a aVar, Activity activity, boolean z) {
        IAuthAbility.a aVar2 = (IAuthAbility.a) ZeusTransformUtils.wrapperContextForParams(aVar, IAuthAbility.a.class, "com.byted.broadcast.lite");
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        ILogin iLogin = (ILogin) ZeusTransformUtils.preCheckCast(BDLiveSdk.getImp(ILogin.class), ILogin.class, "com.byted.broadcast.lite");
        if (iLogin != null) {
            iLogin.updateCurrentAuthUserOpenId("");
        }
        IAuthAbility iAuthAbility = this.realImpl;
        if (iAuthAbility == null) {
            l.c("realImpl");
        }
        iAuthAbility.requestRefresh(authScope, aVar2, activity2, z);
    }

    @Override // com.bytedance.android.livesdk.account.api.IAuthAbility
    public boolean shouldTreatAsLoggedIn() {
        IAuthAbility iAuthAbility = this.realImpl;
        if (iAuthAbility == null) {
            l.c("realImpl");
        }
        return iAuthAbility.shouldTreatAsLoggedIn();
    }

    @Override // com.bytedance.android.livesdk.account.api.IAuthAbility
    public void requestUserLogIn(Context context, LoginParams loginParams, Function0<ab> onSuccess, Function1<? super Throwable, ab> onFailed) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        Function0 function0 = (Function0) ZeusTransformUtils.wrapperContextForParams(onSuccess, Function0.class, "com.byted.broadcast.lite");
        Function1<? super Throwable, ab> function1 = (Function1) ZeusTransformUtils.wrapperContextForParams(onFailed, Function1.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(function0, "onSuccess");
        l.d(function1, "onFailed");
        ILogin iLogin = (ILogin) ZeusTransformUtils.preCheckCast(BDLiveSdk.getImp(ILogin.class), ILogin.class, "com.byted.broadcast.lite");
        if (iLogin != null) {
            iLogin.updateCurrentAuthUserOpenId("");
        }
        IAuthAbility iAuthAbility = this.realImpl;
        if (iAuthAbility == null) {
            l.c("realImpl");
        }
        iAuthAbility.requestUserLogIn(context2, loginParams, (Function0) ZeusTransformUtils.preCheckCast(new b(this, function0), Function0.class, "com.byted.broadcast.lite"), function1);
    }

    @Override // com.bytedance.android.livesdk.account.api.IAuthAbility
    public boolean interceptEnterRoom() {
        IAuthAbility iAuthAbility = this.realImpl;
        if (iAuthAbility == null) {
            l.c("realImpl");
        }
        return iAuthAbility.interceptEnterRoom();
    }

    @Override // com.bytedance.android.livesdk.account.api.IAuthAbility
    public boolean hostIsLogin() {
        IAuthAbility iAuthAbility = this.realImpl;
        if (iAuthAbility == null) {
            l.c("realImpl");
        }
        return iAuthAbility.hostIsLogin();
    }

    @Override // com.bytedance.android.livesdk.account.api.IAuthAbility
    public boolean enableRevokeAuthorizationInRoom() {
        IAuthAbility iAuthAbility = this.realImpl;
        if (iAuthAbility == null) {
            l.c("realImpl");
        }
        return iAuthAbility.enableRevokeAuthorizationInRoom();
    }

    @Override // com.bytedance.android.livesdk.account.api.IAuthAbility
    public void revokeAuthorization() {
        IAuthAbility iAuthAbility = this.realImpl;
        if (iAuthAbility == null) {
            l.c("realImpl");
        }
        iAuthAbility.revokeAuthorization();
    }
}
