package f.g.a.j.k;

import java.util.HashMap;
import java.util.Map;

/* compiled from: Jobs.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class p {
    public final Map<f.g.a.j.c, j<?>> a = new HashMap();
    public final Map<f.g.a.j.c, j<?>> b = new HashMap();

    public j<?> a(f.g.a.j.c cVar, boolean z) {
        return b(z).get(cVar);
    }

    public final Map<f.g.a.j.c, j<?>> b(boolean z) {
        return z ? this.b : this.a;
    }

    public void c(f.g.a.j.c cVar, j<?> jVar) {
        b(jVar.p()).put(cVar, jVar);
    }

    public void d(f.g.a.j.c cVar, j<?> jVar) {
        Map<f.g.a.j.c, j<?>> b = b(jVar.p());
        if (jVar.equals(b.get(cVar))) {
            b.remove(cVar);
        }
    }
}
