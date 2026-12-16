package f.b.a.q.b;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import f.b.a.q.c.a;
import java.util.ArrayList;
import java.util.List;

/* compiled from: BaseStrokeContent.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public abstract class a implements a.b, k, e {

    /* renamed from: e, reason: collision with root package name */
    public final f.b.a.f f664e;

    /* renamed from: f, reason: collision with root package name */
    public final f.b.a.s.k.a f665f;
    public final float[] h;
    public final Paint i;
    public final f.b.a.q.c.a<?, Float> j;
    public final f.b.a.q.c.a<?, Integer> k;
    public final List<f.b.a.q.c.a<?, Float>> l;

    @Nullable
    public final f.b.a.q.c.a<?, Float> m;

    @Nullable
    public f.b.a.q.c.a<ColorFilter, ColorFilter> n;
    public final PathMeasure a = new PathMeasure();
    public final Path b = new Path();

    /* renamed from: c, reason: collision with root package name */
    public final Path f662c = new Path();

    /* renamed from: d, reason: collision with root package name */
    public final RectF f663d = new RectF();
    public final List<b> g = new ArrayList();

    /* compiled from: BaseStrokeContent.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static final class b {
        public final List<m> a;

        @Nullable
        public final s b;

        public b(@Nullable s sVar) {
            this.a = new ArrayList();
            this.b = sVar;
        }
    }

    public a(f.b.a.f fVar, f.b.a.s.k.a aVar, Paint.Cap cap, Paint.Join join, float f2, f.b.a.s.i.d dVar, f.b.a.s.i.b bVar, List<f.b.a.s.i.b> list, f.b.a.s.i.b bVar2) {
        f.b.a.q.a aVar2 = new f.b.a.q.a(1);
        this.i = aVar2;
        this.f664e = fVar;
        this.f665f = aVar;
        aVar2.setStyle(Paint.Style.STROKE);
        aVar2.setStrokeCap(cap);
        aVar2.setStrokeJoin(join);
        aVar2.setStrokeMiter(f2);
        this.k = dVar.a();
        this.j = bVar.a();
        if (bVar2 == null) {
            this.m = null;
        } else {
            this.m = bVar2.a();
        }
        this.l = new ArrayList(list.size());
        this.h = new float[list.size()];
        for (int i = 0; i < list.size(); i++) {
            this.l.add(list.get(i).a());
        }
        aVar.h(this.k);
        aVar.h(this.j);
        for (int i2 = 0; i2 < this.l.size(); i2++) {
            aVar.h(this.l.get(i2));
        }
        f.b.a.q.c.a<?, Float> aVar3 = this.m;
        if (aVar3 != null) {
            aVar.h(aVar3);
        }
        this.k.a(this);
        this.j.a(this);
        for (int i3 = 0; i3 < list.size(); i3++) {
            this.l.get(i3).a(this);
        }
        f.b.a.q.c.a<?, Float> aVar4 = this.m;
        if (aVar4 != null) {
            aVar4.a(this);
        }
    }

    @Override // f.b.a.q.c.a.b
    public void a() {
        this.f664e.invalidateSelf();
    }

    @Override // f.b.a.q.b.c
    public void b(List<c> list, List<c> list2) {
        s sVar = null;
        for (int size = list.size() - 1; size >= 0; size--) {
            c cVar = list.get(size);
            if (cVar instanceof s) {
                s sVar2 = (s) cVar;
                if (sVar2.i() == ShapeTrimPath.Type.INDIVIDUALLY) {
                    sVar = sVar2;
                }
            }
        }
        if (sVar != null) {
            sVar.c(this);
        }
        b bVar = null;
        for (int size2 = list2.size() - 1; size2 >= 0; size2--) {
            c cVar2 = list2.get(size2);
            if (cVar2 instanceof s) {
                s sVar3 = (s) cVar2;
                if (sVar3.i() == ShapeTrimPath.Type.INDIVIDUALLY) {
                    if (bVar != null) {
                        this.g.add(bVar);
                    }
                    bVar = new b(sVar3);
                    sVar3.c(this);
                }
            }
            if (cVar2 instanceof m) {
                if (bVar == null) {
                    bVar = new b(sVar);
                }
                bVar.a.add((m) cVar2);
            }
        }
        if (bVar != null) {
            this.g.add(bVar);
        }
    }

    @Override // f.b.a.s.e
    public void c(f.b.a.s.d dVar, int i, List<f.b.a.s.d> list, f.b.a.s.d dVar2) {
        f.b.a.v.g.l(dVar, i, list, dVar2, this);
    }

    @Override // f.b.a.q.b.e
    public void d(RectF rectF, Matrix matrix, boolean z) {
        f.b.a.c.a("StrokeContent#getBounds");
        this.b.reset();
        for (int i = 0; i < this.g.size(); i++) {
            b bVar = this.g.get(i);
            for (int i2 = 0; i2 < bVar.a.size(); i2++) {
                this.b.addPath(((m) bVar.a.get(i2)).getPath(), matrix);
            }
        }
        this.b.computeBounds(this.f663d, false);
        float o = ((f.b.a.q.c.c) this.j).o();
        RectF rectF2 = this.f663d;
        float f2 = o / 2.0f;
        rectF2.set(rectF2.left - f2, rectF2.top - f2, rectF2.right + f2, rectF2.bottom + f2);
        rectF.set(this.f663d);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
        f.b.a.c.b("StrokeContent#getBounds");
    }

    public final void e(Matrix matrix) {
        f.b.a.c.a("StrokeContent#applyDashPattern");
        if (this.l.isEmpty()) {
            f.b.a.c.b("StrokeContent#applyDashPattern");
            return;
        }
        float g = f.b.a.v.h.g(matrix);
        for (int i = 0; i < this.l.size(); i++) {
            this.h[i] = this.l.get(i).h().floatValue();
            if (i % 2 == 0) {
                float[] fArr = this.h;
                if (fArr[i] < 1.0f) {
                    fArr[i] = 1.0f;
                }
            } else {
                float[] fArr2 = this.h;
                if (fArr2[i] < 0.1f) {
                    fArr2[i] = 0.1f;
                }
            }
            float[] fArr3 = this.h;
            fArr3[i] = fArr3[i] * g;
        }
        f.b.a.q.c.a<?, Float> aVar = this.m;
        this.i.setPathEffect(new DashPathEffect(this.h, aVar == null ? 0.0f : g * aVar.h().floatValue()));
        f.b.a.c.b("StrokeContent#applyDashPattern");
    }

    @Override // f.b.a.q.b.e
    public void f(Canvas canvas, Matrix matrix, int i) {
        f.b.a.c.a("StrokeContent#draw");
        if (f.b.a.v.h.h(matrix)) {
            f.b.a.c.b("StrokeContent#draw");
            return;
        }
        this.i.setAlpha(f.b.a.v.g.c((int) ((((i / 255.0f) * ((f.b.a.q.c.e) this.k).o()) / 100.0f) * 255.0f), 0, 255));
        this.i.setStrokeWidth(((f.b.a.q.c.c) this.j).o() * f.b.a.v.h.g(matrix));
        if (this.i.getStrokeWidth() <= 0.0f) {
            f.b.a.c.b("StrokeContent#draw");
            return;
        }
        e(matrix);
        f.b.a.q.c.a<ColorFilter, ColorFilter> aVar = this.n;
        if (aVar != null) {
            this.i.setColorFilter(aVar.h());
        }
        for (int i2 = 0; i2 < this.g.size(); i2++) {
            b bVar = this.g.get(i2);
            if (bVar.b != null) {
                h(canvas, bVar, matrix);
            } else {
                f.b.a.c.a("StrokeContent#buildPath");
                this.b.reset();
                for (int size = bVar.a.size() - 1; size >= 0; size--) {
                    this.b.addPath(((m) bVar.a.get(size)).getPath(), matrix);
                }
                f.b.a.c.b("StrokeContent#buildPath");
                f.b.a.c.a("StrokeContent#drawPath");
                canvas.drawPath(this.b, this.i);
                f.b.a.c.b("StrokeContent#drawPath");
            }
        }
        f.b.a.c.b("StrokeContent#draw");
    }

    @Override // f.b.a.s.e
    @CallSuper
    public <T> void g(T t, @Nullable f.b.a.w.c<T> cVar) {
        if (t == f.b.a.k.f655d) {
            this.k.m(cVar);
            return;
        }
        if (t == f.b.a.k.o) {
            this.j.m(cVar);
            return;
        }
        if (t == f.b.a.k.C) {
            if (cVar == null) {
                this.n = null;
                return;
            }
            f.b.a.q.c.p pVar = new f.b.a.q.c.p(cVar);
            this.n = pVar;
            pVar.a(this);
            this.f665f.h(this.n);
        }
    }

    public final void h(Canvas canvas, b bVar, Matrix matrix) {
        f.b.a.c.a("StrokeContent#applyTrimPath");
        if (bVar.b == null) {
            f.b.a.c.b("StrokeContent#applyTrimPath");
            return;
        }
        this.b.reset();
        for (int size = bVar.a.size() - 1; size >= 0; size--) {
            this.b.addPath(((m) bVar.a.get(size)).getPath(), matrix);
        }
        this.a.setPath(this.b, false);
        float length = this.a.getLength();
        while (this.a.nextContour()) {
            length += this.a.getLength();
        }
        float floatValue = (bVar.b.g().h().floatValue() * length) / 360.0f;
        float floatValue2 = ((bVar.b.h().h().floatValue() * length) / 100.0f) + floatValue;
        float floatValue3 = ((bVar.b.e().h().floatValue() * length) / 100.0f) + floatValue;
        float f2 = 0.0f;
        for (int size2 = bVar.a.size() - 1; size2 >= 0; size2--) {
            this.f662c.set(((m) bVar.a.get(size2)).getPath());
            this.f662c.transform(matrix);
            this.a.setPath(this.f662c, false);
            float length2 = this.a.getLength();
            if (floatValue3 > length) {
                float f3 = floatValue3 - length;
                if (f3 < f2 + length2 && f2 < f3) {
                    f.b.a.v.h.a(this.f662c, floatValue2 > length ? (floatValue2 - length) / length2 : 0.0f, Math.min(f3 / length2, 1.0f), 0.0f);
                    canvas.drawPath(this.f662c, this.i);
                    f2 += length2;
                }
            }
            float f4 = f2 + length2;
            if (f4 >= floatValue2 && f2 <= floatValue3) {
                if (f4 <= floatValue3 && floatValue2 < f2) {
                    canvas.drawPath(this.f662c, this.i);
                } else {
                    f.b.a.v.h.a(this.f662c, floatValue2 < f2 ? 0.0f : (floatValue2 - f2) / length2, floatValue3 <= f4 ? (floatValue3 - f2) / length2 : 1.0f, 0.0f);
                    canvas.drawPath(this.f662c, this.i);
                }
            }
            f2 += length2;
        }
        f.b.a.c.b("StrokeContent#applyTrimPath");
    }
}
