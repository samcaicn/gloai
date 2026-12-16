package com.alipay.apmobilesecuritysdk.d;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.e.f;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public final class c {
    public static Map<String, String> a(Context context) {
        f.c.c.a.a.d.b e = f.c.c.a.a.d.b.e();
        HashMap hashMap = new HashMap();
        f a = com.alipay.apmobilesecuritysdk.e.e.a(context);
        String g = e.g(context);
        String j = e.j(context);
        String E = e.E(context);
        String J = e.J(context);
        String H = e.H(context);
        if (a != null) {
            if (f.c.c.a.a.a.b.d(g)) {
                g = a.a();
            }
            if (f.c.c.a.a.a.b.d(j)) {
                j = a.b();
            }
            if (f.c.c.a.a.a.b.d(E)) {
                E = a.c();
            }
            if (f.c.c.a.a.a.b.d(J)) {
                J = a.d();
            }
            if (f.c.c.a.a.a.b.d(H)) {
                H = a.e();
            }
        }
        f fVar = new f(g, j, E, J, H);
        if (context != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("imei", fVar.a());
                jSONObject.put("imsi", fVar.b());
                jSONObject.put("mac", fVar.c());
                jSONObject.put("bluetoothmac", fVar.d());
                jSONObject.put("gsi", fVar.e());
                String jSONObject2 = jSONObject.toString();
                com.alipay.apmobilesecuritysdk.f.a.a("device_feature_file_name", "device_feature_file_key", jSONObject2);
                com.alipay.apmobilesecuritysdk.f.a.a(context, "device_feature_prefs_name", "device_feature_prefs_key", jSONObject2);
            } catch (Exception e2) {
                com.alipay.apmobilesecuritysdk.c.a.a(e2);
            }
        }
        hashMap.put("AD1", g);
        hashMap.put("AD2", j);
        hashMap.put("AD3", e.v(context));
        hashMap.put("AD5", e.y(context));
        hashMap.put("AD6", e.B(context));
        hashMap.put("AD7", e.C(context));
        hashMap.put("AD8", E);
        hashMap.put("AD9", e.G(context));
        hashMap.put("AD10", H);
        hashMap.put("AD11", e.n());
        hashMap.put("AD12", e.p());
        hashMap.put("AD13", e.q());
        hashMap.put("AD14", e.t());
        hashMap.put("AD15", e.u());
        hashMap.put("AD16", e.w());
        hashMap.put("AD17", "");
        hashMap.put("AD18", J);
        hashMap.put("AD19", e.L(context));
        hashMap.put("AD20", e.A());
        hashMap.put("AD22", "");
        hashMap.put("AD23", e.D());
        hashMap.put("AD24", f.c.c.a.a.a.b.l(e.x(context)));
        hashMap.put("AD26", e.r(context));
        hashMap.put("AD27", e.Q());
        hashMap.put("AD28", e.U());
        hashMap.put("AD29", e.a());
        hashMap.put("AD30", e.S());
        hashMap.put("AD31", e.W());
        hashMap.put("AD32", e.M());
        hashMap.put("AD33", e.O());
        hashMap.put("AD34", e.T(context));
        hashMap.put("AD35", e.V(context));
        hashMap.put("AD36", e.P(context));
        hashMap.put("AD37", e.I());
        hashMap.put("AD38", e.F());
        hashMap.put("AD39", e.m(context));
        hashMap.put("AD40", e.o(context));
        hashMap.put("AD41", e.i());
        hashMap.put("AD42", e.l());
        hashMap.put("AL3", e.N(context));
        return hashMap;
    }
}
