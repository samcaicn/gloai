package f.b.a.s.i;

import android.graphics.PointF;
import java.util.List;

/* compiled from: AnimatableSplitDimensionPathValue.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class i implements m<PointF, PointF> {
    public final b a;
    public final b b;

    public i(b bVar, b bVar2) {
        this.a = bVar;
        this.b = bVar2;
    }

    @Override // f.b.a.s.i.m
    public f.b.a.q.c.a<PointF, PointF> a() {
        return new f.b.a.q.c.m(this.a.a(), this.b.a());
    }

    @Override // f.b.a.s.i.m
    public List<f.b.a.w.a<PointF>> b() {
        throw new UnsupportedOperationException("Cannot call getKeyframes on AnimatableSplitDimensionPathValue.");
    }

    @Override // f.b.a.s.i.m
    public boolean c() {
        return this.a.c() && this.b.c();
    }
}
