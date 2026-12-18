package glide.d_.b.k;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.apm.insight.entity.Header;
import com.apm.insight.nativecrash.NativeImpl;
import glide.d_.b.u.l;
import glide.d_.b.u.n;
import glide.d_.b.u.p;
import glide.d_.b.u.u;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class a {
    public JSONObject a;
    public Header b;

    public a() {
        this.a = new JSONObject();
    }

    public a(JSONObject jSONObject) {
        this.a = jSONObject;
    }

    public static boolean B(String str) {
        return glide.d_.b.v.c.a(str) > 960;
    }

    public static boolean D(String str) {
        return glide.d_.b.v.c.c(str) > 350;
    }

    public static a c(long j, Context context, String str) {
        a aVar = new a();
        aVar.l("is_dart", 1);
        aVar.l("crash_time", Long.valueOf(j));
        aVar.l("process_name", glide.d_.b.u.a.j(context));
        aVar.l("data", str);
        glide.d_.b.u.a.c(context, aVar.I());
        return aVar;
    }

    public static a d(long j, Context context, @Nullable Thread thread, @NonNull Throwable th) {
        if (j == 0) {
            j = System.currentTimeMillis();
        }
        a aVar = new a();
        aVar.l("isJava", 1);
        aVar.l("data", u.b(th));
        aVar.l("crash_time", Long.valueOf(j));
        aVar.l("process_name", glide.d_.b.u.a.j(context));
        if (!glide.d_.b.u.a.i(context)) {
            aVar.l("remote_process", 1);
        }
        String name = thread == null ? null : thread.getName();
        if (name != null) {
            aVar.l("crash_thread_name", name);
        }
        return aVar;
    }

    public static void m(JSONObject jSONObject, String str, String str2, String str3) {
        if (jSONObject == null) {
            return;
        }
        JSONObject optJSONObject = jSONObject.optJSONObject(str);
        if (optJSONObject == null) {
            try {
                optJSONObject = new JSONObject();
                jSONObject.put(str, optJSONObject);
            } catch (Throwable unused) {
                return;
            }
        }
        optJSONObject.put(str2, str3);
    }

    public static void n(JSONObject jSONObject, Throwable th) {
        String str = "npth_err_info";
        if (jSONObject.opt("npth_err_info") != null) {
            for (int i = 0; i < 5; i++) {
                if (jSONObject.opt("npth_err_info" + i) == null) {
                    try {
                        str = "npth_err_info" + i;
                    } catch (Throwable unused) {
                        return;
                    }
                }
            }
            return;
        }
        jSONObject.put(str, u.b(th));
    }

    public static void o(JSONObject jSONObject, Map<? extends String, ? extends String> map) {
        if (map != null) {
            try {
                for (Map.Entry<? extends String, ? extends String> entry : map.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static void p(JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            jSONObject.put("storage", jSONObject2);
        } catch (Throwable unused) {
        }
        long optLong = jSONObject2.optLong("inner_free");
        long optLong2 = jSONObject2.optLong("sdcard_free");
        long optLong3 = jSONObject2.optLong("inner_free_real");
        String str = "1M - 64M";
        String str2 = optLong <= 1024 ? "0 - 1K" : optLong <= 65536 ? "1K - 64K" : optLong <= 524288 ? "64K - 512K" : optLong <= 1048576 ? "512K - 1M" : optLong <= 67108864 ? "1M - 64M" : "64M - ";
        String str3 = optLong3 <= 1024 ? "0 - 1K" : optLong3 <= 65536 ? "1K - 64K" : optLong3 <= 524288 ? "64K - 512K" : optLong3 <= 1048576 ? "512K - 1M" : optLong3 <= 67108864 ? "1M - 64M" : "64M - ";
        if (optLong2 <= 1024) {
            str = "0 - 1K";
        } else if (optLong2 <= 65536) {
            str = "1K - 64K";
        } else if (optLong2 <= 524288) {
            str = "64K - 512K";
        } else if (optLong2 <= 1048576) {
            str = "512K - 1M";
        } else if (optLong2 > 67108864) {
            str = "64M - ";
        }
        m(jSONObject, "filters", "inner_free", str2);
        m(jSONObject, "filters", "inner_free_real", str3);
        m(jSONObject, "filters", "sdcard_free", str);
    }

    public static boolean r(String str) {
        return n.r(str).exists();
    }

    public static void w(JSONObject jSONObject, JSONObject jSONObject2) {
        Object opt;
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        if (jSONObject == null || jSONObject2 == null || jSONObject2.length() <= 0) {
            return;
        }
        try {
            Iterator<String> keys = jSONObject2.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                Object opt2 = jSONObject.opt(next);
                if (opt2 == null) {
                    opt = jSONObject2.opt(next);
                } else {
                    if (opt2 instanceof JSONObject) {
                        jSONObject3 = jSONObject.getJSONObject(next);
                        jSONObject4 = jSONObject2.getJSONObject(next);
                    } else if (opt2 instanceof JSONArray) {
                        JSONArray optJSONArray = jSONObject2.optJSONArray(next);
                        if (optJSONArray != null) {
                            JSONArray jSONArray = (JSONArray) opt2;
                            if (jSONArray.length() == 1 && (jSONArray.opt(0) instanceof JSONObject) && (optJSONArray.opt(0) instanceof JSONObject)) {
                                jSONObject3 = jSONArray.getJSONObject(0);
                                jSONObject4 = optJSONArray.getJSONObject(0);
                            } else {
                                for (int i = 0; i < optJSONArray.length(); i++) {
                                    jSONArray.put(optJSONArray.get(i));
                                }
                            }
                        }
                    } else {
                        opt = jSONObject2.opt(next);
                    }
                    w(jSONObject3, jSONObject4);
                }
                jSONObject.put(next, opt);
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    public static boolean x(String str) {
        return ((long) glide.d_.b.v.c.d(str)) > glide.d_.b.v.b.u();
    }

    public void A(@NonNull JSONObject jSONObject) {
        w(this.a, jSONObject);
    }

    public boolean C() {
        return B(glide.d_.b.n.w());
    }

    public JSONObject E(String str) {
        Object opt = I().opt("data");
        JSONObject optJSONObject = opt instanceof JSONArray ? ((JSONArray) opt).optJSONObject(0) : I();
        if (optJSONObject == null) {
            return new JSONObject();
        }
        JSONObject optJSONObject2 = optJSONObject.optJSONObject(str);
        if (optJSONObject2 != null) {
            return optJSONObject2;
        }
        JSONObject jSONObject = new JSONObject();
        l(str, jSONObject);
        return jSONObject;
    }

    public boolean F() {
        return D(glide.d_.b.n.w());
    }

    public boolean G() {
        return x(glide.d_.b.n.w());
    }

    public boolean H() {
        return r(glide.d_.b.n.w());
    }

    public JSONObject I() {
        return this.a;
    }

    public Header J() {
        if (this.b == null) {
            Header header = new Header(glide.d_.b.n.x());
            this.b = header;
            e(header);
        }
        return this.b;
    }

    public a a(int i, String str) {
        try {
            this.a.put("miniapp_id", i);
            this.a.put("miniapp_version", str);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return this;
    }

    public a b(long j) {
        try {
            l("app_start_time", Long.valueOf(j));
            l("app_start_time_readable", new SimpleDateFormat("yyyy_MM_dd_HH_mm_ss", Locale.getDefault()).format(new Date(j)));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return this;
    }

    public a e(Header header) {
        l("header", header.s());
        this.b = header;
        return this;
    }

    public a f(glide.d_.b.w.a.b bVar) {
        l("activity_trace", bVar.J());
        h("activity_track", bVar.N());
        return this;
    }

    public a g(String str, String str2) {
        Object opt = I().opt("data");
        m(opt instanceof JSONArray ? ((JSONArray) opt).optJSONObject(0) : I(), "filters", str, str2);
        return this;
    }

    public a h(String str, JSONArray jSONArray) {
        JSONObject optJSONObject = I().optJSONObject("custom_long");
        if (optJSONObject == null) {
            optJSONObject = new JSONObject();
            l("custom_long", optJSONObject);
        }
        try {
            optJSONObject.put(str, jSONArray);
        } catch (JSONException unused) {
        }
        return this;
    }

    public a i(List<String> list) {
        JSONArray jSONArray = new JSONArray();
        if (list == null || list.isEmpty()) {
            l("patch_info", jSONArray);
            return this;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        l("patch_info", jSONArray);
        return this;
    }

    public a j(Map<String, Integer> map) {
        JSONArray jSONArray = new JSONArray();
        if (map == null) {
            this.a.put("plugin_info", jSONArray);
            return this;
        }
        for (String str : map.keySet()) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("package_name", str);
            jSONObject.put("version_code", map.get(str));
            jSONArray.put(jSONObject);
        }
        this.a.put("plugin_info", jSONArray);
        return this;
    }

    public a k(JSONObject jSONObject) {
        l("header", jSONObject);
        return this;
    }

    public void l(@NonNull String str, @Nullable Object obj) {
        try {
            this.a.put(str, obj);
        } catch (Exception e2) {
            p.h(e2);
        }
    }

    public boolean q() {
        return I().opt("data") instanceof JSONArray ? !l.h(((JSONArray) r0).optJSONObject(0), "logcat") : !l.h(this.a, "logcat");
    }

    public a s(String str, String str2) {
        Object opt = I().opt("data");
        m(opt instanceof JSONArray ? ((JSONArray) opt).optJSONObject(0) : I(), "custom", str, str2);
        return this;
    }

    public a t(Map<Integer, String> map) {
        if (map != null && map.size() > 0) {
            JSONObject jSONObject = new JSONObject();
            for (Integer num : map.keySet()) {
                try {
                    jSONObject.put(String.valueOf(num), map.get(num));
                } catch (JSONException e2) {
                    p.h(e2);
                }
            }
            try {
                this.a.put("sdk_info", jSONObject);
            } catch (JSONException e3) {
                e3.printStackTrace();
            }
        }
        return this;
    }

    public a u(JSONObject jSONObject) {
        p(this.a, jSONObject);
        return this;
    }

    public void v() {
        g("has_logcat", String.valueOf(q()));
    }

    public a y(Map<? extends String, ? extends String> map) {
        if (map != null) {
            JSONObject E = E("filters");
            for (Map.Entry<? extends String, ? extends String> entry : map.entrySet()) {
                try {
                    E.put(entry.getKey(), entry.getValue());
                } catch (JSONException unused) {
                }
            }
            l("filters", E);
        }
        return this;
    }

    public void z() {
        g("is_64_devices", String.valueOf(Header.f()));
        g("is_64_runtime", String.valueOf(NativeImpl.u()));
        g("is_x86_devices", String.valueOf(Header.i()));
    }
}
