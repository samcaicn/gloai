package com.bytedance.android.openbroadcast.broadcast;

import android.app.Activity;
import android.os.Bundle;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.monitor.lynx.jsb.LynxMonitorModule;
import com.bytedance.android.openbroadcast.broadcast.util.EventReport;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.openbroadcast.plugin.auth.AuthWebViewCache;
import com.bytedance.android.openbroadcast.wrapper.AccountAuthCallbackWrapper;
import com.bytedance.android.openbroadcast.wrapper.IAccountInfoCallbackWrapper;
import com.bytedance.android.openbroadcast.wrapper.IAuthInfoDelegateWrapper;
import com.bytedance.android.openbroadcast.wrapper.IBroadcastAuthWrapper;
import com.bytedance.android.openbroadcast.wrapper.model.AccountInfoRespWrapper;
import com.bytedance.android.openbroadcast.wrapper.model.TokenWrapper;
import com.bytedance.applog.AppLog;
import com.bytedance.geckox.Constants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.w;
import org.json.JSONObject;

/* compiled from: BroadcastAuth.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\n\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\n\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0004H\u0016J\u0018\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J(\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J0\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u001a\u001a\u00020\nH\u0016J\u0010\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0010\u0010\u001c\u001a\u00020\n2\b\u0010\u001d\u001a\u0004\u0018\u00010\u000eR\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u001e"}, d2 = {"Lcom/bytedance/android/openbroadcast/broadcast/BroadcastAuth;", "Lcom/bytedance/android/openbroadcast/wrapper/IBroadcastAuthWrapper;", "()V", "allowOpenLiveDataScope", "", "getAllowOpenLiveDataScope", "()Z", "setAllowOpenLiveDataScope", "(Z)V", "fetchAccountInfo", "", "callback", "Lcom/bytedance/android/openbroadcast/wrapper/IAccountInfoCallbackWrapper;", "getAccessToken", "Lcom/bytedance/android/openbroadcast/wrapper/model/TokenWrapper;", "getAccountInfo", "Lcom/bytedance/android/openbroadcast/wrapper/model/AccountInfoRespWrapper;", "isAuthorized", "login", "activity", "Landroid/app/Activity;", "accountAuthCallback", "Lcom/bytedance/android/openbroadcast/wrapper/AccountAuthCallbackWrapper;", "requireDataScope", "defaultAgree", "requireGameLinkScope", "quitLogin", "refreshToken", "saveToken", "tokenWrapper", "ds_broadcast_plugin_release"}, k = 1, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
/* renamed from: com.bytedance.android.openbroadcast.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class BroadcastAuth implements IBroadcastAuthWrapper {
    public static final BroadcastAuth a = new BroadcastAuth();
    private static boolean b;

    private BroadcastAuth() {
    }

    public final void a(boolean z) {
        b = z;
    }

    @Override // com.bytedance.android.openbroadcast.wrapper.IBroadcastAuthWrapper
    public void login(Activity activity, AccountAuthCallbackWrapper accountAuthCallback) {
        l.e(activity, "activity");
        l.e(accountAuthCallback, "accountAuthCallback");
        login(activity, false, false, accountAuthCallback);
    }

    @Override // com.bytedance.android.openbroadcast.wrapper.IBroadcastAuthWrapper
    public void login(Activity activity, boolean requireDataScope, boolean defaultAgree, AccountAuthCallbackWrapper accountAuthCallback) {
        l.e(activity, "activity");
        l.e(accountAuthCallback, "accountAuthCallback");
        login(activity, requireDataScope, defaultAgree, false, accountAuthCallback);
    }

    /* compiled from: BroadcastAuth.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0007H\u0016J\b\u0010\n\u001a\u00020\u0003H\u0016¨\u0006\u000b"}, d2 = {"com/bytedance/android/openbroadcast/broadcast/BroadcastAuth$login$authCallback$1", "Lcom/bytedance/android/dy/saas/auth/AuthCallback;", "onAuth", "", "token", "Lcom/bytedance/android/dy/saas/auth/Token;", "authChannel", "", "onCancel", "reason", "onRefreshTokenExpired", "ds_broadcast_plugin_release"}, k = 1, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
    /* renamed from: com.bytedance.android.openbroadcast.a.a$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class f implements com.bytedance.android.dy.saas.auth.a {
        final /* synthetic */ AccountAuthCallbackWrapper a;

        public void onRefreshTokenExpired() {
        }

        f(AccountAuthCallbackWrapper accountAuthCallbackWrapper) {
            this.a = accountAuthCallbackWrapper;
        }

        public void onAuth(com.bytedance.android.dy.saas.auth.Token cVar, String str) {
            String b2;
            l.e(cVar, "token");
            AuthWebViewCache.clearCache();
            EventReport.a.a(null);
            AccountAuthCallbackWrapper accountAuthCallbackWrapper = this.a;
            if (com.bytedance.android.openbroadcast.broadcast.util.e.a()) {
                accountAuthCallbackWrapper.onSuccess();
                com.bytedance.android.dy.saas.auth.Token a2 = com.bytedance.android.dy.saas.auth.DouyinAuthManager.a.a();
                if (a2 != null && (b2 = a2.b()) != null) {
                    String str2 = b2.length() > 0 ? b2 : null;
                    if (str2 != null) {
                        AppLog.setHeaderInfo("openid", str2);
                    }
                }
            } else {
                com.bytedance.android.openbroadcast.broadcast.util.e.b(new a(accountAuthCallbackWrapper));
            }
            com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.IUserService.class).user().j().subscribe(new com.bytedance.android.livesdk.user.g());
        }

        public void onCancel(String reason) {
            l.e(reason, "reason");
            AccountAuthCallbackWrapper accountAuthCallbackWrapper = this.a;
            if (com.bytedance.android.openbroadcast.broadcast.util.e.a()) {
                accountAuthCallbackWrapper.onFailed(1, reason);
            } else {
                com.bytedance.android.openbroadcast.broadcast.util.e.b(new b(accountAuthCallbackWrapper, reason));
            }
            EventReport.a.a(reason);
        }

        /* compiled from: ThreadUtils.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "run", "com/bytedance/android/openbroadcast/broadcast/util/ThreadUtilsKt$postRunInMainThread$1"}, k = 3, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
        /* renamed from: com.bytedance.android.openbroadcast.a.a$f$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public static final class a implements Runnable {
            final /* synthetic */ AccountAuthCallbackWrapper a;

            public a(AccountAuthCallbackWrapper accountAuthCallbackWrapper) {
                this.a = accountAuthCallbackWrapper;
            }

            @Override // java.lang.Runnable
            public final void run() {
                String b;
                this.a.onSuccess();
                com.bytedance.android.dy.saas.auth.Token a = com.bytedance.android.dy.saas.auth.DouyinAuthManager.a.a();
                if (a == null || (b = a.b()) == null) {
                    return;
                }
                if (!(b.length() > 0)) {
                    b = null;
                }
                if (b != null) {
                    AppLog.setHeaderInfo("openid", b);
                }
            }
        }

        /* compiled from: ThreadUtils.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "run", "com/bytedance/android/openbroadcast/broadcast/util/ThreadUtilsKt$postRunInMainThread$1"}, k = 3, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
        /* renamed from: com.bytedance.android.openbroadcast.a.a$f$b */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public static final class b implements Runnable {
            final /* synthetic */ AccountAuthCallbackWrapper a;
            final /* synthetic */ String b;

            public b(AccountAuthCallbackWrapper accountAuthCallbackWrapper, String str) {
                this.a = accountAuthCallbackWrapper;
                this.b = str;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.onFailed(1, this.b);
            }
        }
    }

    @Override // com.bytedance.android.openbroadcast.wrapper.IBroadcastAuthWrapper
    public void login(Activity activity, boolean requireDataScope, boolean defaultAgree, boolean requireGameLinkScope, AccountAuthCallbackWrapper accountAuthCallback) {
        String str;
        String str2;
        String str3;
        Bundle bundle;
        l.e(activity, "activity");
        l.e(accountAuthCallback, "accountAuthCallback");
        f fVar = new f(accountAuthCallback);
        if (!requireDataScope || !b) {
            str = null;
            str2 = null;
        } else if (defaultAgree) {
            str2 = "webcast.open.live_data";
            str = null;
        } else {
            str = "webcast.open.live_data";
            str2 = null;
        }
        if (requireGameLinkScope) {
            Map extraParams = com.bytedance.android.live.m.e.a(IHostContext.class).getExtraParams();
            String str4 = extraParams != null ? (String) extraParams.get("game_app_id") : null;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("osdk_extra_info_app_id", str4);
            jSONObject.put("need_pop_auth", true);
            Bundle bundle2 = new Bundle();
            bundle2.putString("open_extra", jSONObject.toString());
            str3 = "user_info,webcast.lightweight.room,webcast.game.doulink.game2dy.bind";
            bundle = bundle2;
        } else {
            str3 = "user_info,webcast.lightweight.room";
            bundle = null;
        }
        com.bytedance.android.dy.saas.auth.DouyinAuthManager.a.a(activity, fVar, str3, str, str2, "com.bytedance.android.openlive.broadcast.stub.activity.DouyinAuthorizeActivityProxy", bundle);
    }

    /* compiled from: BroadcastAuth.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0007H\u0016J\b\u0010\n\u001a\u00020\u0003H\u0016¨\u0006\u000b"}, d2 = {"com/bytedance/android/openbroadcast/broadcast/BroadcastAuth$refreshToken$2", "Lcom/bytedance/android/dy/saas/auth/AuthCallback;", "onAuth", "", "token", "Lcom/bytedance/android/dy/saas/auth/Token;", "authChannel", "", "onCancel", "reason", "onRefreshTokenExpired", "ds_broadcast_plugin_release"}, k = 1, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
    /* renamed from: com.bytedance.android.openbroadcast.a.a$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class h implements com.bytedance.android.dy.saas.auth.a {
        final /* synthetic */ AccountAuthCallbackWrapper a;

        /* compiled from: ThreadUtils.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "run", "com/bytedance/android/openbroadcast/broadcast/util/ThreadUtilsKt$postRunInMainThread$1"}, k = 3, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
        /* renamed from: com.bytedance.android.openbroadcast.a.a$h$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public static final class a implements Runnable {
            final /* synthetic */ AccountAuthCallbackWrapper a;

            public a(AccountAuthCallbackWrapper accountAuthCallbackWrapper) {
                this.a = accountAuthCallbackWrapper;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.onSuccess();
            }
        }

        /* compiled from: ThreadUtils.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "run", "com/bytedance/android/openbroadcast/broadcast/util/ThreadUtilsKt$postRunInMainThread$1"}, k = 3, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
        /* renamed from: com.bytedance.android.openbroadcast.a.a$h$b */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public static final class b implements Runnable {
            final /* synthetic */ AccountAuthCallbackWrapper a;
            final /* synthetic */ String b;

            public b(AccountAuthCallbackWrapper accountAuthCallbackWrapper, String str) {
                this.a = accountAuthCallbackWrapper;
                this.b = str;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.onFailed(1, this.b);
            }
        }

        /* compiled from: ThreadUtils.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "run", "com/bytedance/android/openbroadcast/broadcast/util/ThreadUtilsKt$postRunInMainThread$1"}, k = 3, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
        /* renamed from: com.bytedance.android.openbroadcast.a.a$h$c */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public static final class c implements Runnable {
            final /* synthetic */ AccountAuthCallbackWrapper a;

            public c(AccountAuthCallbackWrapper accountAuthCallbackWrapper) {
                this.a = accountAuthCallbackWrapper;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.onFailed(1, "refresh token expired");
            }
        }

        h(AccountAuthCallbackWrapper accountAuthCallbackWrapper) {
            this.a = accountAuthCallbackWrapper;
        }

        public void onAuth(com.bytedance.android.dy.saas.auth.Token cVar, String str) {
            l.e(cVar, "token");
            AccountAuthCallbackWrapper accountAuthCallbackWrapper = this.a;
            if (com.bytedance.android.openbroadcast.broadcast.util.e.a()) {
                accountAuthCallbackWrapper.onSuccess();
            } else {
                com.bytedance.android.openbroadcast.broadcast.util.e.b(new a(accountAuthCallbackWrapper));
            }
        }

        public void onCancel(String reason) {
            l.e(reason, "reason");
            AccountAuthCallbackWrapper accountAuthCallbackWrapper = this.a;
            if (com.bytedance.android.openbroadcast.broadcast.util.e.a()) {
                accountAuthCallbackWrapper.onFailed(1, reason);
            } else {
                com.bytedance.android.openbroadcast.broadcast.util.e.b(new b(accountAuthCallbackWrapper, reason));
            }
        }

        public void onRefreshTokenExpired() {
            AccountAuthCallbackWrapper accountAuthCallbackWrapper = this.a;
            if (com.bytedance.android.openbroadcast.broadcast.util.e.a()) {
                accountAuthCallbackWrapper.onFailed(1, "refresh token expired");
            } else {
                com.bytedance.android.openbroadcast.broadcast.util.e.b(new c(accountAuthCallbackWrapper));
            }
        }
    }

    /* compiled from: ThreadUtils.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "run", "com/bytedance/android/openbroadcast/broadcast/util/ThreadUtilsKt$runInBackground$1"}, k = 3, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
    /* renamed from: com.bytedance.android.openbroadcast.a.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a implements Runnable {
        final /* synthetic */ IAccountInfoCallbackWrapper a;

        public a(IAccountInfoCallbackWrapper iAccountInfoCallbackWrapper) {
            this.a = iAccountInfoCallbackWrapper;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.bytedance.android.openbroadcast.broadcast.util.e.b(new e(this.a, BroadcastAuth.a.getAccountInfo()));
        }
    }

    /* compiled from: ThreadUtils.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "run", "com/bytedance/android/openbroadcast/broadcast/util/ThreadUtilsKt$runInBackground$1"}, k = 3, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
    /* renamed from: com.bytedance.android.openbroadcast.a.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class c implements Runnable {
        final /* synthetic */ w.b a;
        final /* synthetic */ IAuthInfoDelegateWrapper b;
        final /* synthetic */ IAuthInfoDelegateWrapper.IAuthCallbackWrapper c;
        final /* synthetic */ IAccountInfoCallbackWrapper d;

        public c(w.b bVar, IAuthInfoDelegateWrapper iAuthInfoDelegateWrapper, IAuthInfoDelegateWrapper.IAuthCallbackWrapper iAuthCallbackWrapper, IAccountInfoCallbackWrapper iAccountInfoCallbackWrapper) {
            this.a = bVar;
            this.b = iAuthInfoDelegateWrapper;
            this.c = iAuthCallbackWrapper;
            this.d = iAccountInfoCallbackWrapper;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.bytedance.android.openbroadcast.broadcast.util.e.b(new d(BroadcastAuth.a.getAccountInfo(), this.a, this.b, this.c, this.d));
        }
    }

    /* compiled from: ThreadUtils.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "run", "com/bytedance/android/openbroadcast/broadcast/util/ThreadUtilsKt$postRunInMainThread$1"}, k = 3, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
    /* renamed from: com.bytedance.android.openbroadcast.a.a$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class d implements Runnable {
        final /* synthetic */ AccountInfoRespWrapper a;
        final /* synthetic */ w.b b;
        final /* synthetic */ IAuthInfoDelegateWrapper c;
        final /* synthetic */ IAuthInfoDelegateWrapper.IAuthCallbackWrapper d;
        final /* synthetic */ IAccountInfoCallbackWrapper e;

        public d(AccountInfoRespWrapper accountInfoRespWrapper, w.b bVar, IAuthInfoDelegateWrapper iAuthInfoDelegateWrapper, IAuthInfoDelegateWrapper.IAuthCallbackWrapper iAuthCallbackWrapper, IAccountInfoCallbackWrapper iAccountInfoCallbackWrapper) {
            this.a = accountInfoRespWrapper;
            this.b = bVar;
            this.c = iAuthInfoDelegateWrapper;
            this.d = iAuthCallbackWrapper;
            this.e = iAccountInfoCallbackWrapper;
        }

        @Override // java.lang.Runnable
        public final void run() {
            AccountInfoRespWrapper accountInfoRespWrapper = this.a;
            if (accountInfoRespWrapper != null && accountInfoRespWrapper.getStatusCode() == 4019002 && this.b.a > 0) {
                this.c.updateAuthInfo(this.d);
                this.b.a--;
                return;
            }
            this.e.onResult(this.a);
        }
    }

    /* compiled from: ThreadUtils.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "run", "com/bytedance/android/openbroadcast/broadcast/util/ThreadUtilsKt$postRunInMainThread$1"}, k = 3, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
    /* renamed from: com.bytedance.android.openbroadcast.a.a$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class e implements Runnable {
        final /* synthetic */ IAccountInfoCallbackWrapper a;
        final /* synthetic */ AccountInfoRespWrapper b;

        public e(IAccountInfoCallbackWrapper iAccountInfoCallbackWrapper, AccountInfoRespWrapper accountInfoRespWrapper) {
            this.a = iAccountInfoCallbackWrapper;
            this.b = accountInfoRespWrapper;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.onResult(this.b);
        }
    }

    /* compiled from: ThreadUtils.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "run", "com/bytedance/android/openbroadcast/broadcast/util/ThreadUtilsKt$postRunInMainThread$1"}, k = 3, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
    /* renamed from: com.bytedance.android.openbroadcast.a.a$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class g implements Runnable {
        final /* synthetic */ AccountAuthCallbackWrapper a;

        public g(AccountAuthCallbackWrapper accountAuthCallbackWrapper) {
            this.a = accountAuthCallbackWrapper;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.onFailed(1, "no refresh token");
        }
    }

    @Override // com.bytedance.android.openbroadcast.wrapper.IBroadcastAuthWrapper
    public AccountInfoRespWrapper getAccountInfo() {
        return LiveRequestManager.a.c();
    }

    @Override // com.bytedance.android.openbroadcast.wrapper.IBroadcastAuthWrapper
    public void fetchAccountInfo(IAccountInfoCallbackWrapper callback) {
        l.e(callback, "callback");
        IAuthInfoDelegateWrapper authInfoDelegate = BroadcastPluginInitEntrance.INSTANCE.getBroadcastInitConfig().getAuthInfoDelegate();
        if (authInfoDelegate != null) {
            w.b bVar = new w.b();
            bVar.a = 3;
            b bVar2 = new b(bVar, authInfoDelegate, callback);
            if (isAuthorized()) {
                b(bVar, authInfoDelegate, callback, bVar2);
                return;
            } else {
                authInfoDelegate.getAuthInfo(bVar2);
                return;
            }
        }
        com.bytedance.android.openbroadcast.broadcast.util.e.a(new a(callback));
    }

    /* compiled from: BroadcastAuth.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"com/bytedance/android/openbroadcast/broadcast/BroadcastAuth$fetchAccountInfo$authCallback$1", "Lcom/bytedance/android/openbroadcast/wrapper/IAuthInfoDelegateWrapper$IAuthCallbackWrapper;", "onFailed", "", LynxMonitorModule.ERROR_CODE, "", "errorMsg", "", "onSuccess", "token", "Lcom/bytedance/android/openbroadcast/wrapper/model/TokenWrapper;", "ds_broadcast_plugin_release"}, k = 1, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
    /* renamed from: com.bytedance.android.openbroadcast.a.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b implements IAuthInfoDelegateWrapper.IAuthCallbackWrapper {
        final /* synthetic */ w.b a;
        final /* synthetic */ IAuthInfoDelegateWrapper b;
        final /* synthetic */ IAccountInfoCallbackWrapper c;

        b(w.b bVar, IAuthInfoDelegateWrapper iAuthInfoDelegateWrapper, IAccountInfoCallbackWrapper iAccountInfoCallbackWrapper) {
            this.a = bVar;
            this.b = iAuthInfoDelegateWrapper;
            this.c = iAccountInfoCallbackWrapper;
        }

        @Override // com.bytedance.android.openbroadcast.wrapper.IAuthInfoDelegateWrapper.IAuthCallbackWrapper
        public void onSuccess(TokenWrapper token) {
            l.e(token, "token");
            BroadcastAuth.a.a(token);
            BroadcastAuth.b(this.a, this.b, this.c, this);
        }

        @Override // com.bytedance.android.openbroadcast.wrapper.IAuthInfoDelegateWrapper.IAuthCallbackWrapper
        public void onFailed(int errorCode, String errorMsg) {
            IAccountInfoCallbackWrapper iAccountInfoCallbackWrapper = this.c;
            AccountInfoRespWrapper accountInfoRespWrapper = new AccountInfoRespWrapper();
            accountInfoRespWrapper.setStatusCode(errorCode);
            accountInfoRespWrapper.setPrompts(errorMsg);
            iAccountInfoCallbackWrapper.onResult(accountInfoRespWrapper);
        }
    }

    @Override // com.bytedance.android.openbroadcast.wrapper.IBroadcastAuthWrapper
    public void quitLogin() {
        com.bytedance.android.dy.saas.auth.DouyinAuthManager.a.a((com.bytedance.android.dy.saas.auth.Token) null);
    }

    @Override // com.bytedance.android.openbroadcast.wrapper.IBroadcastAuthWrapper
    public boolean isAuthorized() {
        return com.bytedance.android.dy.saas.auth.DouyinAuthManager.a.a() != null;
    }

    @Override // com.bytedance.android.openbroadcast.wrapper.IBroadcastAuthWrapper
    public TokenWrapper getAccessToken() {
        com.bytedance.android.dy.saas.auth.Token a2 = com.bytedance.android.dy.saas.auth.DouyinAuthManager.a.a();
        if (a2 != null) {
            return new TokenWrapper(a2.b(), a2.a(), a2.c(), a2.e(), a2.d());
        }
        return null;
    }

    public final void a(TokenWrapper tokenWrapper) {
        com.bytedance.android.dy.saas.auth.DouyinAuthManager.a.a(tokenWrapper != null ? new com.bytedance.android.dy.saas.auth.Token(tokenWrapper.getAccessToken(), tokenWrapper.getOpenId(), tokenWrapper.getExpireAt(), tokenWrapper.getRefreshTokenExpireAt(), tokenWrapper.getRefreshToken()) : null);
    }

    @Override // com.bytedance.android.openbroadcast.wrapper.IBroadcastAuthWrapper
    public void refreshToken(AccountAuthCallbackWrapper accountAuthCallback) {
        l.e(accountAuthCallback, "accountAuthCallback");
        com.bytedance.android.dy.saas.auth.Token a2 = com.bytedance.android.dy.saas.auth.DouyinAuthManager.a.a();
        String e2 = a2 != null ? a2.e() : null;
        String str = e2;
        if (!(str == null || str.length() == 0)) {
            com.bytedance.android.dy.saas.auth.DouyinAuthManager.a.a(e2, new h(accountAuthCallback));
        } else if (com.bytedance.android.openbroadcast.broadcast.util.e.a()) {
            accountAuthCallback.onFailed(1, "no refresh token");
        } else {
            com.bytedance.android.openbroadcast.broadcast.util.e.b(new g(accountAuthCallback));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(w.b bVar, IAuthInfoDelegateWrapper iAuthInfoDelegateWrapper, IAccountInfoCallbackWrapper iAccountInfoCallbackWrapper, IAuthInfoDelegateWrapper.IAuthCallbackWrapper iAuthCallbackWrapper) {
        com.bytedance.android.openbroadcast.broadcast.util.e.a(new c(bVar, iAuthInfoDelegateWrapper, iAuthCallbackWrapper, iAccountInfoCallbackWrapper));
    }
}
