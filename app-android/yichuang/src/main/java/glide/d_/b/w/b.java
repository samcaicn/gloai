package glide.d_.b.w;

import androidx.annotation.Nullable;
import glide.d_.b.t.a;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class b {
    static {
        new ConcurrentLinkedQueue();
    }

    public static int a(int i, String... strArr) {
        return glide.d_.b.u.l.a(d(), i, strArr);
    }

    public static int b(String... strArr) {
        return glide.d_.b.u.l.a(d(), -1, strArr);
    }

    @Nullable
    public static String c(@Nullable JSONObject jSONObject) {
        JSONObject optJSONObject;
        if (jSONObject == null || (optJSONObject = jSONObject.optJSONObject("exception_modules")) == null) {
            return null;
        }
        return optJSONObject.optString("npth");
    }

    @Nullable
    public static JSONObject d() {
        return glide.g(glide.d_.b.n.b().g());
    }

    @Nullable
    public static JSONObject e(JSONArray jSONArray, String str) {
        if (jSONArray != null && jSONArray.length() != 0) {
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i).optJSONObject(str);
                if (optJSONObject != null) {
                    return optJSONObject;
                }
            }
        }
        return null;
    }

    public static void f(JSONArray jSONArray, boolean z) {
        if (jSONArray == null) {
            return;
        }
        glide.d_.b.u.p.c("apmconfig", "fromnet " + z + " : " + jSONArray);
        if (z) {
            glide.d_.b.t.n.i();
        }
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                JSONObject optJSONObject = jSONArray.optJSONObject(i);
                String next = optJSONObject.keys().next();
                JSONObject optJSONObject2 = optJSONObject.optJSONObject(next);
                glide.d_.b.u.p.a("update config " + next + " : " + optJSONObject2);
                glide.b(next, optJSONObject2);
                if (z) {
                    glide.d_.b.t.n.a(next);
                }
            } catch (Throwable unused) {
            }
        }
        p.a(e(jSONArray, String.valueOf(glide.d_.b.n.b().g())));
        if (z) {
            glide.d_.b.t.n.b(false, jSONArray);
        }
    }

    public static boolean g(Object obj) {
        String k = glide.d_.b.k.b.k(obj);
        if (k != null) {
            return glide.f(k);
        }
        return false;
    }

    public static boolean h(Object obj, String str) {
        f i;
        String k = glide.d_.b.k.b.k(obj);
        return k != null && (i = glide.i(k)) != null && i.d(str) && glide.u(k);
    }

    public static boolean i(String str) {
        if (!glide.f(str)) {
            a.b();
        }
        return glide.n(str);
    }

    public static boolean j() {
        return q.F();
    }

    public static boolean k(String str) {
        if (!glide.f(str)) {
            a.b();
        }
        return glide.r(str);
    }

    @Nullable
    public static JSONArray l() {
        return glide.d_.b.u.l.c(d(), "custom_event_settings", "npth_simple_setting", "max_utm_thread_ignore");
    }

    public static boolean m(String str) {
        if (!glide.f(str)) {
            a.b();
        }
        return glide.p(str);
    }

    public static boolean n() {
        return b("custom_event_settings", "npth_simple_setting", "disable_looper_monitor") == 1;
    }

    public static boolean o(String str) {
        if (glide.f(str)) {
            return glide.t(str);
        }
        return false;
    }

    public static int p(String str) {
        if (glide.f(str)) {
            return glide.v(str);
        }
        return 300;
    }

    public static boolean q() {
        return b("custom_event_settings", "npth_simple_setting", "enable_all_thread_stack_native") == 1;
    }

    public static boolean r() {
        return b("custom_event_settings", "npth_simple_setting", "anr_with_traces_txt") == 1;
    }

    public static boolean s() {
        return b("custom_event_settings", "npth_simple_setting", "upload_crash_crash") == 1;
    }

    public static boolean t() {
        return b("custom_event_settings", "npth_simple_setting", "force_apm_crash") == 1;
    }

    public static boolean u() {
        return b("custom_event_settings", "npth_simple_setting", "enable_killed_anr") == 1;
    }

    public static boolean v() {
        return b("custom_event_settings", "npth_simple_setting", "enable_anr_all_process_trace") == 1;
    }

    public static boolean w() {
        return glide.s();
    }
}
