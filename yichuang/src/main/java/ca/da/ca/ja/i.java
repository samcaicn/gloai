package ca.da.ca.ja;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import org.json.JSONArray;

/* compiled from: EventsSenderUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class i {

    /* renamed from: a, reason: collision with root package name */
    public static l f384a;

    static {
        l lVar;
        try {
            Object invoke = ZeusTransformUtils.forName("com.bytedance.applog.et_verify.EventVerify", "com.byted.broadcast.lite").getMethod("inst", new Class[0]).invoke(null, new Object[0]);
            lVar = ZeusTransformUtils.instanceOf(invoke, l.class) ? (l) ZeusTransformUtils.preCheckCast(invoke, l.class, "com.byted.broadcast.lite") : null;
        } catch (Exception unused) {
            lVar = null;
        } catch (Throwable th) {
            r.a("can't find event verify, should compile with ET", (Throwable) null);
            throw th;
        }
        if (lVar != null) {
            r.a(lVar.toString());
            f384a = lVar;
        }
        r.a("can't find event verify, should compile with ET", (Throwable) null);
        f384a = lVar;
    }

    public static void a(String str, JSONArray jSONArray) {
        l lVar = f384a;
        if (lVar != null) {
            lVar.a(str, jSONArray);
        }
    }

    public static boolean a() {
        l lVar = f384a;
        if (lVar != null) {
            return lVar.a();
        }
        return false;
    }
}
