package android.ss.com.vboost.e;

import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ApplogUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static boolean f151a = false;

    /* renamed from: b, reason: collision with root package name */
    private static InterfaceC0001a f152b;

    /* compiled from: ApplogUtils.java */
    /* renamed from: android.ss.com.vboost.e.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface InterfaceC0001a {
        void a(String str, JSONObject jSONObject, String str2, String str3, String str4);
    }

    public static boolean a() {
        return f152b != null;
    }

    public static void a(String str, JSONObject jSONObject, String str2) {
        if (f152b != null) {
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            try {
                jSONObject.put("sdkVersion", "2.0.21.d-toutiao-d");
            } catch (JSONException e) {
                e.printStackTrace();
            }
            if (f151a) {
                f152b.a(str, jSONObject, null, null, str2);
            }
            try {
                jSONObject.put("second_appid", "4160");
                jSONObject.put("second_appname", "vboost");
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
            c.a("ApplogUtils", "onInternalEventV3 " + str + ": " + jSONObject);
            f152b.a(str, jSONObject, "4160", "vboost", str2);
        }
    }
}
