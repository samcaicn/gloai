package f.b.a.q.c;

import java.util.List;

/* compiled from: ColorKeyframeAnimation.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class b extends f<Integer> {
    public b(List<f.b.a.w.a<Integer>> list) {
        super(list);
    }

    public int o() {
        return p(b(), d());
    }

    public int p(f.b.a.w.a<Integer> aVar, float f2) {
        Integer num;
        Integer num2 = aVar.b;
        if (num2 != null && aVar.f779c != null) {
            int intValue = num2.intValue();
            int intValue2 = aVar.f779c.intValue();
            f.b.a.w.c<A> cVar = this.f707e;
            if (cVar != 0 && (num = (Integer) cVar.b(aVar.f781e, aVar.f782f.floatValue(), Integer.valueOf(intValue), Integer.valueOf(intValue2), f2, e(), f())) != null) {
                return num.intValue();
            }
            return f.b.a.v.b.c(f.b.a.v.g.b(f2, 0.0f, 1.0f), intValue, intValue2);
        }
        throw new IllegalStateException("Missing values for keyframe.");
    }

    @Override // f.b.a.q.c.a
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public Integer i(f.b.a.w.a<Integer> aVar, float f2) {
        return Integer.valueOf(p(aVar, f2));
    }
}
