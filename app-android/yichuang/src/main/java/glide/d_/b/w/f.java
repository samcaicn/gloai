package glide.d_.b.w;

import androidx.annotation.Nullable;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class f {

    /* renamed from: d, reason: collision with root package name */
    public static HashMap<String, f> f997d = new HashMap<>();
    public JSONObject a = null;
    public boolean b = false;

    /* renamed from: c, reason: collision with root package name */
    public String f998c;

    public f(JSONObject jSONObject, String str) {
        this.f998c = str;
        c(jSONObject);
        f997d.put(this.f998c, this);
        glide.d_.b.u.p.a("after update aid " + str);
    }

    public static void b(String str, JSONObject jSONObject) {
        f fVar = f997d.get(str);
        if (fVar != null) {
            fVar.c(jSONObject);
        } else {
            new f(jSONObject, str);
        }
    }

    public static boolean f(String str) {
        return f997d.get(str) != null;
    }

    @Nullable
    public static JSONObject g(String str) {
        f fVar = f997d.get(str);
        if (fVar != null) {
            return fVar.a();
        }
        return null;
    }

    public static f i(String str) {
        return f997d.get(str);
    }

    public static long k(String str) {
        f fVar = f997d.get(str);
        if (fVar == null) {
            return 3600000L;
        }
        try {
            return Long.decode(glide.d_.b.u.l.i(fVar.a(), "over_all", "get_settings_interval")).longValue() * 1000;
        } catch (Throwable unused) {
            return 3600000L;
        }
    }

    public static boolean n(String str) {
        f fVar = f997d.get(str);
        return fVar != null && fVar.e() && fVar.m();
    }

    public static boolean p(String str) {
        f fVar = f997d.get(str);
        return fVar != null && fVar.h() && fVar.m();
    }

    public static boolean r(String str) {
        f fVar = f997d.get(str);
        return fVar != null && fVar.j() && fVar.m();
    }

    public static boolean s() {
        try {
            f fVar = f997d.get(glide.d_.b.k.b.k(glide.d_.b.l.b()));
            if (fVar != null && fVar.o() && fVar.e()) {
                return fVar.m();
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean t(String str) {
        f fVar = f997d.get(str);
        return fVar != null && fVar.l() && fVar.e() && fVar.m();
    }

    public static boolean u(String str) {
        f fVar = f997d.get(str);
        return fVar == null || fVar.m();
    }

    public static int v(String str) {
        f fVar = f997d.get(str);
        if (fVar == null) {
            return 300;
        }
        return fVar.q();
    }

    @Nullable
    public JSONObject a() {
        return this.a;
    }

    public final void c(JSONObject jSONObject) {
        JSONObject optJSONObject;
        this.a = jSONObject;
        if (jSONObject == null || (optJSONObject = jSONObject.optJSONObject("error_module")) == null) {
            return;
        }
        this.b = optJSONObject.optInt("switcher") == 1 && optJSONObject.optInt("err_sampling_rate") == 1;
    }

    public boolean d(String str) {
        if (this.a == null) {
            return false;
        }
        return this.b;
    }

    public boolean e() {
        JSONObject jSONObject = this.a;
        return jSONObject != null && 1 == glide.d_.b.u.l.a(jSONObject, 0, "crash_module", "switcher");
    }

    public boolean h() {
        JSONObject jSONObject = this.a;
        return jSONObject != null && 1 == glide.d_.b.u.l.a(jSONObject, 0, "crash_module", "switcher");
    }

    public boolean j() {
        JSONObject jSONObject = this.a;
        return jSONObject != null && 1 == glide.d_.b.u.l.a(jSONObject, 0, "crash_module", "switcher");
    }

    public boolean l() {
        JSONObject jSONObject = this.a;
        return jSONObject != null && 1 == glide.d_.b.u.l.a(jSONObject, 0, "crash_module", "upload_alog");
    }

    public boolean m() {
        try {
            JSONObject jSONObject = this.a;
            if (jSONObject != null) {
                return jSONObject.optInt("status") == 0;
            }
            return true;
        } catch (Throwable unused) {
            return true;
        }
    }

    public boolean o() {
        JSONObject jSONObject = this.a;
        return jSONObject != null && 1 == glide.d_.b.u.l.a(jSONObject, 0, "crash_module", "custom_file_sampling_rate");
    }

    public int q() {
        JSONObject jSONObject = this.a;
        if (jSONObject == null) {
            return 300;
        }
        return glide.d_.b.u.l.a(jSONObject, 300, "crash_module", "alog_crash_before_time");
    }
}
