package f.b.a.s.i;

import android.graphics.PointF;
import java.util.List;

/* compiled from: AnimatablePathValue.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class e implements m<PointF, PointF> {
    public final List<f.b.a.w.a<PointF>> a;

    public e(List<f.b.a.w.a<PointF>> list) {
        this.a = list;
    }

    @Override // f.b.a.s.i.m
    public f.b.a.q.c.a<PointF, PointF> a() {
        if (this.a.get(0).h()) {
            return new f.b.a.q.c.j(this.a);
        }
        return new f.b.a.q.c.i(this.a);
    }

    @Override // f.b.a.s.i.m
    public List<f.b.a.w.a<PointF>> b() {
        return this.a;
    }

    @Override // f.b.a.s.i.m
    public boolean c() {
        return this.a.size() == 1 && this.a.get(0).h();
    }
}
