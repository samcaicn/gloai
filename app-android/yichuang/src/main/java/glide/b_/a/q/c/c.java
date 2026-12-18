package glide.b_.a.q.c;

import java.util.List;

/* compiled from: FloatKeyframeAnimation.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class c extends f<Float> {
    public c(List<glide.b_.a.w.a<Float>> list) {
        super(list);
    }

    public float o() {
        return p(b(), d());
    }

    public float p(glide.b_.a.w.a<Float> aVar, float f2) {
        Float f3;
        if (aVar.b != null && aVar.f779c != null) {
            glide.b_.a.w.c<A> cVar = this.f707e;
            if (cVar != 0 && (f3 = (Float) cVar.b(aVar.f781e, aVar.f782f.floatValue(), aVar.b, aVar.f779c, f2, e(), f())) != null) {
                return f3.floatValue();
            }
            return glide.b_.a.v.g.j(aVar.f(), aVar.c(), f2);
        }
        throw new IllegalStateException("Missing values for keyframe.");
    }

    @Override // glide.b_.a.q.c.a
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public Float i(glide.b_.a.w.a<Float> aVar, float f2) {
        return Float.valueOf(p(aVar, f2));
    }
}
