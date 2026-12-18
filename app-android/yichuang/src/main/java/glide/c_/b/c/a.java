package glide.c_.b.c;

import android.content.Context;
import android.text.TextUtils;
import cn.sharesdk.onekeyshare.BuildConfig;
import glide.c_.b.j.j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class a {
    public static a h;
    public int a = 3500;
    public String b = "https://h5.m.taobao.com/mlapp/olist.html";

    /* renamed from: c, reason: collision with root package name */
    public int f796c = 10;

    /* renamed from: d, reason: collision with root package name */
    public boolean f797d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f798e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f799f = false;
    public List<C0025a> g = null;

    /* renamed from: glide.c_.b.c.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static final class C0025a {
        public final String a;
        public final int b;

        /* renamed from: c, reason: collision with root package name */
        public final String f800c;

        public C0025a(String str, int i, String str2) {
            this.a = str;
            this.b = i;
            this.f800c = str2;
        }

        public static C0025a a(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            return new C0025a(jSONObject.optString("pn"), jSONObject.optInt("v", 0), jSONObject.optString("pk"));
        }

        public static List<C0025a> b(JSONArray jSONArray) {
            if (jSONArray == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                C0025a a = a(jSONArray.optJSONObject(i));
                if (a != null) {
                    arrayList.add(a);
                }
            }
            return arrayList;
        }

        public static JSONArray c(List<C0025a> list) {
            if (list == null) {
                return null;
            }
            JSONArray jSONArray = new JSONArray();
            Iterator<C0025a> it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(d(it.next()));
            }
            return jSONArray;
        }

        public static JSONObject d(C0025a c0025a) {
            if (c0025a == null) {
                return null;
            }
            try {
                return new JSONObject().put("pn", c0025a.a).put("v", c0025a.b).put("pk", c0025a.f800c);
            } catch (JSONException e2) {
                glide.c_.b.j.d.b(e2);
                return null;
            }
        }

        public String toString() {
            return String.valueOf(d(this));
        }
    }

    public static a l() {
        if (h == null) {
            a aVar = new a();
            h = aVar;
            aVar.m();
        }
        return h;
    }

    public int a() {
        int i = this.a;
        if (i >= 1000 && i <= 20000) {
            glide.c_.b.j.d.c(BuildConfig.FLAVOR, "DynamicConfig::getJumpTimeout >" + this.a);
            return this.a;
        }
        glide.c_.b.j.d.c(BuildConfig.FLAVOR, "DynamicConfig::getJumpTimeout(default) >3500");
        return 3500;
    }

    public void b(Context context) {
        new Thread(new b(this, context)).start();
    }

    public final void e(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.a = jSONObject.optInt("timeout", 3500);
            this.b = jSONObject.optString("tbreturl", "https://h5.m.taobao.com/mlapp/olist.html").trim();
            this.f796c = jSONObject.optInt("configQueryInterval", 10);
            this.g = C0025a.b(jSONObject.optJSONArray("launchAppSwitch"));
            this.f797d = jSONObject.optBoolean("scheme_pay_2", true);
            this.f798e = jSONObject.optBoolean("intercept_batch", true);
        } catch (Throwable th) {
            glide.c_.b.j.d.b(th);
        }
    }

    public final void f(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject optJSONObject = new JSONObject(str).optJSONObject("st_sdk_config");
            if (optJSONObject != null) {
                this.a = optJSONObject.optInt("timeout", 3500);
                this.b = optJSONObject.optString("tbreturl", "https://h5.m.taobao.com/mlapp/olist.html").trim();
                this.f796c = optJSONObject.optInt("configQueryInterval", 10);
                this.g = C0025a.b(optJSONObject.optJSONArray("launchAppSwitch"));
                this.f797d = optJSONObject.optBoolean("scheme_pay_2", true);
                this.f798e = optJSONObject.optBoolean("intercept_batch", true);
            } else {
                glide.c_.b.j.d.e("msp", "config is null");
            }
        } catch (Throwable th) {
            glide.c_.b.j.d.b(th);
        }
    }

    public boolean g() {
        return this.f797d;
    }

    public boolean h() {
        return this.f798e;
    }

    public String i() {
        return this.b;
    }

    public int j() {
        return this.f796c;
    }

    public List<C0025a> k() {
        return this.g;
    }

    public final void m() {
        e(j.c(glide.c_.b.h.b.a().c(), "alipay_cashier_dynamic_config", null));
    }

    public final void n() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("timeout", a());
            jSONObject.put("tbreturl", i());
            jSONObject.put("configQueryInterval", j());
            jSONObject.put("launchAppSwitch", C0025a.c(k()));
            jSONObject.put("scheme_pay_2", g());
            jSONObject.put("intercept_batch", h());
            j.b(glide.c_.b.h.b.a().c(), "alipay_cashier_dynamic_config", jSONObject.toString());
        } catch (Exception e2) {
            glide.c_.b.j.d.b(e2);
        }
    }
}
