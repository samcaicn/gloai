package f.b.a.q.b;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import f.b.a.q.c.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;

/* compiled from: RepeaterContent.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class p implements e, m, j, a.b, k {
    public final Matrix a = new Matrix();
    public final Path b = new Path();

    /* renamed from: c, reason: collision with root package name */
    public final f.b.a.f f693c;

    /* renamed from: d, reason: collision with root package name */
    public final f.b.a.s.k.a f694d;

    /* renamed from: e, reason: collision with root package name */
    public final String f695e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f696f;
    public final f.b.a.q.c.a<Float, Float> g;
    public final f.b.a.q.c.a<Float, Float> h;
    public final f.b.a.q.c.o i;
    public d j;

    public p(f.b.a.f fVar, f.b.a.s.k.a aVar, f.b.a.s.j.g gVar) {
        this.f693c = fVar;
        this.f694d = aVar;
        this.f695e = gVar.c();
        this.f696f = gVar.f();
        f.b.a.q.c.a<Float, Float> a = gVar.b().a();
        this.g = a;
        aVar.h(a);
        a.a(this);
        f.b.a.q.c.a<Float, Float> a2 = gVar.d().a();
        this.h = a2;
        aVar.h(a2);
        a2.a(this);
        f.b.a.q.c.o b = gVar.e().b();
        this.i = b;
        b.a(aVar);
        b.b(this);
    }

    @Override // f.b.a.q.c.a.b
    public void a() {
        this.f693c.invalidateSelf();
    }

    @Override // f.b.a.q.b.c
    public void b(List<c> list, List<c> list2) {
        this.j.b(list, list2);
    }

    @Override // f.b.a.s.e
    public void c(f.b.a.s.d dVar, int i, List<f.b.a.s.d> list, f.b.a.s.d dVar2) {
        f.b.a.v.g.l(dVar, i, list, dVar2, this);
    }

    @Override // f.b.a.q.b.e
    public void d(RectF rectF, Matrix matrix, boolean z) {
        this.j.d(rectF, matrix, z);
    }

    @Override // f.b.a.q.b.j
    public void e(ListIterator<c> listIterator) {
        if (this.j != null) {
            return;
        }
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        ArrayList arrayList = new ArrayList();
        while (listIterator.hasPrevious()) {
            arrayList.add(listIterator.previous());
            listIterator.remove();
        }
        Collections.reverse(arrayList);
        this.j = new d(this.f693c, this.f694d, "Repeater", this.f696f, arrayList, null);
    }

    @Override // f.b.a.q.b.e
    public void f(Canvas canvas, Matrix matrix, int i) {
        float floatValue = this.g.h().floatValue();
        float floatValue2 = this.h.h().floatValue();
        float floatValue3 = this.i.i().h().floatValue() / 100.0f;
        float floatValue4 = this.i.e().h().floatValue() / 100.0f;
        for (int i2 = ((int) floatValue) - 1; i2 >= 0; i2--) {
            this.a.set(matrix);
            float f2 = i2;
            this.a.preConcat(this.i.g(f2 + floatValue2));
            this.j.f(canvas, this.a, (int) (i * f.b.a.v.g.j(floatValue3, floatValue4, f2 / floatValue)));
        }
    }

    @Override // f.b.a.s.e
    public <T> void g(T t, @Nullable f.b.a.w.c<T> cVar) {
        if (this.i.c(t, cVar)) {
            return;
        }
        if (t == f.b.a.k.q) {
            this.g.m(cVar);
        } else if (t == f.b.a.k.r) {
            this.h.m(cVar);
        }
    }

    @Override // f.b.a.q.b.c
    public String getName() {
        return this.f695e;
    }

    @Override // f.b.a.q.b.m
    public Path getPath() {
        Path path = this.j.getPath();
        this.b.reset();
        float floatValue = this.g.h().floatValue();
        float floatValue2 = this.h.h().floatValue();
        for (int i = ((int) floatValue) - 1; i >= 0; i--) {
            this.a.set(this.i.g(i + floatValue2));
            this.b.addPath(path, this.a);
        }
        return this.b;
    }
}
