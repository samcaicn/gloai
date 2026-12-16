package f.b.a.q.c;

import android.graphics.PointF;
import java.util.List;

/* compiled from: PointKeyframeAnimation.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class j extends f<PointF> {
    public final PointF i;

    public j(List<f.b.a.w.a<PointF>> list) {
        super(list);
        this.i = new PointF();
    }

    @Override // f.b.a.q.c.a
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public PointF i(f.b.a.w.a<PointF> aVar, float f2) {
        PointF pointF;
        PointF pointF2;
        PointF pointF3 = aVar.b;
        if (pointF3 != null && (pointF = aVar.f779c) != null) {
            PointF pointF4 = pointF3;
            PointF pointF5 = pointF;
            f.b.a.w.c<A> cVar = this.f707e;
            if (cVar != 0 && (pointF2 = (PointF) cVar.b(aVar.f781e, aVar.f782f.floatValue(), pointF4, pointF5, f2, e(), f())) != null) {
                return pointF2;
            }
            PointF pointF6 = this.i;
            float f3 = pointF4.x;
            float f4 = f3 + ((pointF5.x - f3) * f2);
            float f5 = pointF4.y;
            pointF6.set(f4, f5 + (f2 * (pointF5.y - f5)));
            return this.i;
        }
        throw new IllegalStateException("Missing values for keyframe.");
    }
}
