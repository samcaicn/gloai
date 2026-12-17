package com.bytedance.android.livesdk.account.impl;

import android.app.Activity;
import android.content.Context;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.user.h;
import com.bytedance.android.live.room.m;
import com.bytedance.android.livehostapi.platform.IHostAccountAuth;
import com.bytedance.android.livehostapi.platform.IHostUser;
import com.bytedance.android.livehostapi.platform.depend.Callback;
import com.bytedance.android.livehostapi.platform.depend.user.ILoginCallback;
import com.bytedance.android.livesdk.account.api.AuthScope;
import com.bytedance.android.livesdk.account.api.IAuthAbility;
import com.bytedance.android.livesdk.auth.AccountAuthHelper;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.log.filter.i;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.user.LoginParams;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.uicomponent.modaldialog.Action;
import com.bytedance.android.uicomponent.modaldialog.CommonAlertDialog;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.ak;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.z;

/* compiled from: BindAccountAuthAbility.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001e\u0010\u0007\u001a\u00020\b2\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\nH\u0002J\b\u0010\f\u001a\u00020\rH\u0016J*\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u00112\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\b0\u0013H\u0002J\n\u0010\u0015\u001a\u0004\u0018\u00010\u000bH\u0016J\n\u0010\u0016\u001a\u0004\u0018\u00010\u000bH\u0016J:\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u001e2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0 H\u0002J\u0010\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0016J\b\u0010%\u001a\u00020\rH\u0016J\b\u0010&\u001a\u00020\rH\u0016J\u0018\u0010'\u001a\u00020\b2\u0006\u0010(\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020\rH\u0002J.\u0010*\u001a\u00020\b2\b\u0010+\u001a\u0004\u0018\u00010,2\b\u0010\u001c\u001a\u0004\u0018\u00010-2\b\u0010.\u001a\u0004\u0018\u00010/2\u0006\u00100\u001a\u00020\rH\u0016J<\u00101\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u001b2\b\u00102\u001a\u0004\u0018\u0001032\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u00112\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\b0\u0013H\u0016J\b\u00104\u001a\u00020\bH\u0016J\b\u00105\u001a\u00020\rH\u0016J2\u00106\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u001e2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0 R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u00067"}, d2 = {"Lcom/bytedance/android/livesdk/account/impl/BindAccountAuthAbility;", "Lcom/bytedance/android/livesdk/account/api/IAuthAbility;", "host", "Lcom/bytedance/android/livehostapi/platform/IHostAccountAuth;", "(Lcom/bytedance/android/livehostapi/platform/IHostAccountAuth;)V", "getHost", "()Lcom/bytedance/android/livehostapi/platform/IHostAccountAuth;", "addEnterSource", "", "map", "", "", "enableRevokeAuthorizationInRoom", "", "generateCallBackFromLambda", "Lcom/bytedance/android/livehostapi/platform/depend/user/ILoginCallback;", "onSuccess", "Lkotlin/Function0;", "onFailed", "Lkotlin/Function1;", "", "getAccessToken", "getOpenId", "getTTLiteAuthActionList", "", "Lcom/bytedance/android/uicomponent/modaldialog/Action;", "context", "Landroid/content/Context;", "callback", "listener", "Lcom/bytedance/android/livesdk/auth/AccountAuthHelper$OnAuthListener;", "extra", "", "getUserCenter", "Lcom/bytedance/android/livesdk/user/IUserCenter;", "hostUser", "Lcom/bytedance/android/livehostapi/platform/IHostUser;", "hostIsLogin", "interceptEnterRoom", "logAuthPopShow", "eventName", "isCancel", "requestRefresh", "authScope", "Lcom/bytedance/android/livesdk/account/api/AuthScope;", "Lcom/bytedance/android/livesdk/account/api/IAuthAbility$RefreshCallback;", "activity", "Landroid/app/Activity;", "forceNewToken", "requestUserLogIn", "loginParams", "Lcom/bytedance/android/livesdk/user/LoginParams;", "revokeAuthorization", "shouldTreatAsLoggedIn", "showAuthDialogForTTLite", "account-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.account.impl.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class BindAccountAuthAbility implements IAuthAbility {
    private final IHostAccountAuth a;

    @Override // com.bytedance.android.livesdk.account.api.IAuthAbility
    public boolean enableRevokeAuthorizationInRoom() {
        return false;
    }

    @Override // com.bytedance.android.livesdk.account.api.IAuthAbility
    public boolean interceptEnterRoom() {
        return false;
    }

    @Override // com.bytedance.android.livesdk.account.api.IAuthAbility
    public void revokeAuthorization() {
    }

    public BindAccountAuthAbility(IHostAccountAuth iHostAccountAuth) {
        IHostAccountAuth iHostAccountAuth2 = (IHostAccountAuth) ZeusTransformUtils.wrapperContextForParams(iHostAccountAuth, IHostAccountAuth.class, "com.byted.broadcast.lite");
        l.d(iHostAccountAuth2, "host");
        this.a = iHostAccountAuth2;
    }

    /* renamed from: a, reason: from getter */
    public final IHostAccountAuth getA() {
        return this.a;
    }

    @Override // com.bytedance.android.livesdk.account.api.IAuthAbility
    public com.bytedance.android.livesdk.user.f getUserCenter(IHostUser iHostUser) {
        IHostUser iHostUser2 = (IHostUser) ZeusTransformUtils.wrapperContextForParams(iHostUser, IHostUser.class, "com.byted.broadcast.lite");
        l.d(iHostUser2, "hostUser");
        return (com.bytedance.android.livesdk.user.f) ZeusTransformUtils.preCheckCast(new com.bytedance.android.livesdk.user.l(iHostUser2), com.bytedance.android.livesdk.user.f.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.account.api.IAuthAbility
    public String getAccessToken() {
        return this.a.getDouyinToken();
    }

    @Override // com.bytedance.android.livesdk.account.api.IAuthAbility
    public String getOpenId() {
        return this.a.getOpenId();
    }

    /* compiled from: BindAccountAuthAbility.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/livesdk/account/impl/BindAccountAuthAbility$requestRefresh$1", "Lcom/bytedance/android/livehostapi/platform/depend/Callback;", "", "call", "", "param", "account-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.account.impl.b$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d implements Callback<String> {
        final /* synthetic */ IAuthAbility.a a;

        d(IAuthAbility.a aVar) {
            this.a = (IAuthAbility.a) ZeusTransformUtils.wrapperContextForParams(aVar, IAuthAbility.a.class, "com.byted.broadcast.lite");
        }

        @Override // com.bytedance.android.livehostapi.platform.depend.Callback
        public /* synthetic */ void call(String str) {
            call2((String) ZeusTransformUtils.preCheckCast(str, String.class, "com.byted.broadcast.lite"));
        }

        /* renamed from: call, reason: avoid collision after fix types in other method */
        public void call2(String param) {
            l.d(param, "param");
            IAuthAbility.a aVar = this.a;
            if (aVar != null) {
                aVar.a(param);
            }
        }
    }

    @Override // com.bytedance.android.livesdk.account.api.IAuthAbility
    public void requestRefresh(AuthScope authScope, IAuthAbility.a aVar, Activity activity, boolean z) {
        IAuthAbility.a aVar2 = (IAuthAbility.a) ZeusTransformUtils.wrapperContextForParams(aVar, IAuthAbility.a.class, "com.byted.broadcast.lite");
        this.a.refreshDouyinToken((Callback) ZeusTransformUtils.preCheckCast(new d(aVar2), Callback.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livesdk.account.api.IAuthAbility
    public boolean shouldTreatAsLoggedIn() {
        return this.a.hasDouyinInteractivePrivilege();
    }

    @Override // com.bytedance.android.livesdk.account.api.IAuthAbility
    public void requestUserLogIn(Context context, LoginParams loginParams, Function0<ab> onSuccess, Function1<? super Throwable, ab> onFailed) {
        Map<String, String> a2;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        Function0<ab> function0 = (Function0) ZeusTransformUtils.wrapperContextForParams(onSuccess, Function0.class, "com.byted.broadcast.lite");
        Function1<? super Throwable, ab> function1 = (Function1) ZeusTransformUtils.wrapperContextForParams(onFailed, Function1.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(function0, "onSuccess");
        l.d(function1, "onFailed");
        String str = (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite");
        if (loginParams != null) {
            str = loginParams.b();
        }
        ILoginCallback a3 = a(function0, function1);
        if (loginParams == null || (a2 = com.bytedance.android.livesdk.account.impl.b.a.a(loginParams)) == null) {
            a2 = ak.a();
        }
        if (!this.a.hasBoundDouyin()) {
            this.a.loginOrBindDouyin(context2, a3, a2);
        } else if (l.a("guide", str)) {
            this.a.requestInteractivePrivilege(a3, a2);
        } else {
            a("livesdk_aweme_authorization_popup_show", false);
            a(context2, a3, (AccountAuthHelper.a) ZeusTransformUtils.preCheckCast(new e(), AccountAuthHelper.a.class, "com.byted.broadcast.lite"), a2);
        }
    }

    /* compiled from: BindAccountAuthAbility.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005"}, d2 = {"com/bytedance/android/livesdk/account/impl/BindAccountAuthAbility$requestUserLogIn$1", "Lcom/bytedance/android/livesdk/auth/AccountAuthHelper$OnAuthListener;", "onAuth", "", "onCancel", "account-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.account.impl.b$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e implements AccountAuthHelper.a {
        e() {
        }

        @Override // com.bytedance.android.livesdk.auth.AccountAuthHelper.a
        public void a() {
            BindAccountAuthAbility.this.a("livesdk_aweme_play_authorization_popup_click", false);
        }

        @Override // com.bytedance.android.livesdk.auth.AccountAuthHelper.a
        public void b() {
            BindAccountAuthAbility.this.a("livesdk_aweme_play_authorization_popup_click", true);
        }
    }

    @Override // com.bytedance.android.livesdk.account.api.IAuthAbility
    public boolean hostIsLogin() {
        return this.a.isLogin();
    }

    public final void a(Context context, ILoginCallback iLoginCallback, AccountAuthHelper.a aVar, Map<String, String> map) {
        int i;
        String str;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        ILoginCallback iLoginCallback2 = (ILoginCallback) ZeusTransformUtils.wrapperContextForParams(iLoginCallback, ILoginCallback.class, "com.byted.broadcast.lite");
        AccountAuthHelper.a aVar2 = (AccountAuthHelper.a) ZeusTransformUtils.wrapperContextForParams(aVar, AccountAuthHelper.a.class, "com.byted.broadcast.lite");
        Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(iLoginCallback2, "callback");
        l.d(aVar2, "listener");
        l.d(map2, "extra");
        if (AccountAuthHelper.a.a()) {
            i = R.string.ttlive_account_auth_content_with_coin;
            str = "ttlive_account_auth_content_with_coin";
        } else {
            i = R.string.ttlive_account_auth_content;
            str = "ttlive_account_auth_content";
        }
        int mapRes = ZeusTransformUtils.mapRes(i, "string", str);
        b.a a2 = new b.a(context2).a(context2.getString(ZeusTransformUtils.mapRes(R.string.ttlive_account_auth_title, "string", "ttlive_account_auth_title")));
        z zVar = z.a;
        String string = context2.getString(mapRes);
        l.b(string, "context.getString(contentResID)");
        Object[] objArr = new Object[1];
        String nickname = this.a.getNickname();
        if (nickname == null) {
            nickname = "";
        }
        objArr[0] = nickname;
        String format = String.format(string, Arrays.copyOf(objArr, 1));
        l.c(format, "java.lang.String.format(format, *args)");
        a2.b(format).a(b(context2, iLoginCallback2, aVar2, map2)).b(false).k();
    }

    private final List<com.bytedance.android.uicomponent.modaldialog.Action> b(Context context, ILoginCallback iLoginCallback, AccountAuthHelper.a aVar, Map<String, String> map) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        ILoginCallback iLoginCallback2 = (ILoginCallback) ZeusTransformUtils.wrapperContextForParams(iLoginCallback, ILoginCallback.class, "com.byted.broadcast.lite");
        AccountAuthHelper.a aVar2 = (AccountAuthHelper.a) ZeusTransformUtils.wrapperContextForParams(aVar, AccountAuthHelper.a.class, "com.byted.broadcast.lite");
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        com.bytedance.android.uicomponent.modaldialog.Action aVar3 = new com.bytedance.android.uicomponent.modaldialog.Action();
        aVar3.a(context2.getString(ZeusTransformUtils.mapRes(R.string.ttlive_account_auth_cancel, "string", "ttlive_account_auth_cancel")));
        aVar3.a((a.a) ZeusTransformUtils.preCheckCast(new b(aVar2), a.a.class, "com.byted.broadcast.lite"));
        com.bytedance.android.uicomponent.modaldialog.Action aVar4 = new com.bytedance.android.uicomponent.modaldialog.Action();
        aVar4.a(context2.getString(ZeusTransformUtils.mapRes(R.string.ttlive_account_auth_confirm, "string", "ttlive_account_auth_confirm")));
        aVar4.a((a.a) ZeusTransformUtils.preCheckCast(new c(this, aVar2, iLoginCallback2, map2), a.a.class, "com.byted.broadcast.lite"));
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(aVar3);
        arrayList.add(aVar4);
        return (List) ZeusTransformUtils.preCheckCast(arrayList, List.class, "com.byted.broadcast.lite");
    }

    /* compiled from: BindAccountAuthAbility.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/livesdk/account/impl/BindAccountAuthAbility$getTTLiteAuthActionList$1", "Lcom/bytedance/android/uicomponent/modaldialog/Action$ActionListener;", "onAction", "", "dialog", "Lcom/bytedance/android/uicomponent/modaldialog/CommonAlertDialog;", "account-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.account.impl.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements a.a {
        final /* synthetic */ AccountAuthHelper.a a;

        b(AccountAuthHelper.a aVar) {
            this.a = (AccountAuthHelper.a) ZeusTransformUtils.wrapperContextForParams(aVar, AccountAuthHelper.a.class, "com.byted.broadcast.lite");
        }

        public void onAction(com.bytedance.android.uicomponent.modaldialog.CommonAlertDialog bVar) {
            l.d(bVar, "dialog");
            bVar.dismiss();
            this.a.b();
        }
    }

    /* compiled from: BindAccountAuthAbility.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/livesdk/account/impl/BindAccountAuthAbility$getTTLiteAuthActionList$2", "Lcom/bytedance/android/uicomponent/modaldialog/Action$ActionListener;", "onAction", "", "dialog", "Lcom/bytedance/android/uicomponent/modaldialog/CommonAlertDialog;", "account-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.account.impl.b$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c implements a.a {
        final /* synthetic */ BindAccountAuthAbility a;
        final /* synthetic */ AccountAuthHelper.a b;
        final /* synthetic */ ILoginCallback c;
        final /* synthetic */ Map d;

        c(BindAccountAuthAbility bindAccountAuthAbility, AccountAuthHelper.a aVar, ILoginCallback iLoginCallback, Map map) {
            AccountAuthHelper.a aVar2 = (AccountAuthHelper.a) ZeusTransformUtils.wrapperContextForParams(aVar, AccountAuthHelper.a.class, "com.byted.broadcast.lite");
            ILoginCallback iLoginCallback2 = (ILoginCallback) ZeusTransformUtils.wrapperContextForParams(iLoginCallback, ILoginCallback.class, "com.byted.broadcast.lite");
            Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
            this.a = bindAccountAuthAbility;
            this.b = aVar2;
            this.c = iLoginCallback2;
            this.d = map2;
        }

        public void onAction(com.bytedance.android.uicomponent.modaldialog.CommonAlertDialog bVar) {
            l.d(bVar, "dialog");
            bVar.dismiss();
            this.b.a();
            this.a.getA().requestInteractivePrivilege(this.c, this.d);
        }
    }

    /* compiled from: BindAccountAuthAbility.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\t"}, d2 = {"com/bytedance/android/livesdk/account/impl/BindAccountAuthAbility$generateCallBackFromLambda$1", "Lcom/bytedance/android/livehostapi/platform/depend/user/ILoginCallback;", "onCancel", "", "throwable", "", "onSuccess", "user", "Lcom/bytedance/android/live/base/model/user/IUser;", "account-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.account.impl.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements ILoginCallback {
        final /* synthetic */ Function0 a;
        final /* synthetic */ Function1 b;

        a(Function0 function0, Function1 function1) {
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
        return (ILoginCallback) ZeusTransformUtils.preCheckCast(new a((Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite"), (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite")), ILoginCallback.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str, boolean z) {
        HashMap hashMap = new HashMap();
        if (l.a("livesdk_aweme_play_authorization_popup_click", str)) {
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("button_type", z ? "cancel" : "confirm");
        }
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("action_type", "click");
        IService a2 = com.bytedance.android.live.m.e.a(m.class);
        l.b(a2, "ServiceManager.getServic…IRoomService::class.java)");
        Room currentRoom = ((m) ZeusTransformUtils.preCheckCast(a2, m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        if (currentRoom != null) {
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("anchor_id", currentRoom.getOwnerUserId());
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put(DefaultLivePlayerActivity.ROOM_ID, currentRoom.getIdStr());
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("request_id", currentRoom.getRequestId());
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put(DefaultLivePlayerActivity.LOG_PB, currentRoom.getLog_pb());
        }
        a((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
        com.bytedance.android.livesdk.log.h.a().a(str, (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[0]);
    }

    private final void a(Map<String, String> map) {
        String str;
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        i a2 = com.bytedance.android.livesdk.log.h.a().a(s.class);
        String str2 = "";
        if (a2 != null) {
            str2 = (String) ZeusTransformUtils.preCheckCast(a2.a().get("enter_from_merge"), String.class, "com.byted.broadcast.lite");
            str = (String) ZeusTransformUtils.preCheckCast(a2.a().get("enter_method"), String.class, "com.byted.broadcast.lite");
        } else {
            str = "";
        }
        map2.put("enter_from_merge", str2);
        map2.put("enter_method", str);
    }
}
