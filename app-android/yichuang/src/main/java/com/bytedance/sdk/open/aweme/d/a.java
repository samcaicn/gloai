package com.bytedance.sdk.open.aweme.d;

import android.text.TextUtils;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.sdk.open.aweme.authorize.model.Authorization;
import com.bytedance.sdk.open.aweme.authorize.model.VerifyObject;
import com.bytedance.sdk.open.aweme.c.a;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    public static void a(Authorization.Request request, String str) {
        a(request, str, false);
    }

    public static void a(Authorization.Request request, String str, boolean z) {
        if (request == null) {
            return;
        }
        a.C0098a a = new a.C0098a("dysdk_api_auth").a("auth_host_type", str).a("support_open_fragment", Integer.valueOf(z ? 1 : 0)).a("scope", request.scope).a("scope_option", request.optionalScope0).a("scope_option_checked", request.optionalScope1);
        VerifyObject verifyObject = request.verifyObject;
        if (verifyObject != null) {
            a.a("verify_scope", verifyObject.verifyScope);
            a.a("verify_openid", request.verifyObject.verifyOpenId);
            a.a("verify_tic", request.verifyObject.verifyTic);
        }
        a.a().b();
    }

    public static void a(String str) {
        new a.C0098a("dysdk_api_invoke").a("api_name", str).a().b();
    }

    public static void a(String str, String str2) {
        new a.C0098a("dysdk_call_host").a("host", b(str)).a("api_name", str2).a().b();
    }

    public static String b(String str) {
        return TextUtils.equals("com.ss.android.ugc.aweme", str) ? "douyin" : TextUtils.equals("com.ss.android.ugc.aweme.lite", str) ? "douyinLite" : TextUtils.equals(AppConstants.LIVE_STREAM_PKG, str) ? "dyhts" : TextUtils.equals("com.ss.android.ugc.aweme.hubble", str) ? "douyinSearch" : TextUtils.equals("com.ss.android.yumme.video", str) ? "douyinSelect" : "";
    }
}
