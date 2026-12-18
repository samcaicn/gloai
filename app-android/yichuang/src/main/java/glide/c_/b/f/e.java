package glide.c_.b.f;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import cn.sharesdk.onekeyshare.BuildConfig;
import glide.c_.b.a.i;
import glide.c_.b.e.a;
import glide.c_.b.j.m;
import glide.c_.b.j.n;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public abstract class e {
    public boolean a = true;
    public boolean b = true;

    public static String e(a.b bVar, String str) {
        Map<String, List<String>> map;
        List<String> list;
        if (bVar == null || str == null || (map = bVar.a) == null || (list = map.get(str)) == null) {
            return null;
        }
        return TextUtils.join(",", list);
    }

    public static JSONObject j(String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("type", str);
        jSONObject2.put("method", str2);
        jSONObject.put("action", jSONObject2);
        return jSONObject;
    }

    public static boolean k(a.b bVar) {
        return Boolean.valueOf(e(bVar, "msp-gzip")).booleanValue();
    }

    public b a(Context context) {
        return b(context, BuildConfig.FLAVOR);
    }

    public b b(Context context, String str) {
        return c(context, str, m.a(context));
    }

    public b c(Context context, String str, String str2) {
        return d(context, str, str2, true);
    }

    public b d(Context context, String str, String str2, boolean z) {
        glide.c_.b.j.d.c(BuildConfig.FLAVOR, "PacketTask::request url >" + str2);
        c cVar = new c(this.b);
        d c2 = cVar.c(new b(n(), f(str, i())), this.a);
        a.b a = glide.c_.b.e.a.a(context, new a.C0026a(str2, h(c2.a(), str), c2.b()));
        if (a != null) {
            b b = cVar.b(new d(k(a), a.b));
            return (b != null && l(b.a()) && z) ? d(context, str, str2, false) : b;
        }
        throw new RuntimeException("Response is null.");
    }

    public String f(String str, JSONObject jSONObject) {
        glide.c_.b.h.b a = glide.c_.b.h.b.a();
        glide.c_.b.i.b a2 = glide.c_.b.i.b.a(a.c());
        JSONObject a3 = glide.c_.b.j.c.a(new JSONObject(), jSONObject);
        try {
            a3.put("tid", a2.b());
            a3.put("user_agent", a.d().d(a2));
            a3.put("has_alipay", n.r(a.c(), i.f790d));
            a3.put("has_msp_app", n.j(a.c()));
            a3.put("external_info", str);
            a3.put("app_key", "2014052600006128");
            a3.put("utdid", a.f());
            a3.put("new_client_key", a2.e());
            a3.put("pa", a.d().a(a.c()));
        } catch (Throwable th) {
            glide.c_.b.j.d.b(th);
        }
        return a3.toString();
    }

    public String g(HashMap<String, String> hashMap, HashMap<String, String> hashMap2) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        if (hashMap != null) {
            for (Map.Entry<String, String> entry : hashMap.entrySet()) {
                jSONObject2.put(entry.getKey(), entry.getValue());
            }
        }
        if (hashMap2 != null) {
            JSONObject jSONObject3 = new JSONObject();
            for (Map.Entry<String, String> entry2 : hashMap2.entrySet()) {
                jSONObject3.put(entry2.getKey(), entry2.getValue());
            }
            jSONObject2.put("params", jSONObject3);
        }
        jSONObject.put("data", jSONObject2);
        return jSONObject.toString();
    }

    public Map<String, String> h(boolean z, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("msp-gzip", String.valueOf(z));
        hashMap.put("Operation-Type", "alipay.msp.cashier.dispatch.bytes");
        hashMap.put("content-type", "application/octet-stream");
        hashMap.put("Version", "2.0");
        hashMap.put("AppId", "TAOBAO");
        hashMap.put("Msp-Param", a.a(str));
        hashMap.put("des-mode", "CBC");
        return hashMap;
    }

    public abstract JSONObject i();

    public final boolean l(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(str).getJSONObject("data");
            if (!jSONObject.has("params")) {
                return false;
            }
            String optString = jSONObject.getJSONObject("params").optString("public_key", null);
            if (TextUtils.isEmpty(optString)) {
                return false;
            }
            glide.c_.b.h.b.a().d().e(optString);
            return true;
        } catch (JSONException e2) {
            glide.c_.b.j.d.b(e2);
            return false;
        }
    }

    public String m() {
        return "4.9.0";
    }

    public String n() {
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("device", Build.MODEL);
        hashMap.put("namespace", "com.alipay.mobilecashier");
        hashMap.put("api_name", "com.alipay.mcpay");
        hashMap.put("api_version", m());
        return g(hashMap, new HashMap<>());
    }
}
