package e.b.a.i;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import cn.sharesdk.onekeyshare.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: DeviceManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class h {
    public volatile boolean a;
    public final Context b;

    /* renamed from: c, reason: collision with root package name */
    public final g f297c;

    /* renamed from: f, reason: collision with root package name */
    public final SharedPreferences f300f;
    public e.b.a.m.k g;
    public boolean i;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList<c> f299e = new ArrayList<>(32);
    public int h = 0;

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public volatile JSONObject f298d = new JSONObject();

    public h(Context context, g gVar) {
        JSONObject jSONObject;
        this.b = context;
        this.f297c = gVar;
        this.f300f = gVar.f295e;
        this.g = j.a(context, gVar);
        Map<String, String> i = gVar.b.i();
        if (i == null || i.isEmpty()) {
            jSONObject = null;
        } else {
            jSONObject = new JSONObject();
            JSONObject g = g();
            if (g != null) {
                e.b.a.m.t.c(jSONObject, g);
            }
            try {
                for (Map.Entry<String, String> entry : i.entrySet()) {
                    if (!TextUtils.isEmpty(entry.getKey())) {
                        jSONObject.put(entry.getKey(), entry.getValue());
                    }
                }
            } catch (Exception e2) {
                e.b.a.m.r.c(BuildConfig.FLAVOR, e2);
            }
        }
        b(jSONObject);
    }

    public static void c(JSONObject jSONObject, String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        jSONObject.put(str, str2);
    }

    public String a() {
        return this.f298d.optString("aid", this.f297c.e());
    }

    public final void b(JSONObject jSONObject) {
        if (e("custom", jSONObject)) {
            this.f297c.f293c.edit().putString("header_custom_info", jSONObject != null ? jSONObject.toString() : BuildConfig.FLAVOR).apply();
        }
    }

    public final boolean d(c cVar) {
        boolean z = !this.f297c.l() && cVar.f289d;
        e.b.a.m.r.c("needSyncFromSub " + cVar + " " + z, null);
        return z;
    }

    public final boolean e(String str, Object obj) {
        boolean z;
        Object opt = this.f298d.opt(str);
        if ((obj == null || obj.equals(opt)) && (obj != null || opt == null)) {
            z = false;
        } else {
            synchronized (this) {
                try {
                    JSONObject jSONObject = this.f298d;
                    JSONObject jSONObject2 = new JSONObject();
                    e.b.a.m.t.c(jSONObject2, jSONObject);
                    jSONObject2.put(str, obj);
                    this.f298d = jSONObject2;
                } catch (JSONException e2) {
                    e.b.a.m.r.d(e2);
                }
            }
            z = true;
        }
        e.b.a.m.r.c("updateHeader, " + str + ", " + opt + ", " + obj, null);
        return z;
    }

    public String f() {
        return this.f298d.optString("bd_did", BuildConfig.FLAVOR);
    }

    public final JSONObject g() {
        if (this.a) {
            return this.f298d.optJSONObject("custom");
        }
        g gVar = this.f297c;
        if (gVar == null) {
            return null;
        }
        try {
            return new JSONObject(gVar.f293c.getString("header_custom_info", null));
        } catch (Exception unused) {
            return null;
        }
    }

    @Nullable
    public JSONObject h() {
        if (this.a) {
            return this.f298d;
        }
        return null;
    }

    public void i(String str) {
        if (e("ab_sdk_version", str)) {
            e.a.a.a.a_.c(this.f297c.f293c, "ab_sdk_version", str);
        }
    }

    public int j() {
        String optString = this.f298d.optString("device_id", BuildConfig.FLAVOR);
        String optString2 = this.f298d.optString("install_id", BuildConfig.FLAVOR);
        String optString3 = this.f298d.optString("bd_did", BuildConfig.FLAVOR);
        if ((e.b.a.m.t.f(optString) || e.b.a.m.t.f(optString3)) && e.b.a.m.t.f(optString2)) {
            return this.f300f.getInt("version_code", 0) == this.f298d.optInt("version_code", -1) ? 1 : 2;
        }
        return 0;
    }

    public String k() {
        return this.f298d.optString("ssid", BuildConfig.FLAVOR);
    }

    public String l() {
        if (this.a) {
            return this.f298d.optString("user_unique_id", BuildConfig.FLAVOR);
        }
        g gVar = this.f297c;
        return gVar != null ? gVar.f293c.getString("user_unique_id", null) : BuildConfig.FLAVOR;
    }

    public int m() {
        int optInt = this.a ? this.f298d.optInt("version_code", -1) : -1;
        for (int i = 0; i < 3 && optInt == -1; i++) {
            o();
            optInt = this.a ? this.f298d.optInt("version_code", -1) : -1;
        }
        return optInt;
    }

    public String n() {
        String optString = this.a ? this.f298d.optString("app_version", null) : null;
        for (int i = 0; i < 3 && optString == null; i++) {
            o();
            optString = this.a ? this.f298d.optString("app_version", null) : null;
        }
        return optString;
    }

    public boolean o() {
        synchronized (this.f299e) {
            if (this.f299e.size() == 0) {
                this.f299e.add(new d(this.b));
                this.f299e.add(new f(this.b, this.f297c));
                this.f299e.add(new k(this.b));
                this.f299e.add(new l(this.b));
                this.f299e.add(new r(this.b, this.f297c, this));
                this.f299e.add(new m(this.b));
                this.f299e.add(new p(this.b, this.f297c));
                this.f299e.add(new q());
                this.f299e.add(new s(this.b, this.f297c, this));
                this.f299e.add(new t(this.b));
                this.f299e.add(new u(this.b));
                this.f299e.add(new i(this.b, this));
                this.f299e.add(new n(this.b));
                if (glide.d_.a.a.s()) {
                    this.f299e.add(new o(this.b, this.f297c));
                }
                this.f299e.add(new e(this.f297c));
                this.f299e.add(new a(this.b));
            }
        }
        JSONObject jSONObject = this.f298d;
        JSONObject jSONObject2 = new JSONObject();
        e.b.a.m.t.c(jSONObject2, jSONObject);
        Iterator<c> it = this.f299e.iterator();
        boolean z = true;
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            c next = it.next();
            if (!next.a || next.f288c || d(next)) {
                try {
                    next.a = next.a(jSONObject2);
                } catch (SecurityException e2) {
                    if (!next.b) {
                        i++;
                        StringBuilder b = e.a.a.a.a_.b("loadHeader, ");
                        b.append(this.h);
                        e.b.a.m.r.c(b.toString(), e2);
                        if (!next.a && this.h > 10) {
                            next.a = true;
                        }
                    }
                } catch (JSONException e3) {
                    e.b.a.m.r.d(e3);
                }
                if (!next.a && !next.b) {
                    i2++;
                }
            }
            z &= next.a || next.b;
        }
        JSONObject jSONObject3 = this.f298d;
        this.f298d = jSONObject2;
        Iterator<String> keys = jSONObject3.keys();
        while (keys.hasNext()) {
            String next2 = keys.next();
            e(next2, jSONObject3.opt(next2));
        }
        this.a = z;
        if (e.b.a.m.r.b) {
            StringBuilder b2 = e.a.a.a.a_.b("loadHeader, ");
            b2.append(this.a);
            b2.append(", ");
            b2.append(this.h);
            b2.append(", ");
            b2.append(this.f298d.toString());
            e.b.a.m.r.c(b2.toString(), null);
        } else {
            StringBuilder b3 = e.a.a.a.a_.b("loadHeader, ");
            b3.append(this.a);
            b3.append(", ");
            b3.append(this.h);
            e.b.a.m.r.c(b3.toString(), null);
        }
        if (i > 0 && i == i2) {
            this.h++;
            if (j() != 0) {
                this.h += 10;
            }
        }
        if (this.a) {
            e.b.a.m.b.c(a()).b(glide.d_.a.a.i(this.f297c.e()).f(), this.f298d.optString("install_id", BuildConfig.FLAVOR), k());
        }
        return this.a;
    }
}
