package com.bytedance.sdk.open.aweme.authorize;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.sdk.open.aweme.authorize.model.Authorization;
import com.bytedance.sdk.open.aweme.authorize.model.VerifyObject;
import com.bytedance.sdk.open.aweme.core.OpenOptionService;
import com.bytedance.sdk.open.aweme.core.OpenServiceManager;
import com.bytedance.sdk.open.aweme.f.d;
import com.bytedance.sdk.open.aweme.f.e;
import com.bytedance.sdk.open.aweme.f.f;
import com.bytedance.sdk.open.aweme.f.g;
import com.bytedance.sdk.open.aweme.f.h;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c {
    private static String a() {
        OpenOptionService openOptionService;
        HashMap<String, String> commonParams;
        if (!g.b() && (openOptionService = (OpenOptionService) ZeusTransformUtils.preCheckCast(OpenServiceManager.getInst().getService(OpenOptionService.class), OpenOptionService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null && (commonParams = openOptionService.getCommonParams()) != null && !commonParams.isEmpty()) {
            JSONObject jSONObject = new JSONObject();
            try {
                Iterator<Map.Entry<String, String>> it = commonParams.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    jSONObject.putOpt((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), entry.getValue());
                }
                return jSONObject.toString();
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public static String a(Context context, Authorization.Request request, String str, String str2, String str3) {
        String str4;
        String str5;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(request.optionalScope1)) {
            for (String str6 : request.optionalScope1.split(",")) {
                if (sb.length() > 0) {
                    sb.append(",");
                }
                sb.append(str6 + ",1");
            }
        }
        if (!TextUtils.isEmpty(request.optionalScope0)) {
            for (String str7 : request.optionalScope0.split(",")) {
                if (sb.length() > 0) {
                    sb.append(",");
                }
                sb.append(str7 + ",0");
            }
        }
        StringBuilder sb2 = new StringBuilder();
        String str8 = request.scope;
        if (str8 != null) {
            sb2.append(str8);
        }
        VerifyObject verifyObject = request.verifyObject;
        if (verifyObject != null && verifyObject.verifyScope != null) {
            if (sb2.length() > 0) {
                sb2.append(',');
            }
            sb2.append(request.verifyObject.verifyScope);
        }
        List<String> a = h.a(context2, request.getCallerPackage());
        Bundle bundle = request.extras;
        if (bundle != null) {
            str5 = bundle.getString("live_enter_from", "");
            str4 = bundle.getString("enter_from", "auth_login");
        } else {
            str4 = "auth_login";
            str5 = "";
        }
        Uri.Builder appendQueryParameter = new Uri.Builder().scheme(str).authority(str2).path(str3).appendQueryParameter("response_type", "code").appendQueryParameter("redirect_uri", request.redirectUri).appendQueryParameter("client_key", request.getClientKey()).appendQueryParameter("state", request.state).appendQueryParameter("from", "opensdk").appendQueryParameter("scope", sb2.toString()).appendQueryParameter("optionalScope", sb.toString()).appendQueryParameter("signature", h.a(a)).appendQueryParameter("app_identity", e.a(request.getCallerPackage())).appendQueryParameter("device_platform", "android").appendQueryParameter("live_enter_from", str5).appendQueryParameter("enter_from", TextUtils.isEmpty(str4) ? "auth_login" : str4).appendQueryParameter("is_wifi", String.valueOf(f.b(context2).a())).appendQueryParameter("comment_id", TextUtils.isEmpty(request.commentId) ? "" : request.commentId).appendQueryParameter("is_other_account_auth", request.isOtherAccountAuth ? "1" : Room.USER_FROM_FOLLOW).appendQueryParameter("support_version", "1").appendQueryParameter("web_auth_type", request.webAuthType);
        String a2 = a();
        if (!TextUtils.isEmpty(a2)) {
            appendQueryParameter.appendQueryParameter("common_params", a2);
        }
        d.b("WebViewHelper", appendQueryParameter.build().toString());
        return appendQueryParameter.build().toString();
    }
}
