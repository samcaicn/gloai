package f.b.a.q.c;

import android.graphics.PointF;
import java.util.Collections;

/* compiled from: SplitDimensionPathKeyframeAnimation.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class m extends a<PointF, PointF> {
    public final PointF i;
    public final a<Float, Float> j;
    public final a<Float, Float> k;

    public m(a<Float, Float> aVar, a<Float, Float> aVar2) {
        super(Collections.emptyList());
        this.i = new PointF();
        this.j = aVar;
        this.k = aVar2;
        l(f());
    }

    @Override // f.b.a.q.c.a
    public void l(float f2) {
        this.j.l(f2);
        this.k.l(f2);
        this.i.set(this.j.h().floatValue(), this.k.h().floatValue());
        for (int i = 0; i < this.a.size(); i++) {
            this.a.get(i).a();
        }
    }

    @Override // f.b.a.q.c.a
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public PointF h() {
        return i(null, 0.0f);
    }

    @Override // f.b.a.q.c.a
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public PointF i(f.b.a.w.a<PointF> aVar, float f2) {
        return this.i;
    }
}
