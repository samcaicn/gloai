package f.b.a.q.b;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.LongSparseArray;
import com.airbnb.lottie.model.content.GradientType;
import f.b.a.q.c.a;
import java.util.ArrayList;
import java.util.List;

/* compiled from: GradientFillContent.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class h implements e, a.b, k {

    @NonNull
    public final String a;
    public final boolean b;

    /* renamed from: c, reason: collision with root package name */
    public final f.b.a.s.k.a f678c;

    /* renamed from: d, reason: collision with root package name */
    public final LongSparseArray<LinearGradient> f679d = new LongSparseArray<>();

    /* renamed from: e, reason: collision with root package name */
    public final LongSparseArray<RadialGradient> f680e = new LongSparseArray<>();

    /* renamed from: f, reason: collision with root package name */
    public final Path f681f;
    public final Paint g;
    public final RectF h;
    public final List<m> i;
    public final GradientType j;
    public final f.b.a.q.c.a<f.b.a.s.j.c, f.b.a.s.j.c> k;
    public final f.b.a.q.c.a<Integer, Integer> l;
    public final f.b.a.q.c.a<PointF, PointF> m;
    public final f.b.a.q.c.a<PointF, PointF> n;

    @Nullable
    public f.b.a.q.c.a<ColorFilter, ColorFilter> o;

    @Nullable
    public f.b.a.q.c.p p;
    public final f.b.a.f q;
    public final int r;

    public h(f.b.a.f fVar, f.b.a.s.k.a aVar, f.b.a.s.j.d dVar) {
        Path path = new Path();
        this.f681f = path;
        this.g = new f.b.a.q.a(1);
        this.h = new RectF();
        this.i = new ArrayList();
        this.f678c = aVar;
        this.a = dVar.f();
        this.b = dVar.i();
        this.q = fVar;
        this.j = dVar.e();
        path.setFillType(dVar.c());
        this.r = (int) (fVar.m().d() / 32.0f);
        f.b.a.q.c.a<f.b.a.s.j.c, f.b.a.s.j.c> a = dVar.d().a();
        this.k = a;
        a.a(this);
        aVar.h(a);
        f.b.a.q.c.a<Integer, Integer> a2 = dVar.g().a();
        this.l = a2;
        a2.a(this);
        aVar.h(a2);
        f.b.a.q.c.a<PointF, PointF> a3 = dVar.h().a();
        this.m = a3;
        a3.a(this);
        aVar.h(a3);
        f.b.a.q.c.a<PointF, PointF> a4 = dVar.b().a();
        this.n = a4;
        a4.a(this);
        aVar.h(a4);
    }

    @Override // f.b.a.q.c.a.b
    public void a() {
        this.q.invalidateSelf();
    }

    @Override // f.b.a.q.b.c
    public void b(List<c> list, List<c> list2) {
        for (int i = 0; i < list2.size(); i++) {
            c cVar = list2.get(i);
            if (cVar instanceof m) {
                this.i.add((m) cVar);
            }
        }
    }

    @Override // f.b.a.s.e
    public void c(f.b.a.s.d dVar, int i, List<f.b.a.s.d> list, f.b.a.s.d dVar2) {
        f.b.a.v.g.l(dVar, i, list, dVar2, this);
    }

    @Override // f.b.a.q.b.e
    public void d(RectF rectF, Matrix matrix, boolean z) {
        this.f681f.reset();
        for (int i = 0; i < this.i.size(); i++) {
            this.f681f.addPath(this.i.get(i).getPath(), matrix);
        }
        this.f681f.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    public final int[] e(int[] iArr) {
        f.b.a.q.c.p pVar = this.p;
        if (pVar != null) {
            Integer[] numArr = (Integer[]) pVar.h();
            int i = 0;
            if (iArr.length == numArr.length) {
                while (i < iArr.length) {
                    iArr[i] = numArr[i].intValue();
                    i++;
                }
            } else {
                iArr = new int[numArr.length];
                while (i < numArr.length) {
                    iArr[i] = numArr[i].intValue();
                    i++;
                }
            }
        }
        return iArr;
    }

    @Override // f.b.a.q.b.e
    public void f(Canvas canvas, Matrix matrix, int i) {
        Shader j;
        if (this.b) {
            return;
        }
        f.b.a.c.a("GradientFillContent#draw");
        this.f681f.reset();
        for (int i2 = 0; i2 < this.i.size(); i2++) {
            this.f681f.addPath(this.i.get(i2).getPath(), matrix);
        }
        this.f681f.computeBounds(this.h, false);
        if (this.j == GradientType.LINEAR) {
            j = i();
        } else {
            j = j();
        }
        j.setLocalMatrix(matrix);
        this.g.setShader(j);
        f.b.a.q.c.a<ColorFilter, ColorFilter> aVar = this.o;
        if (aVar != null) {
            this.g.setColorFilter(aVar.h());
        }
        this.g.setAlpha(f.b.a.v.g.c((int) ((((i / 255.0f) * this.l.h().intValue()) / 100.0f) * 255.0f), 0, 255));
        canvas.drawPath(this.f681f, this.g);
        f.b.a.c.b("GradientFillContent#draw");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // f.b.a.s.e
    public <T> void g(T t, @Nullable f.b.a.w.c<T> cVar) {
        if (t == f.b.a.k.f655d) {
            this.l.m(cVar);
            return;
        }
        if (t == f.b.a.k.C) {
            if (cVar == null) {
                this.o = null;
                return;
            }
            f.b.a.q.c.p pVar = new f.b.a.q.c.p(cVar);
            this.o = pVar;
            pVar.a(this);
            this.f678c.h(this.o);
            return;
        }
        if (t == f.b.a.k.D) {
            if (cVar == null) {
                f.b.a.q.c.p pVar2 = this.p;
                if (pVar2 != null) {
                    this.f678c.B(pVar2);
                }
                this.p = null;
                return;
            }
            f.b.a.q.c.p pVar3 = new f.b.a.q.c.p(cVar);
            this.p = pVar3;
            pVar3.a(this);
            this.f678c.h(this.p);
        }
    }

    @Override // f.b.a.q.b.c
    public String getName() {
        return this.a;
    }

    public final int h() {
        int round = Math.round(this.m.f() * this.r);
        int round2 = Math.round(this.n.f() * this.r);
        int round3 = Math.round(this.k.f() * this.r);
        int i = round != 0 ? 527 * round : 17;
        if (round2 != 0) {
            i = i * 31 * round2;
        }
        return round3 != 0 ? i * 31 * round3 : i;
    }

    public final LinearGradient i() {
        long h = h();
        LinearGradient linearGradient = (LinearGradient) this.f679d.get(h);
        if (linearGradient != null) {
            return linearGradient;
        }
        PointF h2 = this.m.h();
        PointF h3 = this.n.h();
        f.b.a.s.j.c h4 = this.k.h();
        LinearGradient linearGradient2 = new LinearGradient(h2.x, h2.y, h3.x, h3.y, e(h4.a()), h4.b(), Shader.TileMode.CLAMP);
        this.f679d.put(h, linearGradient2);
        return linearGradient2;
    }

    public final RadialGradient j() {
        long h = h();
        RadialGradient radialGradient = (RadialGradient) this.f680e.get(h);
        if (radialGradient != null) {
            return radialGradient;
        }
        PointF h2 = this.m.h();
        PointF h3 = this.n.h();
        f.b.a.s.j.c h4 = this.k.h();
        int[] e2 = e(h4.a());
        float[] b = h4.b();
        float f2 = h2.x;
        float f3 = h2.y;
        float hypot = (float) Math.hypot(h3.x - f2, h3.y - f3);
        RadialGradient radialGradient2 = new RadialGradient(f2, f3, hypot <= 0.0f ? 0.001f : hypot, e2, b, Shader.TileMode.CLAMP);
        this.f680e.put(h, radialGradient2);
        return radialGradient2;
    }
}
