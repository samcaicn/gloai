package e.b.a.m;

import org.json.JSONArray;

/* compiled from: EventsSenderUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class i {
    public static l a;

    static {
        l lVar;
        try {
            Object invoke = Class.forName("com.bytedance.applog.et_verify.EventVerify").getMethod("inst", new Class[0]).invoke(null, new Object[0]);
            lVar = invoke instanceof l ? (l) invoke : null;
        } catch (Exception unused) {
            lVar = null;
        } catch (Throwable th) {
            r.c("can't find event verify, should compile with ET", null);
            throw th;
        }
        if (lVar != null) {
            r.b(lVar.toString());
            a = lVar;
        }
        r.c("can't find event verify, should compile with ET", null);
        a = lVar;
    }

    public static void a(String str, JSONArray jSONArray) {
        l lVar = a;
        if (lVar != null) {
            lVar.a(str, jSONArray);
        }
    }

    public static boolean b() {
        l lVar = a;
        if (lVar != null) {
            return lVar.a();
        }
        return false;
    }
}
