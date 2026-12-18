package glide.d_.b.w;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import java.io.File;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class p {
    public static JSONObject a = new JSONObject();

    public static void a(@Nullable JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            String c2 = b.c(jSONObject);
            File file = new File(glide.d_.b.u.n.H(glide.d_.b.n.x()), "apminsight/configCrash/configNative");
            if (c2 != null) {
                JSONObject jSONObject2 = new JSONObject(c2);
                a = jSONObject2;
                glide.d_.b.u.i.n(file, g(jSONObject2), false);
            } else {
                a = new JSONObject();
            }
        } catch (JSONException unused) {
        } catch (Throwable th) {
            glide.d_.b.d.a().c("NPTH_CATCH", th);
        }
    }

    public static boolean b(String str, g gVar) {
        if (a == null) {
            return false;
        }
        if (gVar == null) {
            gVar = new g();
        }
        JSONObject optJSONObject = a.optJSONObject(str);
        if (optJSONObject == null || c(optJSONObject.optJSONArray("disable"), gVar)) {
            return false;
        }
        return c(optJSONObject.optJSONArray("enable"), gVar);
    }

    public static boolean c(JSONArray jSONArray, g gVar) {
        if (glide.d_.b.u.l.f(jSONArray)) {
            return false;
        }
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject optJSONObject = jSONArray.optJSONObject(i);
            if (optJSONObject == null) {
                glide.d_.b.d.a().c("NPTH_CATCH", new IllegalArgumentException("err config: " + jSONArray));
            } else if (d(optJSONObject, gVar)) {
                return true;
            }
        }
        return false;
    }

    public static boolean d(JSONObject jSONObject, g gVar) {
        StringBuilder sb;
        Iterator<String> keys = jSONObject.keys();
        boolean z = false;
        while (keys.hasNext()) {
            String next = keys.next();
            if (!TextUtils.isEmpty(next)) {
                z = true;
                if (next.startsWith("header_")) {
                    if (!e(jSONObject.optJSONObject(next), gVar.b(next.substring(7)))) {
                        sb = new StringBuilder();
                        sb.append("not match ");
                        sb.append(next);
                        glide.d_.b.u.p.a(sb.toString());
                        return false;
                    }
                } else if (!next.startsWith("java_")) {
                    glide.d_.b.u.p.a("no rules match " + next);
                } else if (!e(jSONObject.optJSONObject(next), gVar.a(next.substring(5)))) {
                    sb = new StringBuilder();
                    sb.append("not match ");
                    sb.append(next);
                    glide.d_.b.u.p.a(sb.toString());
                    return false;
                }
            }
        }
        return z;
    }

    public static boolean e(JSONObject jSONObject, Object obj) {
        JSONArray optJSONArray = jSONObject.optJSONArray("values");
        if (optJSONArray.length() == 0) {
            return false;
        }
        String optString = jSONObject.optString("op");
        String valueOf = String.valueOf(obj);
        if (optString.equals("=")) {
            return valueOf.equals(String.valueOf(optJSONArray.opt(0)));
        }
        if (optString.equals("in")) {
            for (int i = 0; i < optJSONArray.length(); i++) {
                if (String.valueOf(optJSONArray.opt(i)).equals(valueOf)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static JSONArray f(JSONArray jSONArray, g gVar) {
        JSONArray jSONArray2 = new JSONArray();
        if (glide.d_.b.u.l.f(jSONArray)) {
            return jSONArray2;
        }
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject optJSONObject = jSONArray.optJSONObject(i);
            if (optJSONObject == null) {
                glide.d_.b.d.a().c("NPTH_CATCH", new IllegalArgumentException("err config: " + jSONArray));
            } else if (d(optJSONObject, gVar)) {
                jSONArray2.put(optJSONObject);
            }
        }
        return jSONArray2;
    }

    public static JSONObject g(JSONObject jSONObject) {
        StringBuilder sb;
        String str;
        Iterator<String> keys = jSONObject.keys();
        g gVar = new g();
        JSONObject jSONObject2 = new JSONObject();
        while (keys.hasNext()) {
            String next = keys.next();
            if (!"configType".equals(next)) {
                JSONObject optJSONObject = jSONObject.optJSONObject(next);
                if (optJSONObject == null) {
                    glide.d_.b.d.a().c("NPTH_CATCH", new IllegalArgumentException("err config with key: " + next));
                } else {
                    if (c(optJSONObject.optJSONArray("disable"), gVar)) {
                        sb = new StringBuilder();
                        str = "match diable ";
                    } else {
                        JSONArray f2 = f(optJSONObject.optJSONArray("enable"), gVar);
                        if (glide.d_.b.u.l.f(f2)) {
                            sb = new StringBuilder();
                            str = "not match ";
                        } else {
                            try {
                                jSONObject2.put(next, new JSONObject().put("enable", f2));
                            } catch (JSONException unused) {
                            }
                        }
                    }
                    sb.append(str);
                    sb.append(next);
                    glide.d_.b.u.p.a(sb.toString());
                }
            }
        }
        return jSONObject2;
    }
}
