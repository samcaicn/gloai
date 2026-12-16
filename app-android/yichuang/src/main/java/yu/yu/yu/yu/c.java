package yu.yu.yu.yu;

import yu.yu.yu.ab.d;
import yu.yu.yu.z.e;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
public abstract class c implements yu.yu.yu.Vb.c {
    public yu.yu.yu.Vb.b a;
    public e b;
    public String c = "";
    public String d = "";

    public boolean a() {
        if (yu.yu.yu.ZP.a.g) {
            e eVar = this.b;
            if (eVar != null) {
                if (yu.yu.yu.ZP.a.e ? eVar.a() : false) {
                    d.a(5, "forbidReport");
                    return true;
                }
            } else {
                throw null;
            }
        }
        return false;
    }
}
