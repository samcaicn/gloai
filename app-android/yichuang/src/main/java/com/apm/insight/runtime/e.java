package com.apm.insight.runtime;

import androidx.core.app.NotificationCompat;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    private static HashMap<String, e> f838a = new HashMap<>();

    /* renamed from: b, reason: collision with root package name */
    private JSONObject f839b = null;

    /* renamed from: c, reason: collision with root package name */
    private JSONObject f840c = null;
    private boolean d = false;
    private String e;

    public e(JSONObject jSONObject, String str) {
        this.e = str;
        a(jSONObject);
        f838a.put(this.e, this);
        com.apm.insight.l.q.a((Object) ("after update aid " + str));
    }

    public static void a(String str, JSONObject jSONObject) {
        e eVar = (e) ZeusTransformUtils.preCheckCast(f838a.get(str), e.class, "com.byted.broadcast.lite");
        if (eVar != null) {
            eVar.a(jSONObject);
        } else {
            new e(jSONObject, str);
        }
    }

    private void a(JSONObject jSONObject) {
        JSONObject optJSONObject;
        this.f839b = jSONObject;
        if (jSONObject == null || (optJSONObject = jSONObject.optJSONObject("error_module")) == null) {
            return;
        }
        this.d = optJSONObject.optInt("switcher") == 1 && optJSONObject.optInt("err_sampling_rate") == 1;
    }

    public static boolean b(String str) {
        return f838a.get(str) != null;
    }

    public static JSONObject c(String str) {
        e eVar = (e) ZeusTransformUtils.preCheckCast(f838a.get(str), e.class, "com.byted.broadcast.lite");
        if (eVar != null) {
            return eVar.a();
        }
        return null;
    }

    public static e d(String str) {
        return (e) ZeusTransformUtils.preCheckCast(f838a.get(str), e.class, "com.byted.broadcast.lite");
    }

    public static long e(String str) {
        e eVar = (e) ZeusTransformUtils.preCheckCast(f838a.get(str), e.class, "com.byted.broadcast.lite");
        if (eVar == null) {
            return 3600000L;
        }
        try {
            return Long.decode(com.apm.insight.l.l.b(eVar.a(), "over_all", "get_settings_interval")).longValue() * 1000;
        } catch (Throwable unused) {
            return 3600000L;
        }
    }

    public static boolean f(String str) {
        e eVar = (e) ZeusTransformUtils.preCheckCast(f838a.get(str), e.class, "com.byted.broadcast.lite");
        return eVar != null && eVar.b() && eVar.f();
    }

    public static boolean g(String str) {
        e eVar = (e) ZeusTransformUtils.preCheckCast(f838a.get(str), e.class, "com.byted.broadcast.lite");
        return eVar != null && eVar.c() && eVar.f();
    }

    public static boolean h(String str) {
        e eVar = (e) ZeusTransformUtils.preCheckCast(f838a.get(str), e.class, "com.byted.broadcast.lite");
        return eVar != null && eVar.d() && eVar.f();
    }

    public static boolean i() {
        try {
            e eVar = (e) ZeusTransformUtils.preCheckCast(f838a.get(com.apm.insight.entity.b.b(com.apm.insight.f.a())), e.class, "com.byted.broadcast.lite");
            if (eVar != null && eVar.g() && eVar.b()) {
                return eVar.f();
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean i(String str) {
        e eVar = (e) ZeusTransformUtils.preCheckCast(f838a.get(str), e.class, "com.byted.broadcast.lite");
        return eVar != null && eVar.e() && eVar.b() && eVar.f();
    }

    public static boolean j(String str) {
        e eVar = (e) ZeusTransformUtils.preCheckCast(f838a.get(str), e.class, "com.byted.broadcast.lite");
        return eVar == null || eVar.f();
    }

    public static int k(String str) {
        e eVar = (e) ZeusTransformUtils.preCheckCast(f838a.get(str), e.class, "com.byted.broadcast.lite");
        if (eVar == null) {
            return 300;
        }
        return eVar.h();
    }

    public JSONObject a() {
        return this.f839b;
    }

    public boolean a(String str) {
        if (this.f839b == null) {
            return false;
        }
        return this.d;
    }

    public boolean b() {
        JSONObject jSONObject = this.f839b;
        return jSONObject != null && 1 == com.apm.insight.l.l.a(jSONObject, 0, "crash_module", "switcher");
    }

    public boolean c() {
        JSONObject jSONObject = this.f839b;
        return jSONObject != null && 1 == com.apm.insight.l.l.a(jSONObject, 0, "crash_module", "switcher");
    }

    public boolean d() {
        JSONObject jSONObject = this.f839b;
        return jSONObject != null && 1 == com.apm.insight.l.l.a(jSONObject, 0, "crash_module", "switcher");
    }

    public boolean e() {
        JSONObject jSONObject = this.f839b;
        return jSONObject != null && 1 == com.apm.insight.l.l.a(jSONObject, 0, "crash_module", "upload_alog");
    }

    public boolean f() {
        try {
            JSONObject jSONObject = this.f839b;
            if (jSONObject != null) {
                return jSONObject.optInt(NotificationCompat.CATEGORY_STATUS) == 0;
            }
            return true;
        } catch (Throwable unused) {
            return true;
        }
    }

    public boolean g() {
        JSONObject jSONObject = this.f839b;
        return jSONObject != null && 1 == com.apm.insight.l.l.a(jSONObject, 0, "crash_module", "custom_file_sampling_rate");
    }

    public int h() {
        JSONObject jSONObject = this.f839b;
        if (jSONObject == null) {
            return 300;
        }
        return com.apm.insight.l.l.a(jSONObject, 300, "crash_module", "alog_crash_before_time");
    }
}
