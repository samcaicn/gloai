package f.b.a.q.b;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import f.b.a.q.c.a;
import java.util.ArrayList;
import java.util.List;

/* compiled from: FillContent.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class g implements e, a.b, k {
    public final Path a;
    public final Paint b;

    /* renamed from: c, reason: collision with root package name */
    public final f.b.a.s.k.a f674c;

    /* renamed from: d, reason: collision with root package name */
    public final String f675d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f676e;

    /* renamed from: f, reason: collision with root package name */
    public final List<m> f677f;
    public final f.b.a.q.c.a<Integer, Integer> g;
    public final f.b.a.q.c.a<Integer, Integer> h;

    @Nullable
    public f.b.a.q.c.a<ColorFilter, ColorFilter> i;
    public final f.b.a.f j;

    public g(f.b.a.f fVar, f.b.a.s.k.a aVar, f.b.a.s.j.i iVar) {
        Path path = new Path();
        this.a = path;
        this.b = new f.b.a.q.a(1);
        this.f677f = new ArrayList();
        this.f674c = aVar;
        this.f675d = iVar.d();
        this.f676e = iVar.f();
        this.j = fVar;
        if (iVar.b() != null && iVar.e() != null) {
            path.setFillType(iVar.c());
            f.b.a.q.c.a<Integer, Integer> a = iVar.b().a();
            this.g = a;
            a.a(this);
            aVar.h(a);
            f.b.a.q.c.a<Integer, Integer> a2 = iVar.e().a();
            this.h = a2;
            a2.a(this);
            aVar.h(a2);
            return;
        }
        this.g = null;
        this.h = null;
    }

    @Override // f.b.a.q.c.a.b
    public void a() {
        this.j.invalidateSelf();
    }

    @Override // f.b.a.q.b.c
    public void b(List<c> list, List<c> list2) {
        for (int i = 0; i < list2.size(); i++) {
            c cVar = list2.get(i);
            if (cVar instanceof m) {
                this.f677f.add((m) cVar);
            }
        }
    }

    @Override // f.b.a.s.e
    public void c(f.b.a.s.d dVar, int i, List<f.b.a.s.d> list, f.b.a.s.d dVar2) {
        f.b.a.v.g.l(dVar, i, list, dVar2, this);
    }

    @Override // f.b.a.q.b.e
    public void d(RectF rectF, Matrix matrix, boolean z) {
        this.a.reset();
        for (int i = 0; i < this.f677f.size(); i++) {
            this.a.addPath(this.f677f.get(i).getPath(), matrix);
        }
        this.a.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    @Override // f.b.a.q.b.e
    public void f(Canvas canvas, Matrix matrix, int i) {
        if (this.f676e) {
            return;
        }
        f.b.a.c.a("FillContent#draw");
        this.b.setColor(((f.b.a.q.c.b) this.g).o());
        this.b.setAlpha(f.b.a.v.g.c((int) ((((i / 255.0f) * this.h.h().intValue()) / 100.0f) * 255.0f), 0, 255));
        f.b.a.q.c.a<ColorFilter, ColorFilter> aVar = this.i;
        if (aVar != null) {
            this.b.setColorFilter(aVar.h());
        }
        this.a.reset();
        for (int i2 = 0; i2 < this.f677f.size(); i2++) {
            this.a.addPath(this.f677f.get(i2).getPath(), matrix);
        }
        canvas.drawPath(this.a, this.b);
        f.b.a.c.b("FillContent#draw");
    }

    @Override // f.b.a.s.e
    public <T> void g(T t, @Nullable f.b.a.w.c<T> cVar) {
        if (t == f.b.a.k.a) {
            this.g.m(cVar);
            return;
        }
        if (t == f.b.a.k.f655d) {
            this.h.m(cVar);
            return;
        }
        if (t == f.b.a.k.C) {
            if (cVar == null) {
                this.i = null;
                return;
            }
            f.b.a.q.c.p pVar = new f.b.a.q.c.p(cVar);
            this.i = pVar;
            pVar.a(this);
            this.f674c.h(this.i);
        }
    }

    @Override // f.b.a.q.b.c
    public String getName() {
        return this.f675d;
    }
}
