package f.b.a.q.c;

import java.util.List;

/* compiled from: ScaleKeyframeAnimation.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class k extends f<f.b.a.w.d> {
    public final f.b.a.w.d i;

    public k(List<f.b.a.w.a<f.b.a.w.d>> list) {
        super(list);
        this.i = new f.b.a.w.d();
    }

    @Override // f.b.a.q.c.a
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public f.b.a.w.d i(f.b.a.w.a<f.b.a.w.d> aVar, float f2) {
        f.b.a.w.d dVar;
        f.b.a.w.d dVar2;
        f.b.a.w.d dVar3 = aVar.b;
        if (dVar3 != null && (dVar = aVar.f779c) != null) {
            f.b.a.w.d dVar4 = dVar3;
            f.b.a.w.d dVar5 = dVar;
            f.b.a.w.c<A> cVar = this.f707e;
            if (cVar != 0 && (dVar2 = (f.b.a.w.d) cVar.b(aVar.f781e, aVar.f782f.floatValue(), dVar4, dVar5, f2, e(), f())) != null) {
                return dVar2;
            }
            this.i.d(f.b.a.v.g.j(dVar4.b(), dVar5.b(), f2), f.b.a.v.g.j(dVar4.c(), dVar5.c(), f2));
            return this.i;
        }
        throw new IllegalStateException("Missing values for keyframe.");
    }
}
