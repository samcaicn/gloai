package com.bytedance.android.dy.saas.auth.account;

import android.content.Context;
import com.android.ttcjpaysdk.integrated.counter.outerpay.CJOuterPayManager;
import com.bytedance.android.dy.saas.auth.Token;
import com.bytedance.android.dy.saas.auth.utils.EncryptUtils;
import com.bytedance.android.dy.saas.auth.utils.SecStorage;
import com.bytedance.android.dy.saas.auth.utils.c;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: TokenHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\b\u001a\u00020\u0004H\u0002J\b\u0010\t\u001a\u0004\u0018\u00010\u0004J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0012\u0010\u0010\u001a\u00020\u000b2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0004J\u0018\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/dy/saas/auth/account/TokenHelper;", "", "()V", "Empty", "Lcom/bytedance/android/dy/saas/auth/Token;", "cacheToken", "secStorage", "Lcom/bytedance/android/dy/saas/auth/utils/SecStorage;", "fetchToken", "getCacheToken", "init", "", "context", "Landroid/content/Context;", "clientKey", "", "saveToken", CJOuterPayManager.KEY_TOKEN, "syncLocalToken", "ds_douyin_auth_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.dy.saas.auth.a.h, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class TokenHelper {

    /* renamed from: b, reason: collision with root package name */
    private static SecStorage f2002b;

    /* renamed from: c, reason: collision with root package name */
    private static Token f2003c;

    /* renamed from: a, reason: collision with root package name */
    public static final TokenHelper f2001a = new TokenHelper();
    private static final Token d = new Token("", "", 0, 0, "");

    private TokenHelper() {
    }

    public final void a(Context context, String str) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(str, "clientKey");
        if (CommonTokenWrapper.f1994a.a()) {
            CommonTokenWrapper.f1994a.a(context2, str);
            b(context2, str);
            return;
        }
        String a2 = EncryptUtils.f2007a.a(str);
        if (a2 == null) {
            throw new u("null cannot be cast to non-null type java.lang.String");
        }
        String substring = a2.substring(0, 5);
        l.b(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        f2002b = c.a(context2, "sp_token", 0, substring);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002d, code lost:
    
        if ((((java.lang.CharSequence) com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, java.lang.CharSequence.class, "com.byted.broadcast.lite")).length() == 0) == true) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void b(android.content.Context r6, java.lang.String r7) {
        /*
            r5 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r6, r0, r1)
            android.content.Context r6 = (android.content.Context) r6
            kotlin.o$a r0 = kotlin.o.a     // Catch: java.lang.Throwable -> L95
            com.bytedance.android.dy.saas.auth.a.e r0 = com.bytedance.android.dy.saas.auth.account.CommonTokenWrapper.f1994a     // Catch: java.lang.Throwable -> L95
            com.bytedance.android.dy.saas.auth.c r0 = r0.b()     // Catch: java.lang.Throwable -> L95
            r2 = 0
            r3 = 1
            if (r0 == 0) goto L2f
            java.lang.String r0 = r0.getAccessToken()     // Catch: java.lang.Throwable -> L95
            if (r0 == 0) goto L87
            java.lang.Class<java.lang.CharSequence> r4 = java.lang.CharSequence.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r4, r1)     // Catch: java.lang.Throwable -> L95
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0     // Catch: java.lang.Throwable -> L95
            int r0 = r0.length()     // Catch: java.lang.Throwable -> L95
            if (r0 != 0) goto L2c
            r0 = 1
            goto L2d
        L2c:
            r0 = 0
        L2d:
            if (r0 != r3) goto L87
        L2f:
            com.bytedance.android.dy.saas.auth.b.a r0 = com.bytedance.android.dy.saas.auth.utils.EncryptUtils.f2007a     // Catch: java.lang.Throwable -> L95
            java.lang.String r7 = r0.a(r7)     // Catch: java.lang.Throwable -> L95
            r0 = 5
            if (r7 == 0) goto L8d
            java.lang.String r7 = r7.substring(r2, r0)     // Catch: java.lang.Throwable -> L95
            java.lang.String r0 = "(this as java.lang.Strin…ing(startIndex, endIndex)"
            kotlin.jvm.internal.l.b(r7, r0)     // Catch: java.lang.Throwable -> L95
            java.lang.String r0 = "sp_token"
            com.bytedance.android.dy.saas.auth.b.b r6 = com.bytedance.android.dy.saas.auth.utils.c.a(r6, r0, r2, r7)     // Catch: java.lang.Throwable -> L95
            com.bytedance.android.dy.saas.auth.account.TokenHelper.f2002b = r6     // Catch: java.lang.Throwable -> L95
            com.bytedance.android.dy.saas.auth.a.h r6 = com.bytedance.android.dy.saas.auth.account.TokenHelper.f2001a     // Catch: java.lang.Throwable -> L95
            com.bytedance.android.dy.saas.auth.c r6 = r6.b()     // Catch: java.lang.Throwable -> L95
            if (r6 == 0) goto L87
            java.lang.String r7 = r6.getAccessToken()     // Catch: java.lang.Throwable -> L95
            if (r7 == 0) goto L87
            java.lang.Class<java.lang.CharSequence> r0 = java.lang.CharSequence.class
            java.lang.Object r7 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r7, r0, r1)     // Catch: java.lang.Throwable -> L95
            java.lang.CharSequence r7 = (java.lang.CharSequence) r7     // Catch: java.lang.Throwable -> L95
            int r7 = r7.length()     // Catch: java.lang.Throwable -> L95
            if (r7 <= 0) goto L68
            r7 = 1
            goto L69
        L68:
            r7 = 0
        L69:
            if (r7 != r3) goto L87
            java.lang.String r7 = r6.getOpenId()     // Catch: java.lang.Throwable -> L95
            if (r7 == 0) goto L87
            java.lang.Class<java.lang.CharSequence> r0 = java.lang.CharSequence.class
            java.lang.Object r7 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r7, r0, r1)     // Catch: java.lang.Throwable -> L95
            java.lang.CharSequence r7 = (java.lang.CharSequence) r7     // Catch: java.lang.Throwable -> L95
            int r7 = r7.length()     // Catch: java.lang.Throwable -> L95
            if (r7 <= 0) goto L80
            r2 = 1
        L80:
            if (r2 != r3) goto L87
            com.bytedance.android.dy.saas.auth.a.e r7 = com.bytedance.android.dy.saas.auth.account.CommonTokenWrapper.f1994a     // Catch: java.lang.Throwable -> L95
            r7.a(r6)     // Catch: java.lang.Throwable -> L95
        L87:
            kotlin.ab r6 = kotlin.ab.a     // Catch: java.lang.Throwable -> L95
            kotlin.o.f(r6)     // Catch: java.lang.Throwable -> L95
            goto L9f
        L8d:
            kotlin.u r6 = new kotlin.u     // Catch: java.lang.Throwable -> L95
            java.lang.String r7 = "null cannot be cast to non-null type java.lang.String"
            r6.<init>(r7)     // Catch: java.lang.Throwable -> L95
            throw r6     // Catch: java.lang.Throwable -> L95
        L95:
            r6 = move-exception
            kotlin.o$a r7 = kotlin.o.a
            java.lang.Object r6 = kotlin.p.a(r6)
            kotlin.o.f(r6)
        L9f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.dy.saas.auth.account.TokenHelper.b(android.content.Context, java.lang.String):void");
    }

    public final void a(Token token) {
        SecStorage.b a2;
        if (CommonTokenWrapper.f1994a.a()) {
            if (token == null || l.a(token, d)) {
                CommonTokenWrapper.f1994a.a(null);
                return;
            } else {
                CommonTokenWrapper.f1994a.a(token);
                return;
            }
        }
        f2003c = token;
        SecStorage secStorage = f2002b;
        if (secStorage == null || (a2 = secStorage.a()) == null) {
            return;
        }
        a2.a("access_token", token != null ? token.getAccessToken() : null);
        a2.a("open_id", token != null ? token.getOpenId() : null);
        a2.a("expire_at", token != null ? Long.valueOf(token.getExpireAt()) : null);
        a2.a("refresh_token_expire_at", token != null ? Long.valueOf(token.getRefreshTokenExpireAt()) : null);
        a2.a("refresh_token", token != null ? token.getRefreshToken() : null);
        a2.a();
    }

    public final Token a() {
        String accessToken;
        if (CommonTokenWrapper.f1994a.a()) {
            Token b2 = CommonTokenWrapper.f1994a.b();
            return b2 != null ? b2 : d;
        }
        Token token = f2003c;
        if (token == null || (token != null && (accessToken = token.getAccessToken()) != null && !accessToken.equals(b().getAccessToken()))) {
            f2003c = b();
        }
        return f2003c;
    }

    private final Token b() {
        SecStorage secStorage = f2002b;
        if (secStorage != null) {
            return new Token(secStorage.a("access_token", ""), secStorage.a("open_id", ""), secStorage.a("expire_at", 0L), secStorage.a("refresh_token_expire_at", 0L), secStorage.a("refresh_token", ""));
        }
        return d;
    }
}
