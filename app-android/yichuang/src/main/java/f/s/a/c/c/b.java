package f.s.a.c.c;

import com.meicam.effect.sdk.NvsVideoEffect;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* compiled from: BeautyController.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class b {

    /* compiled from: BeautyController.java */
    /* renamed from: f.s.a.c.c.b$b, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class C0214b {
        public static final b a = new b();
    }

    public static b c() {
        return C0214b.a;
    }

    public void a(f.s.a.b.a aVar) {
        if (aVar != null && aVar.b()) {
            HashMap<String, Object> a2 = aVar.a();
            f.s.a.c.a.a().d(f.s.a.c.b.a.e().d(), a2);
            d.e().a(aVar);
            g.d().a(aVar);
            return;
        }
        f.s.a.c.c.a.d().b();
        c.b().a();
        e.b().a();
        f.b().a();
        d.e().b();
        g.d().b();
    }

    public void b() {
        f.s.a.c.b.a.e().a();
        g.d().c();
        d.e().c();
    }

    public List<NvsVideoEffect> d() {
        ArrayList arrayList = new ArrayList();
        NvsVideoEffect d = f.s.a.c.b.a.e().d();
        if (d != null) {
            arrayList.add(d);
        }
        NvsVideoEffect d2 = d.e().d();
        if (d2 != null) {
            arrayList.add(d2);
        }
        NvsVideoEffect e = g.d().e();
        if (e != null) {
            arrayList.add(e);
        }
        return arrayList;
    }

    public b() {
    }
}
