package com.bytedance.android.dy.saas.auth.account;

import android.content.Context;
import com.android.ttcjpaysdk.integrated.counter.outerpay.CJOuterPayManager;
import com.bytedance.android.dy.saas.auth.Token;
import com.bytedance.android.dy.sdk.auth.CommonTokenHelper;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.internal.l;
import kotlin.o;
import kotlin.p;
import kotlin.u;

/* compiled from: CommonTokenWrapper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u0006\u0010\r\u001a\u00020\u000eJ\u0010\u0010\u000f\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/dy/saas/auth/account/CommonTokenWrapper;", "", "()V", "commonTokenStorageExistFlag", "", "getCacheToken", "Lcom/bytedance/android/dy/saas/auth/Token;", "init", "", "context", "Landroid/content/Context;", "clientKey", "", "isCommonTokenStorageExist", "", "saveToken", CJOuterPayManager.KEY_TOKEN, "ds_douyin_auth_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.dy.saas.auth.a.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CommonTokenWrapper {

    /* renamed from: a, reason: collision with root package name */
    public static final CommonTokenWrapper f1994a = new CommonTokenWrapper();

    /* renamed from: b, reason: collision with root package name */
    private static int f1995b = -1;

    private CommonTokenWrapper() {
    }

    public final boolean a() {
        int i;
        if (f1995b == -1) {
            try {
                ZeusTransformUtils.forName("com.bytedance.android.dy.sdk.auth.CommonTokenHelper", "com.byted.broadcast.lite");
                i = 1;
            } catch (Exception unused) {
                i = 0;
            }
            f1995b = i;
        }
        return f1995b == 1;
    }

    public final void a(Context context, String str) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(str, "clientKey");
        try {
            o.a aVar = o.a;
            CommonTokenHelper.init(context2, str);
            o.f(ab.a);
        } catch (Throwable th) {
            o.a aVar2 = o.a;
            o.f(p.a(th));
        }
    }

    public final void a(Token token) {
        try {
            o.a aVar = o.a;
            if (token != null) {
                String accessToken = token.getAccessToken();
                if (accessToken != null) {
                    if (((CharSequence) ZeusTransformUtils.preCheckCast(accessToken, CharSequence.class, "com.byted.broadcast.lite")).length() == 0) {
                    }
                }
                Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
                map.put("access_token", token.getAccessToken());
                map.put("open_id", token.getOpenId());
                map.put("expire_at", Long.valueOf(token.getExpireAt()));
                map.put("refresh_token_expire_at", Long.valueOf(token.getRefreshTokenExpireAt()));
                map.put("refresh_token", token.getRefreshToken());
                CommonTokenHelper.saveToken(map);
                o.f(ab.a);
                return;
            }
            CommonTokenHelper.saveToken((Map) null);
        } catch (Throwable th) {
            o.a aVar2 = o.a;
            o.f(p.a(th));
        }
    }

    public final Token b() {
        Map cacheTokenInfo;
        String str;
        String str2;
        long j;
        try {
            o.a aVar = o.a;
            cacheTokenInfo = CommonTokenHelper.getCacheTokenInfo();
        } catch (Throwable th) {
            o.a aVar2 = o.a;
            o.f(p.a(th));
        }
        if (cacheTokenInfo == null) {
            o.f((Object) null);
            return null;
        }
        String str3 = "";
        if (ZeusTransformUtils.instanceOf(cacheTokenInfo.get("access_token"), String.class)) {
            Object obj = cacheTokenInfo.get("access_token");
            if (obj == null) {
                throw new u("null cannot be cast to non-null type kotlin.String");
            }
            str = (String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite");
        } else {
            str = "";
        }
        if (ZeusTransformUtils.instanceOf(cacheTokenInfo.get("open_id"), String.class)) {
            Object obj2 = cacheTokenInfo.get("open_id");
            if (obj2 == null) {
                throw new u("null cannot be cast to non-null type kotlin.String");
            }
            str2 = (String) ZeusTransformUtils.preCheckCast(obj2, String.class, "com.byted.broadcast.lite");
        } else {
            str2 = "";
        }
        long j2 = 0;
        if (ZeusTransformUtils.instanceOf(cacheTokenInfo.get("expire_at"), Long.class)) {
            Object obj3 = cacheTokenInfo.get("expire_at");
            if (obj3 == null) {
                throw new u("null cannot be cast to non-null type kotlin.Long");
            }
            j = ((Long) ZeusTransformUtils.preCheckCast(obj3, Long.class, "com.byted.broadcast.lite")).longValue();
        } else {
            j = 0;
        }
        if (ZeusTransformUtils.instanceOf(cacheTokenInfo.get("refresh_token_expire_at"), Long.class)) {
            Object obj4 = cacheTokenInfo.get("refresh_token_expire_at");
            if (obj4 == null) {
                throw new u("null cannot be cast to non-null type kotlin.Long");
            }
            j2 = ((Long) ZeusTransformUtils.preCheckCast(obj4, Long.class, "com.byted.broadcast.lite")).longValue();
        }
        long j3 = j2;
        if (ZeusTransformUtils.instanceOf(cacheTokenInfo.get("refresh_token"), String.class)) {
            Object obj5 = cacheTokenInfo.get("refresh_token");
            if (obj5 == null) {
                throw new u("null cannot be cast to non-null type kotlin.String");
            }
            str3 = (String) ZeusTransformUtils.preCheckCast(obj5, String.class, "com.byted.broadcast.lite");
        }
        return new Token(str, str2, j, j3, str3);
    }
}
