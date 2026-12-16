package ms.bd.c;

import ms.bd.c.b;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
final class l1 extends b.a {
    @Override // ms.bd.c.b.a
    public Object a(int i, long j, String str, Object obj) {
        JSONObject b;
        try {
            r3 a = r3.a();
            return (!a.c() || (b = a.b()) == null) ? "" : b.toString();
        } catch (Exception unused) {
            return "";
        }
    }
}
