package com.bytedance.ies.web.jsbridge2;

import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: SerializeHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
class ai {
    private static boolean a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String a() {
        return "";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String a(Throwable th) {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("{\"code\":");
        sb.append(ZeusTransformUtils.instanceOf(th, aa.class) ? ((aa) ZeusTransformUtils.preCheckCast(th, aa.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a : 0);
        if (th == null || TextUtils.isEmpty(th.getMessage())) {
            str = "";
        } else {
            str = ",msg:\"" + th.getMessage() + "\"";
        }
        sb.append(str);
        sb.append("}");
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T> JSONObject a(T t) {
        if (!ZeusTransformUtils.instanceOf(t, JSONObject.class)) {
            return null;
        }
        try {
            ((JSONObject) ZeusTransformUtils.preCheckCast(t, JSONObject.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put("code", 1);
            return (JSONObject) ZeusTransformUtils.preCheckCast(t, JSONObject.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        } catch (JSONException unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T> String a(i iVar, T t) {
        if (ZeusTransformUtils.instanceOf(t, JSONObject.class) && a && iVar.a()) {
            JSONObject jSONObject = (JSONObject) ZeusTransformUtils.preCheckCast(t, JSONObject.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            try {
                jSONObject.put("code", 1);
                return jSONObject.toString();
            } catch (JSONException unused) {
            }
        }
        String a2 = iVar.a((i) t);
        if (TextUtils.isEmpty(a2)) {
            return "{\"code\":1}";
        }
        String substring = a ? a2.substring(1, a2.length() - 1) : "";
        String str = "{\"code\":1,\"__data\":" + a2;
        if (!substring.isEmpty()) {
            return str + "," + substring + "}";
        }
        return str + "}";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(boolean z) {
        a = z;
    }
}
