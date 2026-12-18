package glide.b_.a.q.c;

import java.util.List;

/* compiled from: IntegerKeyframeAnimation.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class e extends f<Integer> {
    public e(List<glide.b_.a.w.a<Integer>> list) {
        super(list);
    }

    public int o() {
        return p(b(), d());
    }

    public int p(glide.b_.a.w.a<Integer> aVar, float f2) {
        Integer num;
        if (aVar.b != null && aVar.f779c != null) {
            glide.b_.a.w.c<A> cVar = this.f707e;
            if (cVar != 0 && (num = (Integer) cVar.b(aVar.f781e, aVar.f782f.floatValue(), aVar.b, aVar.f779c, f2, e(), f())) != null) {
                return num.intValue();
            }
            return glide.b_.a.v.g.k(aVar.g(), aVar.d(), f2);
        }
        throw new IllegalStateException("Missing values for keyframe.");
    }

    @Override // glide.b_.a.q.c.a
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public Integer i(glide.b_.a.w.a<Integer> aVar, float f2) {
        return Integer.valueOf(p(aVar, f2));
    }
}
