package f.b.a.q.c;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import java.util.List;

/* compiled from: PathKeyframeAnimation.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class i extends f<PointF> {
    public final PointF i;
    public final float[] j;
    public h k;
    public PathMeasure l;

    public i(List<? extends f.b.a.w.a<PointF>> list) {
        super(list);
        this.i = new PointF();
        this.j = new float[2];
        this.l = new PathMeasure();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // f.b.a.q.c.a
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public PointF i(f.b.a.w.a<PointF> aVar, float f2) {
        PointF pointF;
        h hVar = (h) aVar;
        Path j = hVar.j();
        if (j == null) {
            return aVar.b;
        }
        f.b.a.w.c<A> cVar = this.f707e;
        if (cVar != 0 && (pointF = (PointF) cVar.b(hVar.f781e, hVar.f782f.floatValue(), hVar.b, hVar.f779c, e(), f2, f())) != null) {
            return pointF;
        }
        if (this.k != hVar) {
            this.l.setPath(j, false);
            this.k = hVar;
        }
        PathMeasure pathMeasure = this.l;
        pathMeasure.getPosTan(f2 * pathMeasure.getLength(), this.j, null);
        PointF pointF2 = this.i;
        float[] fArr = this.j;
        pointF2.set(fArr[0], fArr[1]);
        return this.i;
    }
}
