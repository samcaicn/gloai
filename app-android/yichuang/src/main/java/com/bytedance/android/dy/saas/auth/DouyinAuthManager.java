package com.bytedance.android.dy.saas.auth;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import com.android.ttcjpaysdk.integrated.counter.outerpay.CJOuterPayManager;
import com.bytedance.android.dy.saas.auth.account.AccountManager;
import com.bytedance.android.dy.saas.auth.account.AuthConfig;
import com.bytedance.android.dy.saas.auth.account.TokenHelper;
import com.bytedance.android.dy.saas.auth.handler.DefaultDouyinAuthorizeActivity;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.x;

/* compiled from: DouyinAuthManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\\DouyinAuthManager\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\\DouyinAuthManager\u0002\n\u0002\u0018\u0002\n\u0002\\DouyinAuthManager\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\\DouyinAuthManager\u0006\n\u0002\u0018\u0002\n\u0002\\DouyinAuthManager\u0003\n\u0002\u0018\u0002\n\u0002\\DouyinAuthManager\u0007\n\u0002\u0010$\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\\DouyinAuthManager\u0002¢\u0006\u0002\u0010\u0002J\\DouyinAuthManager\u0010\u0007\u001a\u0004\u0018\u00010\bJ\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0004J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00042\\DouyinAuthManager\u0010\f\u001a\u0004\u0018\u00010\rJ\u0088\u0001\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u000428\u0010\u000f\u001a4\u0012\u0013\u0012\u00110\u0004¢\u0006\f\\DouyinAuthManager\u0011\u0012\\DouyinAuthManager\\DouyinAuthManager\u0012\u0012\u0004\\DouyinAuthManager\\DouyinAuthManager(\u000b\u0012\u0013\u0012\u00110\u0013¢\u0006\f\\DouyinAuthManager\u0011\u0012\\DouyinAuthManager\\DouyinAuthManager\u0012\u0012\u0004\\DouyinAuthManager\\DouyinAuthManager(\u0014\u0012\u0004\u0012\u00020\n\u0018\u00010\u00102>\\DouyinAuthManager\u0002\u0010\u0015\u001a8\u0012\u0015\u0012\u0013\u0018\u00010\u0013¢\u0006\f\\DouyinAuthManager\u0011\u0012\\DouyinAuthManager\\DouyinAuthManager\u0012\u0012\u0004\\DouyinAuthManager\\DouyinAuthManager(\u0016\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\\DouyinAuthManager\u0011\u0012\\DouyinAuthManager\\DouyinAuthManager\u0012\u0012\u0004\\DouyinAuthManager\\DouyinAuthManager(\u0017\u0012\u0004\u0012\u00020\n\u0018\u00010\u0010J:\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u001a2\\DouyinAuthManager\u0010\f\u001a\u0004\u0018\u00010\r2\\DouyinAuthManager\\DouyinAuthManager\u0002\u0010\u001b\u001a\u00020\u00042\n\\DouyinAuthManager\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00042\n\\DouyinAuthManager\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001eJR\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u001a2\\DouyinAuthManager\u0010\f\u001a\u0004\u0018\u00010\r2\\DouyinAuthManager\\DouyinAuthManager\u0002\u0010\u001b\u001a\u00020\u00042\n\\DouyinAuthManager\u0002\u0010 \u001a\u0004\u0018\u00010\u00042\n\\DouyinAuthManager\u0002\u0010!\u001a\u0004\u0018\u00010\u00042\n\\DouyinAuthManager\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00042\n\\DouyinAuthManager\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001eJ\u0010\u0010\"\u001a\u00020\n2\\DouyinAuthManager\u0010#\u001a\u0004\u0018\u00010\bJ\u001a\u0010$\u001a\u00020\n2\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040&R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/bytedance/android/dy/saas/auth/DouyinAuthManager;", "", "()V", "clientKey", "", "context", "Landroid/app/Application;", "getCachedToken", "Lcom/bytedance/android/dy/saas/auth/Token;", "init", "", "refreshToken", "authCallback", "Lcom/bytedance/android/dy/saas/auth/AuthCallback;", "renewRefreshToken", "onSuccess", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "", "expireIn", "onFail", "errorCode", NotificationCompat.CATEGORY_MESSAGE, "requestAuth", "activity", "Landroid/app/Activity;", "scope", "callerLocalEntry", "authExtra", "Landroid/os/Bundle;", "requestAuthorization", "optionalScope0", "optionalScope1", "saveToken", CJOuterPayManager.KEY_TOKEN, "setPpeHeader", "map", "", "ds_douyin_auth_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.dy.saas.auth.DouyinAuthManager, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class DouyinAuthManager {

    /* renamed from: a, reason: collision with root package name */
    public static final DouyinAuthManager f2004a = new DouyinAuthManager();

    /* renamed from: DouyinAuthManager, reason: collision with root package name */
    private static Application f2005b;

    /* renamed from: c, reason: collision with root package name */
    private static String f2006c;

    private DouyinAuthManager() {
    }

    public final void a(Application application, String str) {
        Application application2 = (Application) ZeusTransformUtils.wrapperContextForParams(application, Application.class, "com.byted.broadcast.lite");
        l.d(application2, "context");
        l.d(str, "clientKey");
        f2005b = application2;
        f2006c = str;
        com.bytedance.sdk.open.douyin.a_.a(new com.bytedance.sdk.open.douyin.DouyinAuthManager(str));
        TokenHelper.f2001a.a((Context) ZeusTransformUtils.preCheckCast(application2, Context.class, "com.byted.broadcast.lite"), str);
    }

    public static /* synthetic */ void a(DouyinAuthManager douyinAuthManager, Activity activity, AuthCallback authCallback, String str, String str2, Bundle bundle, int i, Object obj) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        AuthCallback authCallback2 = (AuthCallback) ZeusTransformUtils.wrapperContextForParams(authCallback, AuthCallback.class, "com.byted.broadcast.lite");
        if ((i & 4) != 0) {
            str = "user_info";
        }
        String str3 = str;
        if ((i & 8) != 0) {
            str2 = x.DouyinAuthManager(DefaultDouyinAuthorizeActivity.class).c();
        }
        String str4 = str2;
        if ((i & 16) != 0) {
            bundle = (Bundle) ZeusTransformUtils.preCheckCast((Object) null, Bundle.class, "com.byted.broadcast.lite");
        }
        douyinAuthManager.a(activity2, authCallback2, str3, str4, bundle);
    }

    public final void a(Activity activity, AuthCallback authCallback, String str, String str2, Bundle bundle) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        AuthCallback authCallback2 = (AuthCallback) ZeusTransformUtils.wrapperContextForParams(authCallback, AuthCallback.class, "com.byted.broadcast.lite");
        l.d(activity2, "activity");
        l.d(str, "scope");
        a(activity2, authCallback2, str, null, null, str2, bundle);
    }

    public final void a(Activity activity, AuthCallback authCallback, String str, String str2, String str3, String str4, Bundle bundle) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        AuthCallback authCallback2 = (AuthCallback) ZeusTransformUtils.wrapperContextForParams(authCallback, AuthCallback.class, "com.byted.broadcast.lite");
        l.d(activity2, "activity");
        l.d(str, "scope");
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(f2006c, CharSequence.class, "com.byted.broadcast.lite");
        if (charSequence == null || charSequence.length() == 0) {
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalAccessException("clientKey can not be empty"), Throwable.class, "com.byted.broadcast.lite"));
        }
        String str5 = f2006c;
        if (str5 == null) {
            l.a();
        }
        if (str4 == null) {
            l.a();
        }
        AccountManager.f1964a.a(activity2, new AuthConfig(str5, str, str2, str3, str4), authCallback2, bundle);
    }

    public final void a(String str, AuthCallback authCallback) {
        AuthCallback authCallback2 = (AuthCallback) ZeusTransformUtils.wrapperContextForParams(authCallback, AuthCallback.class, "com.byted.broadcast.lite");
        l.d(str, "refreshToken");
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(f2006c, CharSequence.class, "com.byted.broadcast.lite");
        if (charSequence == null || charSequence.length() == 0) {
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalAccessException("clientKey can not be empty"), Throwable.class, "com.byted.broadcast.lite"));
        }
        AccountManager accountManager = AccountManager.f1964a;
        String str2 = f2006c;
        if (str2 == null) {
            l.a();
        }
        accountManager.a(str, str2, authCallback2);
    }

    public final void a(Token token) {
        TokenHelper.f2001a.a(token);
    }

    public final Token a() {
        Token a2 = TokenHelper.f2001a.a();
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(a2 != null ? a2.getAccessToken() : null, CharSequence.class, "com.byted.broadcast.lite");
        if (!(charSequence == null || charSequence.length() == 0)) {
            CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.preCheckCast(a2 != null ? a2.getOpenId() : null, CharSequence.class, "com.byted.broadcast.lite");
            if (!(charSequence2 == null || charSequence2.length() == 0)) {
                return a2;
            }
        }
        return null;
    }
}
