package f.b.a.q.b;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import f.b.a.q.c.a;
import java.util.List;

/* compiled from: RectangleContent.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class o implements a.b, k, m {

    /* renamed from: c, reason: collision with root package name */
    public final String f689c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f690d;

    /* renamed from: e, reason: collision with root package name */
    public final f.b.a.f f691e;

    /* renamed from: f, reason: collision with root package name */
    public final f.b.a.q.c.a<?, PointF> f692f;
    public final f.b.a.q.c.a<?, PointF> g;
    public final f.b.a.q.c.a<?, Float> h;
    public boolean j;
    public final Path a = new Path();
    public final RectF b = new RectF();
    public b i = new b();

    public o(f.b.a.f fVar, f.b.a.s.k.a aVar, f.b.a.s.j.f fVar2) {
        this.f689c = fVar2.c();
        this.f690d = fVar2.f();
        this.f691e = fVar;
        f.b.a.q.c.a<PointF, PointF> a = fVar2.d().a();
        this.f692f = a;
        f.b.a.q.c.a<PointF, PointF> a2 = fVar2.e().a();
        this.g = a2;
        f.b.a.q.c.a<Float, Float> a3 = fVar2.b().a();
        this.h = a3;
        aVar.h(a);
        aVar.h(a2);
        aVar.h(a3);
        a.a(this);
        a2.a(this);
        a3.a(this);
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
                    this.i.a(sVar);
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
        this.j = false;
        this.f691e.invalidateSelf();
    }

    @Override // f.b.a.s.e
    public <T> void g(T t, @Nullable f.b.a.w.c<T> cVar) {
        if (t == f.b.a.k.h) {
            this.g.m(cVar);
        } else if (t == f.b.a.k.j) {
            this.f692f.m(cVar);
        } else if (t == f.b.a.k.i) {
            this.h.m(cVar);
        }
    }

    @Override // f.b.a.q.b.c
    public String getName() {
        return this.f689c;
    }

    @Override // f.b.a.q.b.m
    public Path getPath() {
        if (this.j) {
            return this.a;
        }
        this.a.reset();
        if (this.f690d) {
            this.j = true;
            return this.a;
        }
        PointF h = this.g.h();
        float f2 = h.x / 2.0f;
        float f3 = h.y / 2.0f;
        f.b.a.q.c.a<?, Float> aVar = this.h;
        float o = aVar == null ? 0.0f : ((f.b.a.q.c.c) aVar).o();
        float min = Math.min(f2, f3);
        if (o > min) {
            o = min;
        }
        PointF h2 = this.f692f.h();
        this.a.moveTo(h2.x + f2, (h2.y - f3) + o);
        this.a.lineTo(h2.x + f2, (h2.y + f3) - o);
        if (o > 0.0f) {
            RectF rectF = this.b;
            float f4 = h2.x;
            float f5 = o * 2.0f;
            float f6 = h2.y;
            rectF.set((f4 + f2) - f5, (f6 + f3) - f5, f4 + f2, f6 + f3);
            this.a.arcTo(this.b, 0.0f, 90.0f, false);
        }
        this.a.lineTo((h2.x - f2) + o, h2.y + f3);
        if (o > 0.0f) {
            RectF rectF2 = this.b;
            float f7 = h2.x;
            float f8 = h2.y;
            float f9 = o * 2.0f;
            rectF2.set(f7 - f2, (f8 + f3) - f9, (f7 - f2) + f9, f8 + f3);
            this.a.arcTo(this.b, 90.0f, 90.0f, false);
        }
        this.a.lineTo(h2.x - f2, (h2.y - f3) + o);
        if (o > 0.0f) {
            RectF rectF3 = this.b;
            float f10 = h2.x;
            float f11 = h2.y;
            float f12 = o * 2.0f;
            rectF3.set(f10 - f2, f11 - f3, (f10 - f2) + f12, (f11 - f3) + f12);
            this.a.arcTo(this.b, 180.0f, 90.0f, false);
        }
        this.a.lineTo((h2.x + f2) - o, h2.y - f3);
        if (o > 0.0f) {
            RectF rectF4 = this.b;
            float f13 = h2.x;
            float f14 = o * 2.0f;
            float f15 = h2.y;
            rectF4.set((f13 + f2) - f14, f15 - f3, f13 + f2, (f15 - f3) + f14);
            this.a.arcTo(this.b, 270.0f, 90.0f, false);
        }
        this.a.close();
        this.i.b(this.a);
        this.j = true;
        return this.a;
    }
}
