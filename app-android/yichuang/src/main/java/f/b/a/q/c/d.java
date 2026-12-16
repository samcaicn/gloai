package f.b.a.q.c;

import java.util.List;

/* compiled from: GradientColorKeyframeAnimation.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class d extends f<f.b.a.s.j.c> {
    public final f.b.a.s.j.c i;

    public d(List<f.b.a.w.a<f.b.a.s.j.c>> list) {
        super(list);
        f.b.a.s.j.c cVar = list.get(0).b;
        int c2 = cVar != null ? cVar.c() : 0;
        this.i = new f.b.a.s.j.c(new float[c2], new int[c2]);
    }

    @Override // f.b.a.q.c.a
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public f.b.a.s.j.c i(f.b.a.w.a<f.b.a.s.j.c> aVar, float f2) {
        this.i.d(aVar.b, aVar.f779c, f2);
        return this.i;
    }
}
