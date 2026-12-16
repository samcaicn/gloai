package f.s.a.c.h;

import com.meicam.effect.sdk.NvsVideoEffect;
import f.s.a.l.d;

/* compiled from: PropController.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class a {

    /* compiled from: PropController.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class b {
        public static final a a = new a();
    }

    public static a b() {
        return b.a;
    }

    public void a(f.s.a.h.a aVar) {
        NvsVideoEffect d = f.s.a.c.b.a.e().d();
        if (d == null) {
            d.c("PropController", "applyProp: ArScene is null!");
        } else if (aVar == null) {
            d.c("PropController", "applyProp: face prop is null!");
        } else {
            d.setStringVal("Scene Id", aVar.b() ? aVar.f() : "");
            f.s.a.c.a.a().d(d, aVar.a());
        }
    }

    public a() {
    }
}
