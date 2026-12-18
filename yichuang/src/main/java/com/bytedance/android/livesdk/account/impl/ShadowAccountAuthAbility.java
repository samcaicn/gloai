package com.bytedance.android.livesdk.account.impl;

import android.app.Activity;
import android.content.Context;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.livehostapi.platform.IHostTokenInjectionAuthWrapper;
import com.bytedance.android.livehostapi.platform.IHostTokenRevokeHandler;
import com.bytedance.android.livehostapi.platform.IHostUser;
import com.bytedance.android.livehostapi.platform.TokenInfoWrapper;
import com.bytedance.android.livehostapi.platform.TokenRefreshCallbackWrapper;
import com.bytedance.android.livesdk.account.api.AuthScope;
import com.bytedance.android.livesdk.account.api.IAuthAbility;
import com.bytedance.android.livesdk.account.api.IAuthAbilityWrapper;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.user.LoginParams;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.ak;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;

/* compiled from: ShadowAccountAuthAbility.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\t\u001a\u00020\nH\u0016J\n\u0010\u000b\u001a\u0004\u0018\u00010\u0006H\u0016J\n\u0010\f\u001a\u0004\u0018\u00010\u0006H\u0016J\n\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\nH\u0016J\b\u0010\u0014\u001a\u00020\nH\u0016J.\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001d\u001a\u00020\nH\u0016J<\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00160$2\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u00160&H\u0016J\b\u0010(\u001a\u00020\u0016H\u0016J\b\u0010)\u001a\u00020\nH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006*"}, d2 = {"Lcom/bytedance/android/livesdk/account/impl/ShadowAccountAuthAbility;", "Lcom/bytedance/android/livesdk/account/api/IAuthAbilityWrapper;", "host", "Lcom/bytedance/android/livehostapi/platform/IHostTokenInjectionAuthWrapper;", "(Lcom/bytedance/android/livehostapi/platform/IHostTokenInjectionAuthWrapper;)V", "TAG", "", "getHost", "()Lcom/bytedance/android/livehostapi/platform/IHostTokenInjectionAuthWrapper;", "enableRevokeAuthorizationInRoom", "", "getAccessToken", "getOpenId", "getTokenInfo", "Lcom/bytedance/android/livehostapi/platform/TokenInfoWrapper;", "getUserCenter", "Lcom/bytedance/android/livesdk/user/IUserCenter;", "hostUser", "Lcom/bytedance/android/livehostapi/platform/IHostUser;", "hostIsLogin", "interceptEnterRoom", "requestRefresh", "", "authScope", "Lcom/bytedance/android/livesdk/account/api/AuthScope;", "callback", "Lcom/bytedance/android/livesdk/account/api/IAuthAbility$RefreshCallback;", "activity", "Landroid/app/Activity;", "forceNewToken", "requestUserLogIn", "context", "Landroid/content/Context;", "loginParams", "Lcom/bytedance/android/livesdk/user/LoginParams;", "onSuccess", "Lkotlin/Function0;", "onFailed", "Lkotlin/Function1;", "", "revokeAuthorization", "shouldTreatAsLoggedIn", "account-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.account.impl.f, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ShadowAccountAuthAbility implements IAuthAbilityWrapper {
    private final String a;
    private final IHostTokenInjectionAuthWrapper b;

    public ShadowAccountAuthAbility(IHostTokenInjectionAuthWrapper iHostTokenInjectionAuthWrapper) {
        IHostTokenInjectionAuthWrapper iHostTokenInjectionAuthWrapper2 = (IHostTokenInjectionAuthWrapper) ZeusTransformUtils.wrapperContextForParams(iHostTokenInjectionAuthWrapper, IHostTokenInjectionAuthWrapper.class, "com.byted.broadcast.lite");
        l.d(iHostTokenInjectionAuthWrapper2, "host");
        this.b = iHostTokenInjectionAuthWrapper2;
        this.a = "AuthLogger";
    }

    @Override // com.bytedance.android.livesdk.account.api.IAuthAbilityWrapper
    public TokenInfoWrapper getTokenInfo() {
        return this.b.getTokenInfo();
    }

    @Override // com.bytedance.android.livesdk.account.api.IAuthAbility
    public com.bytedance.android.livesdk.user.f getUserCenter(IHostUser iHostUser) {
        IHostUser iHostUser2 = (IHostUser) ZeusTransformUtils.wrapperContextForParams(iHostUser, IHostUser.class, "com.byted.broadcast.lite");
        l.d(iHostUser2, "hostUser");
        return (com.bytedance.android.livesdk.user.f) ZeusTransformUtils.preCheckCast(new com.bytedance.android.livesdk.user.l(iHostUser2), com.bytedance.android.livesdk.user.f.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.account.api.IAuthAbility
    public String getAccessToken() {
        TokenInfoWrapper tokenInfo = this.b.getTokenInfo();
        if (tokenInfo != null) {
            return tokenInfo.getAccessToken();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.account.api.IAuthAbility
    public String getOpenId() {
        TokenInfoWrapper tokenInfo = this.b.getTokenInfo();
        if (tokenInfo != null) {
            return tokenInfo.getOpenId();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.account.api.IAuthAbility
    public void requestRefresh(AuthScope authScope, IAuthAbility.a aVar, Activity activity, boolean z) {
        IAuthAbility.a aVar2 = (IAuthAbility.a) ZeusTransformUtils.wrapperContextForParams(aVar, IAuthAbility.a.class, "com.byted.broadcast.lite");
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        HashMap hashMap = new HashMap();
        SettingKey<Boolean> settingKey = LiveConfigSettingKeys.LIVE_SAAS_BROADCAST_FUSION_ENABLE;
        l.b(settingKey, "LiveConfigSettingKeys.LI…S_BROADCAST_FUSION_ENABLE");
        Object value = settingKey.getValue();
        l.b(value, "LiveConfigSettingKeys.LI…DCAST_FUSION_ENABLE.value");
        if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            hashMap.put("enable_fusion_auth", "true");
        }
        IHostTokenInjectionAuthWrapper iHostTokenInjectionAuthWrapper = this.b;
        iHostTokenInjectionAuthWrapper.onTokenInvalid(iHostTokenInjectionAuthWrapper.getTokenInfo(), (TokenRefreshCallbackWrapper) ZeusTransformUtils.preCheckCast(new a(aVar2), TokenRefreshCallbackWrapper.class, "com.byted.broadcast.lite"), activity2, (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: ShadowAccountAuthAbility.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"com/bytedance/android/livesdk/account/impl/ShadowAccountAuthAbility$requestRefresh$1", "Lcom/bytedance/android/livehostapi/platform/TokenRefreshCallbackWrapper;", "onFailed", "", "throwable", "", "onSuccess", "tokenInfo", "Lcom/bytedance/android/livehostapi/platform/TokenInfoWrapper;", "account-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.account.impl.f$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements TokenRefreshCallbackWrapper {
        final /* synthetic */ IAuthAbility.a a;

        a(IAuthAbility.a aVar) {
            this.a = (IAuthAbility.a) ZeusTransformUtils.wrapperContextForParams(aVar, IAuthAbility.a.class, "com.byted.broadcast.lite");
        }

        @Override // com.bytedance.android.livehostapi.platform.TokenRefreshCallbackWrapper
        public void onSuccess(TokenInfoWrapper tokenInfo) {
            l.d(tokenInfo, "tokenInfo");
            IAuthAbility.a aVar = this.a;
            if (aVar != null) {
                String accessToken = tokenInfo.getAccessToken();
                l.b(accessToken, "tokenInfo.accessToken");
                aVar.a(accessToken);
            }
        }

        @Override // com.bytedance.android.livehostapi.platform.TokenRefreshCallbackWrapper
        public void onFailed(Throwable throwable) {
            l.d(throwable, "throwable");
            IAuthAbility.a aVar = this.a;
            if (aVar != null) {
                aVar.a(throwable);
            }
        }
    }

    @Override // com.bytedance.android.livesdk.account.api.IAuthAbility
    public boolean shouldTreatAsLoggedIn() {
        TokenInfoWrapper tokenInfo = this.b.getTokenInfo();
        if (tokenInfo == null) {
            com.bytedance.android.live.core.b_.a.c(this.a, "token is null");
        } else {
            String accessToken = tokenInfo.getAccessToken();
            l.b(accessToken, "tokenInfo.accessToken");
            r1 = ((CharSequence) ZeusTransformUtils.preCheckCast(accessToken, CharSequence.class, "com.byted.broadcast.lite")).length() > 0;
            com.bytedance.android.live.core.b_.a.c(this.a, "tokenNotEmpty:" + r1 + ' ');
        }
        return r1;
    }

    @Override // com.bytedance.android.livesdk.account.api.IAuthAbility
    public void requestUserLogIn(Context context, LoginParams loginParams, Function0<ab> onSuccess, Function1<? super Throwable, ab> onFailed) {
        Map<String, String> a2;
        String b2;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        Function0 function0 = (Function0) ZeusTransformUtils.wrapperContextForParams(onSuccess, Function0.class, "com.byted.broadcast.lite");
        Function1 function1 = (Function1) ZeusTransformUtils.wrapperContextForParams(onFailed, Function1.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(function0, "onSuccess");
        l.d(function1, "onFailed");
        TokenInfoWrapper tokenInfo = this.b.getTokenInfo();
        if (loginParams != null && (b2 = loginParams.b()) != null && ay.a(b2, new Object[]{"guide", "broadcast_force_login"})) {
            tokenInfo = com.bytedance.android.livesdk.account.api.c.a();
        }
        if (ZeusTransformUtils.instanceOf(context2, Activity.class)) {
            if (loginParams == null || (a2 = com.bytedance.android.livesdk.account.impl.b.a.a(loginParams)) == null) {
                a2 = ak.a();
            }
            this.b.onTokenInvalid(tokenInfo, (TokenRefreshCallbackWrapper) ZeusTransformUtils.preCheckCast(new b(function0, function1), TokenRefreshCallbackWrapper.class, "com.byted.broadcast.lite"), (Activity) ZeusTransformUtils.preCheckCast(context2, Activity.class, "com.byted.broadcast.lite"), a2);
        }
    }

    /* compiled from: ShadowAccountAuthAbility.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"com/bytedance/android/livesdk/account/impl/ShadowAccountAuthAbility$requestUserLogIn$1", "Lcom/bytedance/android/livehostapi/platform/TokenRefreshCallbackWrapper;", "onFailed", "", "throwable", "", "onSuccess", "tokenInfo", "Lcom/bytedance/android/livehostapi/platform/TokenInfoWrapper;", "account-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.account.impl.f$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements TokenRefreshCallbackWrapper {
        final /* synthetic */ Function0 a;
        final /* synthetic */ Function1 b;

        b(Function0 function0, Function1 function1) {
            Function0 function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
            Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
            this.a = function02;
            this.b = function12;
        }

        @Override // com.bytedance.android.livehostapi.platform.TokenRefreshCallbackWrapper
        public void onSuccess(TokenInfoWrapper tokenInfo) {
            l.d(tokenInfo, "tokenInfo");
            this.a.invoke();
        }

        @Override // com.bytedance.android.livehostapi.platform.TokenRefreshCallbackWrapper
        public void onFailed(Throwable throwable) {
            l.d(throwable, "throwable");
            try {
                this.b.invoke(throwable);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    @Override // com.bytedance.android.livesdk.account.api.IAuthAbility
    public boolean interceptEnterRoom() {
        return !this.b.isLogin();
    }

    @Override // com.bytedance.android.livesdk.account.api.IAuthAbility
    public boolean hostIsLogin() {
        return this.b.isLogin();
    }

    @Override // com.bytedance.android.livesdk.account.api.IAuthAbility
    public boolean enableRevokeAuthorizationInRoom() {
        return ZeusTransformUtils.instanceOf(this.b, IHostTokenRevokeHandler.class);
    }

    @Override // com.bytedance.android.livesdk.account.api.IAuthAbility
    public void revokeAuthorization() {
        IHostTokenInjectionAuthWrapper iHostTokenInjectionAuthWrapper = this.b;
        if (!ZeusTransformUtils.instanceOf(iHostTokenInjectionAuthWrapper, IHostTokenRevokeHandler.class)) {
            iHostTokenInjectionAuthWrapper = null;
        }
        IHostTokenRevokeHandler iHostTokenRevokeHandler = (IHostTokenRevokeHandler) ZeusTransformUtils.preCheckCast(iHostTokenInjectionAuthWrapper, IHostTokenRevokeHandler.class, "com.byted.broadcast.lite");
        if (iHostTokenRevokeHandler != null) {
            iHostTokenRevokeHandler.revokeToken(this.b.getTokenInfo());
        }
    }
}
