package glide.b_.a.s.j;

import android.graphics.PointF;
import androidx.annotation.FloatRange;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ShapeData.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class h {
    public final List<glide.b_.a.s.a> a;
    public PointF b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f753c;

    public h(PointF pointF, boolean z, List<glide.b_.a.s.a> list) {
        this.b = pointF;
        this.f753c = z;
        this.a = new ArrayList(list);
    }

    public List<glide.b_.a.s.a> a() {
        return this.a;
    }

    public PointF b() {
        return this.b;
    }

    public void c(h hVar, h hVar2, @FloatRange(from = 0.0d, to = 1.0d) float f2) {
        if (this.b == null) {
            this.b = new PointF();
        }
        this.f753c = hVar.d() || hVar2.d();
        if (hVar.a().size() != hVar2.a().size()) {
            glide.b_.a.v.d.c("Curves must have the same number of control points. Shape 1: " + hVar.a().size() + "\tShape 2: " + hVar2.a().size());
        }
        int min = Math.min(hVar.a().size(), hVar2.a().size());
        if (this.a.size() < min) {
            for (int size = this.a.size(); size < min; size++) {
                this.a.add(new glide.b_.a.s.a());
            }
        } else if (this.a.size() > min) {
            for (int size2 = this.a.size() - 1; size2 >= min; size2--) {
                List<glide.b_.a.s.a> list = this.a;
                list.remove(list.size() - 1);
            }
        }
        PointF b = hVar.b();
        PointF b2 = hVar2.b();
        e(glide.b_.a.v.g.j(b.x, b2.x, f2), glide.b_.a.v.g.j(b.y, b2.y, f2));
        for (int size3 = this.a.size() - 1; size3 >= 0; size3--) {
            glide.b_.a.s.a aVar = hVar.a().get(size3);
            glide.b_.a.s.a aVar2 = hVar2.a().get(size3);
            PointF a = aVar.a();
            PointF b3 = aVar.b();
            PointF c2 = aVar.c();
            PointF a2 = aVar2.a();
            PointF b4 = aVar2.b();
            PointF c3 = aVar2.c();
            this.a.get(size3).d(glide.b_.a.v.g.j(a.x, a2.x, f2), glide.b_.a.v.g.j(a.y, a2.y, f2));
            this.a.get(size3).e(glide.b_.a.v.g.j(b3.x, b4.x, f2), glide.b_.a.v.g.j(b3.y, b4.y, f2));
            this.a.get(size3).f(glide.b_.a.v.g.j(c2.x, c3.x, f2), glide.b_.a.v.g.j(c2.y, c3.y, f2));
        }
    }

    public boolean d() {
        return this.f753c;
    }

    public final void e(float f2, float f3) {
        if (this.b == null) {
            this.b = new PointF();
        }
        this.b.set(f2, f3);
    }

    public String toString() {
        return "ShapeData{numCurves=" + this.a.size() + "closed=" + this.f753c + '}';
    }

    public h() {
        this.a = new ArrayList();
    }
}
