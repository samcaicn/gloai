package com.bytedance.android.dy.saas.auth.account;

import android.app.Activity;
import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import com.bytedance.android.dy.saas.auth.AuthCallback;
import com.bytedance.android.dy.saas.auth.Token;
import com.bytedance.android.dy.saas.auth.account.network.AuthNetworkClient;
import com.bytedance.sdk.open.aweme.authorize.model.Authorization;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import f.ac;
import f.ad;
import f.f;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.ak;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.n;
import kotlin.t;

/* compiled from: AccountManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u000f\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0012H\u0002J\u0017\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0002\u0010\u0016J\"\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00042\b\u0010\u001a\u001a\u0004\u0018\u00010\u0004H\u0002J*\u0010\u001b\u001a\u00020\u00102\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0004J\u0018\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0004H\u0002J \u0010\u001f\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00042\b\u0010 \u001a\u0004\u0018\u00010\nJ\u0090\u0001\u0010!\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u000428\u0010\"\u001a4\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(\u001f\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(&\u0012\u0004\u0012\u00020\u0010\u0018\u00010#2>\b\u0002\u0010'\u001a8\u0012\u0015\u0012\u0013\u0018\u00010\u0014¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b((\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b()\u0012\u0004\u0012\u00020\u0010\u0018\u00010#J*\u0010*\u001a\u00020\u00102\u0006\u0010+\u001a\u00020,2\u0006\u0010\u0007\u001a\u00020\b2\b\u0010 \u001a\u0004\u0018\u00010\n2\b\u0010-\u001a\u0004\u0018\u00010.J\u001a\u0010/\u001a\u00020\u00102\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000401R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00062"}, d2 = {"Lcom/bytedance/android/dy/saas/auth/account/AccountManager;", "", "()V", "GET_ACCESS_TOKEN_PATH", "", "REFRESH_TOKEN_PATH", "RENEW_REFRESH_TOKEN_PATH", "authConfig", "Lcom/bytedance/android/dy/saas/auth/account/AuthConfig;", "currentAuthCallback", "Lcom/bytedance/android/dy/saas/auth/AuthCallback;", "gson", "Lcom/google/gson/Gson;", "ppeHeader", "", "callBackAndSetNull", "", "action", "Lkotlin/Function0;", "convertExpiresAt", "", "expiresIn", "(Ljava/lang/Long;)J", "getAccessToken", "authCode", "clientKey", "authChannel", "onAuthCodeUpdate", "errorMsg", "refreshAccessToken", "oldRefreshToken", "refreshToken", "authCallback", "renewRefreshToken", "onSuccess", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "expireIn", "onFail", "errorCode", NotificationCompat.CATEGORY_MESSAGE, "requestAuth", "activity", "Landroid/app/Activity;", "authExtra", "Landroid/os/Bundle;", "setPpeHeader", "map", "", "ds_douyin_auth_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.dy.saas.auth.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class AccountManager {

    /* renamed from: b, reason: collision with root package name */
    private static AuthCallback f1965b;

    /* renamed from: c, reason: collision with root package name */
    private static AuthConfig f1966c;

    /* renamed from: a, reason: collision with root package name */
    public static final AccountManager f1964a = new AccountManager();
    private static final Gson d = new Gson();
    private static Map<String, String> e = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AccountManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.dy.saas.auth.a.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b extends m implements Function0<ab> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f1977a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f1978b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, String str2) {
            super(0);
            this.f1977a = str;
            this.f1978b = str2;
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            String str = "onAuthCodeUpdate authCode is null : " + this.f1977a;
            String str2 = this.f1978b;
            if (str2 != null) {
                if (((CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, "com.byted.broadcast.lite")).length() > 0) {
                    str = "onAuthCodeUpdate authCode is null : " + this.f1977a + '$' + this.f1978b;
                }
            }
            AuthCallback a2 = AccountManager.a(AccountManager.f1964a);
            if (a2 != null) {
                a2.onCancel(str);
            }
        }
    }

    private AccountManager() {
    }

    public static final /* synthetic */ AuthCallback a(AccountManager accountManager) {
        return f1965b;
    }

    public static final /* synthetic */ void a(AccountManager accountManager, Function0 function0) {
        accountManager.a((Function0<ab>) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite"));
    }

    public static final /* synthetic */ Gson b(AccountManager accountManager) {
        return d;
    }

    public final void a(Activity activity, AuthConfig authConfig, AuthCallback authCallback, Bundle bundle) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        AuthCallback authCallback2 = (AuthCallback) ZeusTransformUtils.wrapperContextForParams(authCallback, AuthCallback.class, "com.byted.broadcast.lite");
        l.d(activity2, "activity");
        l.d(authConfig, "authConfig");
        f1966c = authConfig;
        f1965b = authCallback2;
        com.bytedance.sdk.open.douyin.a.a a2 = com.bytedance.sdk.open.douyin.a.a(activity2);
        Authorization.Request request = new Authorization.Request();
        request.scope = authConfig.getScope();
        request.optionalScope0 = authConfig.getOptionalScope0();
        request.optionalScope1 = authConfig.getOptionalScope1();
        request.state = "ww";
        request.callerLocalEntry = authConfig.getCallerLocalEntry();
        if (bundle != null) {
            if (request.extras == null) {
                request.extras = bundle;
            } else {
                request.extras.putAll(bundle);
            }
        }
        a2.a(request);
    }

    public final void a(String str, String str2, AuthCallback authCallback) {
        AuthCallback authCallback2 = (AuthCallback) ZeusTransformUtils.wrapperContextForParams(authCallback, AuthCallback.class, "com.byted.broadcast.lite");
        l.d(str, "refreshToken");
        l.d(str2, "clientKey");
        f1965b = authCallback2;
        a(str, str2);
    }

    public static /* synthetic */ void a(AccountManager accountManager, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite");
        }
        if ((i & 2) != 0) {
            str2 = "";
        }
        if ((i & 4) != 0) {
            str3 = "";
        }
        accountManager.a(str, str2, str3);
    }

    public final void a(String str, String str2, String str3) {
        String clientKey;
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite");
        if (charSequence == null || charSequence.length() == 0) {
            a((Function0<ab>) ZeusTransformUtils.preCheckCast(new b(str2, str3), Function0.class, "com.byted.broadcast.lite"));
            return;
        }
        AuthConfig authConfig = f1966c;
        if (authConfig == null || (clientKey = authConfig.getClientKey()) == null) {
            return;
        }
        f1964a.b(str, clientKey, str3);
    }

    private final void b(String str, String str2, String str3) {
        String str4 = "https://webcast-open.douyin.com/webcast/openapi/oauth/?client_key=" + str2 + "&code=" + str + "&grant_type=authorization_code";
        Map<String, String> b2 = ak.b(new n[]{t.a("clientkey", str2)});
        b2.putAll(e);
        AuthNetworkClient.f1967a.a(str4, b2, (f) ZeusTransformUtils.preCheckCast(new a(str3), f.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: AccountManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"com/bytedance/android/dy/saas/auth/account/AccountManager$getAccessToken$1", "Lokhttp3/Callback;", "onFailure", "", NotificationCompat.CATEGORY_CALL, "Lokhttp3/Call;", "e", "Ljava/io/IOException;", "onResponse", "response", "Lokhttp3/Response;", "ds_douyin_auth_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.dy.saas.auth.a.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a implements f {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f1969a;

        /* compiled from: AccountManager.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "invoke", "com/bytedance/android/dy/saas/auth/account/AccountManager$getAccessToken$1$onFailure$1$1"}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.dy.saas.auth.a.a$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        static final class C0068a extends m implements Function0<ab> {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ AccountManager f1970a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ IOException f1971b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0068a(AccountManager accountManager, IOException iOException) {
                super(0);
                this.f1970a = accountManager;
                this.f1971b = iOException;
            }

            public /* synthetic */ Object invoke() {
                a();
                return ab.a;
            }

            public final void a() {
                AuthCallback a2 = AccountManager.a(this.f1970a);
                if (a2 != null) {
                    a2.onCancel("getAccessToken error : " + this.f1971b);
                }
            }
        }

        /* compiled from: AccountManager.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0004"}, d2 = {"<anonymous>", "", "invoke", "com/bytedance/android/dy/saas/auth/account/AccountManager$getAccessToken$1$onResponse$1$1$2", "com/bytedance/android/dy/saas/auth/account/AccountManager$getAccessToken$1$$special$$inlined$let$lambda$1"}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.dy.saas.auth.a.a$a$b */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        static final class b extends m implements Function0<ab> {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ Token f1972a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ a f1973b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(Token token, a aVar) {
                super(0);
                this.f1972a = token;
                this.f1973b = aVar;
            }

            public /* synthetic */ Object invoke() {
                a();
                return ab.a;
            }

            public final void a() {
                AuthCallback a2 = AccountManager.a(AccountManager.f1964a);
                if (a2 != null) {
                    a2.onAuth(this.f1972a, this.f1973b.f1969a);
                }
            }
        }

        /* compiled from: AccountManager.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.dy.saas.auth.a.a$a$c */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        static final class c extends m implements Function0<ab> {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ AuthAccessToken f1974a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(AuthAccessToken authAccessToken) {
                super(0);
                this.f1974a = authAccessToken;
            }

            public /* synthetic */ Object invoke() {
                a();
                return ab.a;
            }

            public final void a() {
                AuthCallback a2 = AccountManager.a(AccountManager.f1964a);
                if (a2 != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("getAccessToken api error :");
                    AuthAccessToken authAccessToken = this.f1974a;
                    sb.append(authAccessToken != null ? authAccessToken.getD() : null);
                    sb.append(", 错误码：");
                    AuthAccessToken authAccessToken2 = this.f1974a;
                    sb.append(authAccessToken2 != null ? authAccessToken2.getE() : null);
                    a2.onCancel(sb.toString());
                }
            }
        }

        /* compiled from: AccountManager.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.dy.saas.auth.a.a$a$d */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        static final class d extends m implements Function0<ab> {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ AuthAccessToken f1975a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            d(AuthAccessToken authAccessToken) {
                super(0);
                this.f1975a = authAccessToken;
            }

            public /* synthetic */ Object invoke() {
                a();
                return ab.a;
            }

            public final void a() {
                AuthCallback a2 = AccountManager.a(AccountManager.f1964a);
                if (a2 != null) {
                    a2.onCancel("getAccessToken token is null :" + this.f1975a.getF1988c());
                }
            }
        }

        /* compiled from: AccountManager.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.dy.saas.auth.a.a$a$e */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        static final class e extends m implements Function0<ab> {

            /* renamed from: a, reason: collision with root package name */
            public static final e f1976a = new e();

            e() {
                super(0);
            }

            public /* synthetic */ Object invoke() {
                a();
                return ab.a;
            }

            public final void a() {
                AuthCallback a2 = AccountManager.a(AccountManager.f1964a);
                if (a2 != null) {
                    a2.onCancel("getAccessToken response is fail");
                }
            }
        }

        a(String str) {
            this.f1969a = str;
        }

        public void onFailure(f.e eVar, IOException iOException) {
            l.d((f.e) ZeusTransformUtils.wrapperContextForParams(eVar, f.e.class, "com.byted.broadcast.lite"), NotificationCompat.CATEGORY_CALL);
            l.d(iOException, "e");
            AccountManager accountManager = AccountManager.f1964a;
            iOException.printStackTrace();
            AccountManager.a(accountManager, (Function0) ZeusTransformUtils.preCheckCast(new C0068a(accountManager, iOException), Function0.class, "com.byted.broadcast.lite"));
        }

        public void onResponse(f.e eVar, ac acVar) {
            JsonObject f1989a;
            l.d((f.e) ZeusTransformUtils.wrapperContextForParams(eVar, f.e.class, "com.byted.broadcast.lite"), NotificationCompat.CATEGORY_CALL);
            l.d(acVar, "response");
            if (acVar.d()) {
                ad h = acVar.h();
                if (h == null || (f1989a = ((AuthAccessTokenResponse) ZeusTransformUtils.preCheckCast(AccountManager.b(AccountManager.f1964a).fromJson(h.e(), AuthAccessTokenResponse.class), AuthAccessTokenResponse.class, "com.byted.broadcast.lite")).getF1989a()) == null) {
                    return;
                }
                AuthAccessToken authAccessToken = (AuthAccessToken) ZeusTransformUtils.preCheckCast(AccountManager.b(AccountManager.f1964a).fromJson((JsonElement) ZeusTransformUtils.preCheckCast(f1989a, JsonElement.class, "com.byted.broadcast.lite"), AuthAccessToken.class), AuthAccessToken.class, "com.byted.broadcast.lite");
                Long e2 = authAccessToken != null ? authAccessToken.getE() : null;
                if (e2 == null || e2.longValue() != 0) {
                    AccountManager.a(AccountManager.f1964a, (Function0) ZeusTransformUtils.preCheckCast(new c(authAccessToken), Function0.class, "com.byted.broadcast.lite"));
                    return;
                }
                String f1988c = authAccessToken.getF1988c();
                if (f1988c != null) {
                    if (((CharSequence) ZeusTransformUtils.preCheckCast(f1988c, CharSequence.class, "com.byted.broadcast.lite")).length() > 0) {
                        Token token = new Token(authAccessToken.getF1988c(), authAccessToken.getG(), AccountManager.f1964a.a(authAccessToken.getF()), AccountManager.f1964a.a(authAccessToken.getH()), authAccessToken.getF1986a());
                        TokenHelper.f2001a.a(token);
                        AccountManager.a(AccountManager.f1964a, (Function0) ZeusTransformUtils.preCheckCast(new b(token, this), Function0.class, "com.byted.broadcast.lite"));
                        return;
                    }
                }
                AccountManager.a(AccountManager.f1964a, (Function0) ZeusTransformUtils.preCheckCast(new d(authAccessToken), Function0.class, "com.byted.broadcast.lite"));
                return;
            }
            AccountManager.a(AccountManager.f1964a, (Function0) ZeusTransformUtils.preCheckCast(e.f1976a, Function0.class, "com.byted.broadcast.lite"));
        }
    }

    private final void a(String str, String str2) {
        AuthNetworkClient.f1967a.a("https://open.douyin.com/oauth/refresh_token/?client_key=" + str2 + "&grant_type=refresh_token&refresh_token=" + str, e, (f) ZeusTransformUtils.preCheckCast(new c(), f.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: AccountManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"com/bytedance/android/dy/saas/auth/account/AccountManager$refreshAccessToken$1", "Lokhttp3/Callback;", "onFailure", "", NotificationCompat.CATEGORY_CALL, "Lokhttp3/Call;", "e", "Ljava/io/IOException;", "onResponse", "response", "Lokhttp3/Response;", "ds_douyin_auth_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.dy.saas.auth.a.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class c implements f.f {

        /* compiled from: AccountManager.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "invoke", "com/bytedance/android/dy/saas/auth/account/AccountManager$refreshAccessToken$1$onFailure$1$1"}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.dy.saas.auth.a.a$c$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        static final class a extends m implements Function0<ab> {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ AccountManager f1979a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ IOException f1980b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(AccountManager accountManager, IOException iOException) {
                super(0);
                this.f1979a = accountManager;
                this.f1980b = iOException;
            }

            public /* synthetic */ Object invoke() {
                a();
                return ab.a;
            }

            public final void a() {
                AuthCallback a2 = AccountManager.a(this.f1979a);
                if (a2 != null) {
                    a2.onCancel("refreshAccessToken error : " + this.f1980b);
                }
            }
        }

        /* compiled from: AccountManager.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.dy.saas.auth.a.a$c$b */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        static final class b extends m implements Function0<ab> {

            /* renamed from: a, reason: collision with root package name */
            public static final b f1981a = new b();

            b() {
                super(0);
            }

            public /* synthetic */ Object invoke() {
                a();
                return ab.a;
            }

            public final void a() {
                AuthCallback a2 = AccountManager.a(AccountManager.f1964a);
                if (a2 != null) {
                    a2.onRefreshTokenExpired();
                }
            }
        }

        /* compiled from: AccountManager.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.dy.saas.auth.a.a$c$c, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        static final class C0069c extends m implements Function0<ab> {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ RefreshToken f1982a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0069c(RefreshToken refreshToken) {
                super(0);
                this.f1982a = refreshToken;
            }

            public /* synthetic */ Object invoke() {
                a();
                return ab.a;
            }

            public final void a() {
                AuthCallback a2 = AccountManager.a(AccountManager.f1964a);
                if (a2 != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("refreshAccessToken errorCode : ");
                    RefreshToken refreshToken = this.f1982a;
                    sb.append(refreshToken != null ? refreshToken.getF1997b() : null);
                    a2.onCancel(sb.toString());
                }
            }
        }

        /* compiled from: AccountManager.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.dy.saas.auth.a.a$c$d */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        static final class d extends m implements Function0<ab> {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ Token f1983a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            d(Token token) {
                super(0);
                this.f1983a = token;
            }

            public /* synthetic */ Object invoke() {
                a();
                return ab.a;
            }

            public final void a() {
                AuthCallback a2 = AccountManager.a(AccountManager.f1964a);
                if (a2 != null) {
                    a2.onAuth(this.f1983a, "");
                }
            }
        }

        /* compiled from: AccountManager.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.dy.saas.auth.a.a$c$e */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        static final class e extends m implements Function0<ab> {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ RefreshToken f1984a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            e(RefreshToken refreshToken) {
                super(0);
                this.f1984a = refreshToken;
            }

            public /* synthetic */ Object invoke() {
                a();
                return ab.a;
            }

            public final void a() {
                AuthCallback a2 = AccountManager.a(AccountManager.f1964a);
                if (a2 != null) {
                    a2.onCancel("refreshAccessToken token is null :" + this.f1984a.getH());
                }
            }
        }

        /* compiled from: AccountManager.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.dy.saas.auth.a.a$c$f */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        static final class f extends m implements Function0<ab> {

            /* renamed from: a, reason: collision with root package name */
            public static final f f1985a = new f();

            f() {
                super(0);
            }

            public /* synthetic */ Object invoke() {
                a();
                return ab.a;
            }

            public final void a() {
                AuthCallback a2 = AccountManager.a(AccountManager.f1964a);
                if (a2 != null) {
                    a2.onCancel("refreshAccessToken response is fail");
                }
            }
        }

        c() {
        }

        public void onFailure(f.e eVar, IOException iOException) {
            l.d((f.e) ZeusTransformUtils.wrapperContextForParams(eVar, f.e.class, "com.byted.broadcast.lite"), NotificationCompat.CATEGORY_CALL);
            l.d(iOException, "e");
            AccountManager accountManager = AccountManager.f1964a;
            iOException.printStackTrace();
            AccountManager.a(accountManager, (Function0) ZeusTransformUtils.preCheckCast(new a(accountManager, iOException), Function0.class, "com.byted.broadcast.lite"));
        }

        public void onResponse(f.e eVar, ac acVar) {
            l.d((f.e) ZeusTransformUtils.wrapperContextForParams(eVar, f.e.class, "com.byted.broadcast.lite"), NotificationCompat.CATEGORY_CALL);
            l.d(acVar, "response");
            if (acVar.d()) {
                ad h = acVar.h();
                if (h != null) {
                    Object fromJson = AccountManager.b(AccountManager.f1964a).fromJson(h.e(), RefreshTokenResponse.class);
                    l.b(fromJson, "gson\n                   …okenResponse::class.java)");
                    JsonObject f1999a = ((RefreshTokenResponse) ZeusTransformUtils.preCheckCast(fromJson, RefreshTokenResponse.class, "com.byted.broadcast.lite")).getF1999a();
                    if (f1999a != null) {
                        RefreshToken refreshToken = (RefreshToken) ZeusTransformUtils.preCheckCast(AccountManager.b(AccountManager.f1964a).fromJson((JsonElement) ZeusTransformUtils.preCheckCast(f1999a, JsonElement.class, "com.byted.broadcast.lite"), RefreshToken.class), RefreshToken.class, "com.byted.broadcast.lite");
                        Long f1997b = refreshToken != null ? refreshToken.getF1997b() : null;
                        if (f1997b == null || f1997b.longValue() != 0) {
                            Long f1997b2 = refreshToken != null ? refreshToken.getF1997b() : null;
                            if (f1997b2 != null && f1997b2.longValue() == 10010) {
                                AccountManager.a(AccountManager.f1964a, (Function0) ZeusTransformUtils.preCheckCast(b.f1981a, Function0.class, "com.byted.broadcast.lite"));
                                return;
                            } else {
                                AccountManager.a(AccountManager.f1964a, (Function0) ZeusTransformUtils.preCheckCast(new C0069c(refreshToken), Function0.class, "com.byted.broadcast.lite"));
                                return;
                            }
                        }
                        String h2 = refreshToken.getH();
                        if (h2 != null) {
                            if (((CharSequence) ZeusTransformUtils.preCheckCast(h2, CharSequence.class, "com.byted.broadcast.lite")).length() > 0) {
                                Token token = new Token(refreshToken.getH(), refreshToken.getE(), AccountManager.f1964a.a(refreshToken.getF1998c()), AccountManager.f1964a.a(refreshToken.getF()), refreshToken.getD());
                                TokenHelper.f2001a.a(token);
                                AccountManager.a(AccountManager.f1964a, (Function0) ZeusTransformUtils.preCheckCast(new d(token), Function0.class, "com.byted.broadcast.lite"));
                                return;
                            }
                        }
                        AccountManager.a(AccountManager.f1964a, (Function0) ZeusTransformUtils.preCheckCast(new e(refreshToken), Function0.class, "com.byted.broadcast.lite"));
                        return;
                    }
                    return;
                }
                return;
            }
            AccountManager.a(AccountManager.f1964a, (Function0) ZeusTransformUtils.preCheckCast(f.f1985a, Function0.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long a(Long l) {
        if (l != null) {
            return System.currentTimeMillis() + (l.longValue() * 1000);
        }
        return 0L;
    }

    private final void a(Function0<ab> function0) {
        ((Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite")).invoke();
        f1965b = (AuthCallback) ZeusTransformUtils.preCheckCast((Object) null, AuthCallback.class, "com.byted.broadcast.lite");
    }
}
