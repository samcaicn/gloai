package f.b.a.q.b;

import android.graphics.Path;
import android.graphics.PointF;
import androidx.annotation.Nullable;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import f.b.a.q.c.a;
import java.util.List;

/* compiled from: EllipseContent.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class f implements m, a.b, k {
    public final String b;

    /* renamed from: c, reason: collision with root package name */
    public final f.b.a.f f670c;

    /* renamed from: d, reason: collision with root package name */
    public final f.b.a.q.c.a<?, PointF> f671d;

    /* renamed from: e, reason: collision with root package name */
    public final f.b.a.q.c.a<?, PointF> f672e;

    /* renamed from: f, reason: collision with root package name */
    public final f.b.a.s.j.a f673f;
    public boolean h;
    public final Path a = new Path();
    public b g = new b();

    public f(f.b.a.f fVar, f.b.a.s.k.a aVar, f.b.a.s.j.a aVar2) {
        this.b = aVar2.b();
        this.f670c = fVar;
        f.b.a.q.c.a<PointF, PointF> a = aVar2.d().a();
        this.f671d = a;
        f.b.a.q.c.a<PointF, PointF> a2 = aVar2.c().a();
        this.f672e = a2;
        this.f673f = aVar2;
        aVar.h(a);
        aVar.h(a2);
        a.a(this);
        a2.a(this);
    }

    @Override // f.b.a.q.c.a.b
    public void a() {
        e();
    }

    @Override // f.b.a.q.b.c
    public void b(List<c> list, List<c> list2) {
        for (int i = 0; i < list.size(); i++) {
            c cVar = list.get(i);
            if (cVar instanceof s) {
                s sVar = (s) cVar;
                if (sVar.i() == ShapeTrimPath.Type.SIMULTANEOUSLY) {
                    this.g.a(sVar);
                    sVar.c(this);
                }
            }
        }
    }

    @Override // f.b.a.s.e
    public void c(f.b.a.s.d dVar, int i, List<f.b.a.s.d> list, f.b.a.s.d dVar2) {
        f.b.a.v.g.l(dVar, i, list, dVar2, this);
    }

    public final void e() {
        this.h = false;
        this.f670c.invalidateSelf();
    }

    @Override // f.b.a.s.e
    public <T> void g(T t, @Nullable f.b.a.w.c<T> cVar) {
        if (t == f.b.a.k.g) {
            this.f671d.m(cVar);
        } else if (t == f.b.a.k.j) {
            this.f672e.m(cVar);
        }
    }

    @Override // f.b.a.q.b.c
    public String getName() {
        return this.b;
    }

    @Override // f.b.a.q.b.m
    public Path getPath() {
        if (this.h) {
            return this.a;
        }
        this.a.reset();
        if (this.f673f.e()) {
            this.h = true;
            return this.a;
        }
        PointF h = this.f671d.h();
        float f2 = h.x / 2.0f;
        float f3 = h.y / 2.0f;
        float f4 = f2 * 0.55228f;
        float f5 = 0.55228f * f3;
        this.a.reset();
        if (this.f673f.f()) {
            float f6 = -f3;
            this.a.moveTo(0.0f, f6);
            float f7 = 0.0f - f4;
            float f8 = -f2;
            float f9 = 0.0f - f5;
            this.a.cubicTo(f7, f6, f8, f9, f8, 0.0f);
            float f10 = f5 + 0.0f;
            this.a.cubicTo(f8, f10, f7, f3, 0.0f, f3);
            float f11 = f4 + 0.0f;
            this.a.cubicTo(f11, f3, f2, f10, f2, 0.0f);
            this.a.cubicTo(f2, f9, f11, f6, 0.0f, f6);
        } else {
            float f12 = -f3;
            this.a.moveTo(0.0f, f12);
            float f13 = f4 + 0.0f;
            float f14 = 0.0f - f5;
            this.a.cubicTo(f13, f12, f2, f14, f2, 0.0f);
            float f15 = f5 + 0.0f;
            this.a.cubicTo(f2, f15, f13, f3, 0.0f, f3);
            float f16 = 0.0f - f4;
            float f17 = -f2;
            this.a.cubicTo(f16, f3, f17, f15, f17, 0.0f);
            this.a.cubicTo(f17, f14, f16, f12, 0.0f, f12);
        }
        PointF h2 = this.f672e.h();
        this.a.offset(h2.x, h2.y);
        this.a.close();
        this.g.b(this.a);
        this.h = true;
        return this.a;
    }
}
