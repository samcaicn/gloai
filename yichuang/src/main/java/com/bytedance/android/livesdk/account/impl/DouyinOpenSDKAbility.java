package com.bytedance.android.livesdk.account.impl;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.live.base.model.user.h;
import com.bytedance.android.livehostapi.TTLiveSDK;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livehostapi.platform.IHostDouyinOpenSDKAuth;
import com.bytedance.android.livehostapi.platform.IHostUser;
import com.bytedance.android.livehostapi.platform.depend.user.ILoginCallback;
import com.bytedance.android.livesdk.account.api.AuthScope;
import com.bytedance.android.livesdk.account.api.IAuthAbility;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.user.LoginParams;
import com.bytedance.sdk.open.aweme.authorize.model.Authorization;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: DouyinOpenSDKAbility.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 62\u00020\u0001:\u00016B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0010\u001a\u00020\u0011H\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0016J*\u0010\u0014\u001a\u00020\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00180\u001aH\u0002J\n\u0010\u001c\u001a\u0004\u0018\u00010\u000bH\u0016J\u001a\u0010\u001d\u001a\u00020\u00182\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u0006\u0010 \u001a\u00020!H\u0002J\n\u0010\"\u001a\u0004\u0018\u00010\u000bH\u0016J\u0010\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0016J\b\u0010'\u001a\u00020\u0013H\u0016J\b\u0010(\u001a\u00020\u0013H\u0016J\"\u0010)\u001a\u00020\u00182\u0006\u0010*\u001a\u00020+2\u0006\u0010 \u001a\u00020!2\b\u0010,\u001a\u0004\u0018\u00010\u001fH\u0002J.\u0010-\u001a\u00020\u00182\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010 \u001a\u0004\u0018\u00010!2\u0006\u0010.\u001a\u00020\u0013H\u0016J<\u0010/\u001a\u00020\u00182\u0006\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u0001032\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00180\u001aH\u0016J\b\u00104\u001a\u00020\u0018H\u0016J\b\u00105\u001a\u00020\u0013H\u0016R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR \u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u00067"}, d2 = {"Lcom/bytedance/android/livesdk/account/impl/DouyinOpenSDKAbility;", "Lcom/bytedance/android/livesdk/account/api/IAuthAbility;", "()V", "callback", "Lcom/bytedance/android/livesdk/account/api/IAuthAbility$RefreshCallback;", "getCallback", "()Lcom/bytedance/android/livesdk/account/api/IAuthAbility$RefreshCallback;", "setCallback", "(Lcom/bytedance/android/livesdk/account/api/IAuthAbility$RefreshCallback;)V", "updateAccessCodeCallback", "Lcom/bytedance/android/livehostapi/platform/IHostDouyinOpenSDKAuth$Callback;", "", "getUpdateAccessCodeCallback", "()Lcom/bytedance/android/livehostapi/platform/IHostDouyinOpenSDKAuth$Callback;", "setUpdateAccessCodeCallback", "(Lcom/bytedance/android/livehostapi/platform/IHostDouyinOpenSDKAuth$Callback;)V", "broadcastExtras", "Landroid/os/Bundle;", "enableRevokeAuthorizationInRoom", "", "generateCallBackFromLambda", "Lcom/bytedance/android/livehostapi/platform/depend/user/ILoginCallback;", "onSuccess", "Lkotlin/Function0;", "", "onFailed", "Lkotlin/Function1;", "", "getAccessToken", "getAccessTokenAsync", "authScope", "Lcom/bytedance/android/livesdk/account/api/AuthScope;", "activity", "Landroid/app/Activity;", "getOpenId", "getUserCenter", "Lcom/bytedance/android/livesdk/user/IUserCenter;", "hostUser", "Lcom/bytedance/android/livehostapi/platform/IHostUser;", "hostIsLogin", "interceptEnterRoom", "openDouyinAndBind", "douyinAuth", "Lcom/bytedance/android/livehostapi/platform/IHostDouyinOpenSDKAuth;", "scope", "requestRefresh", "forceNewToken", "requestUserLogIn", "context", "Landroid/content/Context;", "loginParams", "Lcom/bytedance/android/livesdk/user/LoginParams;", "revokeAuthorization", "shouldTreatAsLoggedIn", "Companion", "account-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.account.impl.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class DouyinOpenSDKAbility implements IAuthAbility {
    public static final a a = new a(null);
    private IAuthAbility.a b;
    private IHostDouyinOpenSDKAuth.Callback<String> c = (IHostDouyinOpenSDKAuth.Callback) ZeusTransformUtils.preCheckCast(new e(), IHostDouyinOpenSDKAuth.Callback.class, "com.byted.broadcast.lite");

    @Override // com.bytedance.android.livesdk.account.api.IAuthAbility
    public boolean enableRevokeAuthorizationInRoom() {
        return false;
    }

    @Override // com.bytedance.android.livesdk.account.api.IAuthAbility
    public String getOpenId() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.account.api.IAuthAbility
    public boolean interceptEnterRoom() {
        return false;
    }

    @Override // com.bytedance.android.livesdk.account.api.IAuthAbility
    public void revokeAuthorization() {
    }

    public static final /* synthetic */ void a(DouyinOpenSDKAbility douyinOpenSDKAbility, IHostDouyinOpenSDKAuth iHostDouyinOpenSDKAuth, Activity activity, AuthScope authScope) {
        douyinOpenSDKAbility.a((IHostDouyinOpenSDKAuth) ZeusTransformUtils.wrapperContextForParams(iHostDouyinOpenSDKAuth, IHostDouyinOpenSDKAuth.class, "com.byted.broadcast.lite"), (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"), authScope);
    }

    public static final /* synthetic */ void a(DouyinOpenSDKAbility douyinOpenSDKAbility, AuthScope authScope, Activity activity) {
        douyinOpenSDKAbility.a(authScope, (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"));
    }

    /* renamed from: a, reason: from getter */
    public final IAuthAbility.a getB() {
        return this.b;
    }

    public final void a(IAuthAbility.a aVar) {
        this.b = (IAuthAbility.a) ZeusTransformUtils.wrapperContextForParams(aVar, IAuthAbility.a.class, "com.byted.broadcast.lite");
    }

    /* compiled from: DouyinOpenSDKAbility.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\t"}, d2 = {"com/bytedance/android/livesdk/account/impl/DouyinOpenSDKAbility$updateAccessCodeCallback$1", "Lcom/bytedance/android/livehostapi/platform/IHostDouyinOpenSDKAuth$Callback;", "", "onFailed", "", "throwable", "", "onSuccess", "param", "account-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.account.impl.c$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e implements IHostDouyinOpenSDKAuth.Callback<String> {
        e() {
        }

        @Override // com.bytedance.android.livehostapi.platform.IHostDouyinOpenSDKAuth.Callback
        public /* synthetic */ void onSuccess(String str) {
            a((String) ZeusTransformUtils.preCheckCast(str, String.class, "com.byted.broadcast.lite"));
        }

        public void a(String str) {
            l.d(str, "param");
            IAuthAbility.a b = DouyinOpenSDKAbility.this.getB();
            if (b != null) {
                b.a(str);
            }
        }

        @Override // com.bytedance.android.livehostapi.platform.IHostDouyinOpenSDKAuth.Callback
        public void onFailed(Throwable throwable) {
            IAuthAbility.a b = DouyinOpenSDKAbility.this.getB();
            if (b != null) {
                b.a(throwable);
            }
        }
    }

    public final IHostDouyinOpenSDKAuth.Callback<String> b() {
        return this.c;
    }

    @Override // com.bytedance.android.livesdk.account.api.IAuthAbility
    public com.bytedance.android.livesdk.user.f getUserCenter(IHostUser iHostUser) {
        IHostUser iHostUser2 = (IHostUser) ZeusTransformUtils.wrapperContextForParams(iHostUser, IHostUser.class, "com.byted.broadcast.lite");
        l.d(iHostUser2, "hostUser");
        return (com.bytedance.android.livesdk.user.f) ZeusTransformUtils.preCheckCast(new com.bytedance.android.livesdk.user.l(iHostUser2), com.bytedance.android.livesdk.user.f.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.account.api.IAuthAbility
    public String getAccessToken() {
        IHostDouyinOpenSDKAuth douyinOpenSDKAuth = TTLiveSDK.hostService().douyinOpenSDKAuth();
        if (douyinOpenSDKAuth != null) {
            return douyinOpenSDKAuth.getAccessToken();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.account.api.IAuthAbility
    public void requestRefresh(AuthScope authScope, IAuthAbility.a aVar, Activity activity, boolean z) {
        IAuthAbility.a aVar2 = (IAuthAbility.a) ZeusTransformUtils.wrapperContextForParams(aVar, IAuthAbility.a.class, "com.byted.broadcast.lite");
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        this.b = aVar2;
        if (activity2 != null) {
            if (z) {
                IHostDouyinOpenSDKAuth douyinOpenSDKAuth = TTLiveSDK.hostService().douyinOpenSDKAuth();
                if (douyinOpenSDKAuth != null) {
                    a(douyinOpenSDKAuth, activity2, authScope);
                    return;
                }
                return;
            }
            IHostDouyinOpenSDKAuth douyinOpenSDKAuth2 = TTLiveSDK.hostService().douyinOpenSDKAuth();
            if (douyinOpenSDKAuth2 != null && !douyinOpenSDKAuth2.isLogin()) {
                IHostDouyinOpenSDKAuth douyinOpenSDKAuth3 = TTLiveSDK.hostService().douyinOpenSDKAuth();
                if (douyinOpenSDKAuth3 != null) {
                    douyinOpenSDKAuth3.login((Context) ZeusTransformUtils.preCheckCast(activity2, Context.class, "com.byted.broadcast.lite"), (ILoginCallback) ZeusTransformUtils.preCheckCast(new d(this, z, activity2, authScope), ILoginCallback.class, "com.byted.broadcast.lite"));
                    return;
                }
                return;
            }
            a(authScope, activity2);
        }
    }

    /* compiled from: DouyinOpenSDKAbility.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\t¸\u0006\u0000"}, d2 = {"com/bytedance/android/livesdk/account/impl/DouyinOpenSDKAbility$requestRefresh$1$2", "Lcom/bytedance/android/livehostapi/platform/depend/user/ILoginCallback;", "onCancel", "", "throwable", "", "onSuccess", "user", "Lcom/bytedance/android/live/base/model/user/IUser;", "account-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.account.impl.c$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d implements ILoginCallback {
        final /* synthetic */ DouyinOpenSDKAbility a;
        final /* synthetic */ boolean b;
        final /* synthetic */ Activity c;
        final /* synthetic */ AuthScope d;

        d(DouyinOpenSDKAbility douyinOpenSDKAbility, boolean z, Activity activity, AuthScope authScope) {
            Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
            this.a = douyinOpenSDKAbility;
            this.b = z;
            this.c = ZeusTransformUtils.wrapperContext2Activity(activity2, "com.byted.broadcast.lite");
            this.d = authScope;
        }

        @Override // com.bytedance.android.livehostapi.platform.depend.user.ILoginCallback
        public void onSuccess(h hVar) {
            DouyinOpenSDKAbility.a(this.a, this.d, this.c);
        }

        @Override // com.bytedance.android.livehostapi.platform.depend.user.ILoginCallback
        public void onCancel(Throwable throwable) {
            this.a.a((IAuthAbility.a) ZeusTransformUtils.preCheckCast((Object) null, IAuthAbility.a.class, "com.byted.broadcast.lite"));
        }
    }

    private final void a(AuthScope authScope, Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        IHostDouyinOpenSDKAuth douyinOpenSDKAuth = TTLiveSDK.hostService().douyinOpenSDKAuth();
        if (douyinOpenSDKAuth != null) {
            douyinOpenSDKAuth.getAccessTokenAsync((IHostDouyinOpenSDKAuth.Callback) ZeusTransformUtils.preCheckCast(new c(this, activity2, douyinOpenSDKAuth, authScope), IHostDouyinOpenSDKAuth.Callback.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: DouyinOpenSDKAbility.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\t"}, d2 = {"com/bytedance/android/livesdk/account/impl/DouyinOpenSDKAbility$getAccessTokenAsync$1", "Lcom/bytedance/android/livehostapi/platform/IHostDouyinOpenSDKAuth$Callback;", "", "onFailed", "", "throwable", "", "onSuccess", "param", "account-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.account.impl.c$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c implements IHostDouyinOpenSDKAuth.Callback<String> {
        final /* synthetic */ DouyinOpenSDKAbility a;
        final /* synthetic */ Activity b;
        final /* synthetic */ IHostDouyinOpenSDKAuth c;
        final /* synthetic */ AuthScope d;

        c(DouyinOpenSDKAbility douyinOpenSDKAbility, Activity activity, IHostDouyinOpenSDKAuth iHostDouyinOpenSDKAuth, AuthScope authScope) {
            Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
            IHostDouyinOpenSDKAuth iHostDouyinOpenSDKAuth2 = (IHostDouyinOpenSDKAuth) ZeusTransformUtils.wrapperContextForParams(iHostDouyinOpenSDKAuth, IHostDouyinOpenSDKAuth.class, "com.byted.broadcast.lite");
            this.a = douyinOpenSDKAbility;
            this.b = ZeusTransformUtils.wrapperContext2Activity(activity2, "com.byted.broadcast.lite");
            this.c = iHostDouyinOpenSDKAuth2;
            this.d = authScope;
        }

        @Override // com.bytedance.android.livehostapi.platform.IHostDouyinOpenSDKAuth.Callback
        public /* synthetic */ void onSuccess(String str) {
            a((String) ZeusTransformUtils.preCheckCast(str, String.class, "com.byted.broadcast.lite"));
        }

        public void a(String str) {
            l.d(str, "param");
            IAuthAbility.a b = this.a.getB();
            if (b != null) {
                b.a(str);
            }
        }

        @Override // com.bytedance.android.livehostapi.platform.IHostDouyinOpenSDKAuth.Callback
        public void onFailed(Throwable throwable) {
            Activity activity = this.b;
            if (activity == null) {
                IAuthAbility.a b = this.a.getB();
                if (b != null) {
                    b.a(throwable);
                    return;
                }
                return;
            }
            DouyinOpenSDKAbility.a(this.a, this.c, activity, this.d);
        }
    }

    @Override // com.bytedance.android.livesdk.account.api.IAuthAbility
    public boolean shouldTreatAsLoggedIn() {
        IHostDouyinOpenSDKAuth douyinOpenSDKAuth;
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(getAccessToken(), CharSequence.class, "com.byted.broadcast.lite");
        return ((charSequence == null || charSequence.length() == 0) || (douyinOpenSDKAuth = TTLiveSDK.hostService().douyinOpenSDKAuth()) == null || !douyinOpenSDKAuth.isLogin()) ? false : true;
    }

    @Override // com.bytedance.android.livesdk.account.api.IAuthAbility
    public void requestUserLogIn(Context context, LoginParams loginParams, Function0<ab> onSuccess, Function1<? super Throwable, ab> onFailed) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        Function0<ab> function0 = (Function0) ZeusTransformUtils.wrapperContextForParams(onSuccess, Function0.class, "com.byted.broadcast.lite");
        Function1<? super Throwable, ab> function1 = (Function1) ZeusTransformUtils.wrapperContextForParams(onFailed, Function1.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(function0, "onSuccess");
        l.d(function1, "onFailed");
        ILoginCallback a2 = a(function0, function1);
        IHostDouyinOpenSDKAuth douyinOpenSDKAuth = TTLiveSDK.hostService().douyinOpenSDKAuth();
        if (douyinOpenSDKAuth != null) {
            douyinOpenSDKAuth.login(context2, a2);
        }
    }

    @Override // com.bytedance.android.livesdk.account.api.IAuthAbility
    public boolean hostIsLogin() {
        IHostDouyinOpenSDKAuth douyinOpenSDKAuth = TTLiveSDK.hostService().douyinOpenSDKAuth();
        return douyinOpenSDKAuth != null && douyinOpenSDKAuth.isLogin();
    }

    /* compiled from: DouyinOpenSDKAbility.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\t"}, d2 = {"com/bytedance/android/livesdk/account/impl/DouyinOpenSDKAbility$generateCallBackFromLambda$1", "Lcom/bytedance/android/livehostapi/platform/depend/user/ILoginCallback;", "onCancel", "", "throwable", "", "onSuccess", "user", "Lcom/bytedance/android/live/base/model/user/IUser;", "account-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.account.impl.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements ILoginCallback {
        final /* synthetic */ Function0 a;
        final /* synthetic */ Function1 b;

        b(Function0 function0, Function1 function1) {
            Function0 function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
            Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
            this.a = function02;
            this.b = function12;
        }

        @Override // com.bytedance.android.livehostapi.platform.depend.user.ILoginCallback
        public void onSuccess(h hVar) {
            this.a.invoke();
        }

        @Override // com.bytedance.android.livehostapi.platform.depend.user.ILoginCallback
        public void onCancel(Throwable throwable) {
            if (throwable != null) {
                this.b.invoke(throwable);
            } else {
                this.b.invoke(new IllegalStateException("host provide access token failed without reason, please check!"));
            }
        }
    }

    private final ILoginCallback a(Function0<ab> function0, Function1<? super Throwable, ab> function1) {
        return (ILoginCallback) ZeusTransformUtils.preCheckCast(new b((Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite"), (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite")), ILoginCallback.class, "com.byted.broadcast.lite");
    }

    private final void a(IHostDouyinOpenSDKAuth iHostDouyinOpenSDKAuth, Activity activity, AuthScope authScope) {
        IHostDouyinOpenSDKAuth iHostDouyinOpenSDKAuth2 = (IHostDouyinOpenSDKAuth) ZeusTransformUtils.wrapperContextForParams(iHostDouyinOpenSDKAuth, IHostDouyinOpenSDKAuth.class, "com.byted.broadcast.lite");
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        com.bytedance.sdk.open.douyin.a_.a(new com.bytedance.sdk.open.douyin.b(iHostDouyinOpenSDKAuth2.getClientKey()));
        com.bytedance.sdk.open.douyin.a_.a a2 = com.bytedance.sdk.open.douyin.a_.a(activity2);
        Authorization.Request request = new Authorization.Request();
        request.state = "ww";
        if (authScope == AuthScope.BROADCAST) {
            request.scope = "user_info,create_room";
            request.extras = c();
        }
        request.callerLocalEntry = OpenSDKEntryActivity.class.getName();
        a2.a(request);
    }

    private final Bundle c() {
        JSONObject jSONObject = new JSONObject();
        Bundle bundle = new Bundle();
        try {
            jSONObject.put("content", "确认授权即表示同意用户授权协议以及抖音主播入驻协议");
            JSONArray jSONArray = new JSONArray();
            jSONObject.put("parts", jSONArray);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("start", 9);
            jSONObject2.put("end", 15);
            jSONObject2.put(IHostAction.BUNDLE_URL, "https://lf1-webcastcdn-tos.douyinstatic.com/obj/ies-fe-bee/bee_prod/biz_167/bee_prod_167_bee_publish_915.html");
            jSONArray.put(jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("start", 17);
            jSONObject3.put("end", 25);
            jSONObject3.put(IHostAction.BUNDLE_URL, "https://webcast.amemv.com/falcon/webcast_douyin/page/anchor_agreement/index.html");
            jSONArray.put(jSONObject3);
            bundle.putString("privacy_agreements", jSONObject.toString());
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return bundle;
    }

    /* compiled from: DouyinOpenSDKAbility.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/account/impl/DouyinOpenSDKAbility$Companion;", "", "()V", "SCOPE_BROADCAST", "", "account-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.account.impl.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }
}
