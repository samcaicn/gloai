package f.v.a.f;

import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: HttpUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class b {
    public static String a = "PAYSDK_HttpUtil";

    public static void a(String str, f.v.a.f.c.a aVar) {
        HashMap hashMap = new HashMap();
        f.v.a.h.b.a(a, "addOrder:: " + str);
        hashMap.put("para", f.v.a.h.a.a(f.v.a.e.a.a, str));
        a.e("http://paysdk.paiming666.com/paysdk/666/api/addOrder", hashMap, aVar);
    }

    public static void b(String str, f.v.a.f.c.a aVar) {
        HashMap hashMap = new HashMap();
        f.v.a.h.b.a(a, "cancelOrder:: " + str);
        hashMap.put("para", f.v.a.h.a.a(f.v.a.e.a.a, str));
        a.e("http://paysdk.paiming666.com/paysdk/666/api/cancelOrder", hashMap, aVar);
    }

    public static void c(String str, f.v.a.f.c.a aVar) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("appid", str);
            String a2 = f.v.a.h.a.a(f.v.a.e.a.a, jSONObject.toString());
            f.v.a.h.b.a(a, "getSdkPay:: " + jSONObject);
            a.c("http://paysdk.paiming666.com/paysdk/666/api/getSdkPay?para=" + a2, aVar);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public static void d(String str, f.v.a.f.c.a aVar) {
        String a2 = f.v.a.h.a.a(f.v.a.e.a.a, str.toString());
        f.v.a.h.b.a(a, "selectOrder:: " + str);
        a.c("http://paysdk.paiming666.com/paysdk/666/api/selectOrder?para=" + a2, aVar);
    }
}
