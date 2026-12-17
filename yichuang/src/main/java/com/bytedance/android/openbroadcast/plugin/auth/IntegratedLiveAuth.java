package com.bytedance.android.openbroadcast.plugin.auth;

import android.app.Application;
import com.bytedance.android.dy.saas.auth.DouyinAuthManager;
import com.bytedance.android.dy.saas.auth.Token;
import com.bytedance.android.livehostapi.platform.IHostTokenInjectionAuthWrapper;
import com.bytedance.android.livehostapi.platform.IHostTokenRevokeHandler;
import com.bytedance.android.livehostapi.platform.TokenInfoWrapper;
import com.bytedance.android.livehostapi.platform.depend.user.UserChangedCallbackWrapper;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomPlayFragment;
import com.bytedance.android.openbroadcast.broadcast.BroadcastAuth;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.openbroadcast.plugin.auth.utils.ActivityHelper;
import com.bytedance.android.openbroadcast.plugin.auth.utils.LiveDefaultUser;
import com.bytedance.geckox.Constants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.e.n;
import kotlin.jvm.internal.l;

/* compiled from: IntegratedLiveAuth.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u001e\u0010\u0010\u001a\u00020\u00052\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0012H\u0002J\n\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\u001e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0018J\b\u0010\u0019\u001a\u00020\u0018H\u0016J:\u0010\u001a\u001a\u00020\u00162\b\u0010\u001b\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0012H\u0016J\u0012\u0010 \u001a\u00020\u00162\b\u0010\u001b\u001a\u0004\u0018\u00010\u0014H\u0016J\u0010\u0010!\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/bytedance/android/openbroadcast/plugin/auth/IntegratedLiveAuth;", "Lcom/bytedance/android/livehostapi/platform/IHostTokenInjectionAuthWrapper;", "Lcom/bytedance/android/livehostapi/platform/IHostTokenRevokeHandler;", "()V", "AUTH_CALLBACK_ACTIVITY", "", "TOKEN_NAME", "getTOKEN_NAME", "()Ljava/lang/String;", "setTOKEN_NAME", "(Ljava/lang/String;)V", "clientKey", "getClientKey", "setClientKey", "context", "Landroid/app/Application;", "convertExtParamToScope", "ext", "", "getTokenInfo", "Lcom/bytedance/android/livehostapi/platform/TokenInfoWrapper;", "init", "", "runInLiveProcess", "", "isLogin", "onTokenInvalid", "tokenInfo", "callback", "Lcom/bytedance/android/livehostapi/platform/TokenRefreshCallbackWrapper;", "activity", "Landroid/app/Activity;", "revokeToken", "shouldRefresh", "lastToken", "ds_broadcast_plugin_release"}, k = 1, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class IntegratedLiveAuth implements IHostTokenInjectionAuthWrapper, IHostTokenRevokeHandler {
    private static Application context;
    public static final IntegratedLiveAuth INSTANCE = new IntegratedLiveAuth();
    private static String TOKEN_NAME = "TOKEN_NAME_INNER_IMPL";
    private static String AUTH_CALLBACK_ACTIVITY = "com.bytedance.android.openlive.broadcast.stub.activity.DouyinAuthorizeActivityProxy";
    private static String clientKey = "";

    private IntegratedLiveAuth() {
    }

    public final String getTOKEN_NAME() {
        return TOKEN_NAME;
    }

    public final void setTOKEN_NAME(String str) {
        l.e(str, "<set-?>");
        TOKEN_NAME = str;
    }

    public final String getClientKey() {
        return clientKey;
    }

    public final void setClientKey(String str) {
        l.e(str, "<set-?>");
        clientKey = str;
    }

    public final void init(Application context2, String clientKey2, boolean runInLiveProcess) {
        l.e(context2, "context");
        l.e(clientKey2, "clientKey");
        context = context2;
        context2.registerActivityLifecycleCallbacks(ActivityHelper.INSTANCE);
        clientKey = clientKey2;
    }

    public TokenInfoWrapper getTokenInfo() {
        c a = b.a.a();
        if (BroadcastPluginInitEntrance.INSTANCE.getBroadcastInitConfig().getAuthInfoDelegate() != null && a != null) {
            return new TokenInfoWrapper(TOKEN_NAME, a.b(), a.a(), a.c());
        }
        if (a != null && a.c() != 0) {
            if (a.c() >= System.currentTimeMillis()) {
                return new TokenInfoWrapper(TOKEN_NAME, a.b(), a.a(), a.c());
            }
            revokeToken(null);
        }
        return null;
    }

    public boolean isLogin() {
        return BroadcastAuth.a.isAuthorized();
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0028, code lost:
    
        if ((r10.length() > 0) == true) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onTokenInvalid(com.bytedance.android.livehostapi.platform.TokenInfoWrapper r10, final com.bytedance.android.livehostapi.platform.TokenRefreshCallbackWrapper r11, android.app.Activity r12, final java.util.Map<java.lang.String, java.lang.String> r13) {
        /*
            r9 = this;
            java.lang.String r0 = "callback"
            kotlin.jvm.internal.l.e(r11, r0)
            r0 = 0
            if (r10 == 0) goto Ld
            java.lang.String r10 = r10.getAccessToken()
            goto Le
        Ld:
            r10 = r0
        Le:
            java.lang.ref.WeakReference r1 = new java.lang.ref.WeakReference
            r1.<init>(r12)
            com.bytedance.android.openbroadcast.plugin.auth.IntegratedLiveAuth$onTokenInvalid$authCallback$1 r12 = new com.bytedance.android.openbroadcast.plugin.auth.IntegratedLiveAuth$onTokenInvalid$authCallback$1
            r12.<init>()
            r11 = 1
            r2 = 0
            if (r10 == 0) goto L2b
            r3 = r10
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            int r3 = r3.length()
            if (r3 <= 0) goto L27
            r3 = 1
            goto L28
        L27:
            r3 = 0
        L28:
            if (r3 != r11) goto L2b
            goto L2c
        L2b:
            r11 = 0
        L2c:
            if (r11 == 0) goto L4f
            boolean r10 = r9.shouldRefresh(r10)
            if (r10 == 0) goto L4f
            com.bytedance.android.dy.saas.auth.DouyinAuthManager r10 = com.bytedance.android.dy.saas.auth.DouyinAuthManager.a
            com.bytedance.android.dy.saas.auth.Token r10 = r10.a()
            if (r10 == 0) goto L42
            java.lang.String r10 = r10.e()
            if (r10 != 0) goto L44
        L42:
            java.lang.String r10 = ""
        L44:
            r9.revokeToken(r0)
            com.bytedance.android.dy.saas.auth.DouyinAuthManager r11 = com.bytedance.android.dy.saas.auth.DouyinAuthManager.a
            com.bytedance.android.dy.saas.auth.a r12 = (com.bytedance.android.dy.saas.auth.a) r12
            r11.a(r10, r12)
            goto L96
        L4f:
            java.lang.Object r10 = r1.get()
            android.app.Activity r10 = (android.app.Activity) r10
            if (r10 != 0) goto L68
            com.bytedance.android.openbroadcast.plugin.auth.utils.ActivityHelper r10 = com.bytedance.android.openbroadcast.plugin.auth.utils.ActivityHelper.INSTANCE
            java.lang.ref.WeakReference r10 = r10.getCurrentActivity()
            if (r10 == 0) goto L66
            java.lang.Object r10 = r10.get()
            r0 = r10
            android.app.Activity r0 = (android.app.Activity) r0
        L66:
            r2 = r0
            goto L69
        L68:
            r2 = r10
        L69:
            if (r2 == 0) goto L96
            kotlin.o$a r10 = kotlin.o.a     // Catch: java.lang.Throwable -> L88
            com.bytedance.android.dy.saas.auth.DouyinAuthManager r1 = com.bytedance.android.dy.saas.auth.DouyinAuthManager.a     // Catch: java.lang.Throwable -> L88
            r3 = r12
            com.bytedance.android.dy.saas.auth.a r3 = (com.bytedance.android.dy.saas.auth.a) r3     // Catch: java.lang.Throwable -> L88
            com.bytedance.android.openbroadcast.plugin.auth.IntegratedLiveAuth r10 = com.bytedance.android.openbroadcast.plugin.auth.IntegratedLiveAuth.INSTANCE     // Catch: java.lang.Throwable -> L88
            java.lang.String r4 = r10.convertExtParamToScope(r13)     // Catch: java.lang.Throwable -> L88
            java.lang.String r5 = com.bytedance.android.openbroadcast.plugin.auth.IntegratedLiveAuth.AUTH_CALLBACK_ACTIVITY     // Catch: java.lang.Throwable -> L88
            r6 = 0
            r7 = 16
            r8 = 0
            com.bytedance.android.dy.saas.auth.DouyinAuthManager.a(r1, r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L88
            kotlin.ab r10 = kotlin.ab.a     // Catch: java.lang.Throwable -> L88
            java.lang.Object r10 = kotlin.o.f(r10)     // Catch: java.lang.Throwable -> L88
            goto L93
        L88:
            r10 = move-exception
            kotlin.o$a r11 = kotlin.o.a
            java.lang.Object r10 = kotlin.p.a(r10)
            java.lang.Object r10 = kotlin.o.f(r10)
        L93:
            kotlin.o.g(r10)
        L96:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.openbroadcast.plugin.auth.IntegratedLiveAuth.onTokenInvalid(com.bytedance.android.livehostapi.platform.TokenInfoWrapper, com.bytedance.android.livehostapi.platform.TokenRefreshCallbackWrapper, android.app.Activity, java.util.Map):void");
    }

    private final boolean shouldRefresh(String lastToken) {
        boolean z;
        c a = b.a.a();
        if (a != null && n.a(a.a(), lastToken, false, 2, (Object) null)) {
            String e = a.e();
            if (e != null) {
                if (e.length() > 0) {
                    z = true;
                    if (!z && a.d() >= System.currentTimeMillis()) {
                        return true;
                    }
                }
            }
            z = false;
            if (!z) {
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String convertExtParamToScope(Map<String, String> ext) {
        int hashCode;
        String str = ext != null ? ext.get(ILiveRoomPlayFragment.EXTRA_ENTER_LIVE_MODULE) : null;
        return (str == null || ((hashCode = str.hashCode()) == -1970812977 ? !str.equals("silent_auth_guide") : !(hashCode == 1416407723 ? str.equals("silent_lite_interaction") : hashCode == 1527897498 && str.equals("silent_auth_guide_agreement")))) ? "user_info" : "user_info,skip_auth_confirm";
    }

    public void revokeToken(TokenInfoWrapper tokenInfo) {
        b.a.a((c) null);
        if (LiveDefaultUser.INSTANCE.getCurrentCallback() instanceof UserChangedCallbackWrapper) {
            UserChangedCallbackWrapper currentCallback = LiveDefaultUser.INSTANCE.getCurrentCallback();
            l.a(currentCallback, "null cannot be cast to non-null type com.bytedance.android.livehostapi.platform.depend.user.UserChangedCallbackWrapper");
            currentCallback.onUserChangedWithSource(false, "revokeToken");
        }
    }
}
