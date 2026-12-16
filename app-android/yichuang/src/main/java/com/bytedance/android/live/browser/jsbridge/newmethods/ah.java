package com.bytedance.android.live.browser.jsbridge.newmethods;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.android.live.browser.jsbridge.IJsBridgeManager;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: KVMethods.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class ah {
    private static String a() {
        return "js_kv_methods_20191113";
    }

    public static void a(IJsBridgeManager iJsBridgeManager) {
        IJsBridgeManager iJsBridgeManager2 = (IJsBridgeManager) ZeusTransformUtils.wrapperContextForParams(iJsBridgeManager, IJsBridgeManager.class, "com.byted.broadcast.lite");
        iJsBridgeManager2.a("setStorage", (com.bytedance.ies.web.jsbridge2.f) new c());
        iJsBridgeManager2.a("getStorage", (com.bytedance.ies.web.jsbridge2.f) new a());
        iJsBridgeManager2.a("removeStorage", (com.bytedance.ies.web.jsbridge2.f) new b());
    }

    /* compiled from: KVMethods.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class a extends com.bytedance.ies.web.jsbridge2.f<JSONObject, JSONObject> {
        public /* synthetic */ Object invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
            return a((JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite"), gVar);
        }

        public JSONObject a(JSONObject jSONObject, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
            JSONObject jSONObject2 = new JSONObject();
            String optString = jSONObject.optString("fileName", "");
            SharedPreferences d = TextUtils.isEmpty(optString) ? ah.d(gVar) : ah.b(optString, gVar);
            if (TextUtils.equals(jSONObject.optString("type", ""), "all")) {
                Map<String, ?> all = d.getAll();
                JSONObject jSONObject3 = new JSONObject();
                if (all != null && !all.isEmpty()) {
                    for (String str : all.keySet()) {
                        if (str != null) {
                            jSONObject3.put(str.toString(), d.getString(str.toString(), ""));
                        }
                    }
                }
                jSONObject2.put("value", jSONObject3);
            } else {
                jSONObject2.put("value", d.getString(jSONObject.optString("key"), ""));
            }
            jSONObject2.put("code", 1);
            return jSONObject2;
        }
    }

    /* compiled from: KVMethods.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class b extends com.bytedance.ies.web.jsbridge2.f<JSONObject, JSONObject> {
        public /* synthetic */ Object invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
            return a((JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite"), gVar);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public JSONObject a(JSONObject jSONObject, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
            int i;
            boolean equals = TextUtils.equals(jSONObject.optString("type", ""), "all");
            JSONObject jSONObject2 = new JSONObject();
            if (equals) {
                i = ah.c(gVar).clear().commit();
            } else {
                i = ah.c(gVar).remove(jSONObject.optString("key")).commit();
            }
            jSONObject2.put("code", i);
            return jSONObject2;
        }
    }

    /* compiled from: KVMethods.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class c extends com.bytedance.ies.web.jsbridge2.f<JSONObject, JSONObject> {
        public /* synthetic */ Object invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
            return a((JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite"), gVar);
        }

        public JSONObject a(JSONObject jSONObject, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
            boolean commit = ah.c(gVar).putString(jSONObject.optString("key"), jSONObject.optString("value")).commit();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("code", commit ? 1 : 0);
            return jSONObject2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static SharedPreferences.Editor c(com.bytedance.ies.web.jsbridge2.g gVar) {
        return ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getSharedPreferences(a(), 0).edit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static SharedPreferences d(com.bytedance.ies.web.jsbridge2.g gVar) {
        return ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getSharedPreferences(a(), 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static SharedPreferences b(String str, com.bytedance.ies.web.jsbridge2.g gVar) {
        return ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getSharedPreferences(str, 0);
    }
}
