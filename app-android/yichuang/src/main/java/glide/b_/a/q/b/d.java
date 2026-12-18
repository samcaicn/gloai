package glide.b_.a.q.b;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import glide.b_.a.q.c.a;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ContentGroup.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class d implements e, m, a.b, glide.b_.a.s.e {
    public Paint a;
    public RectF b;

    /* renamed from: c, reason: collision with root package name */
    public final Matrix f666c;

    /* renamed from: d, reason: collision with root package name */
    public final Path f667d;

    /* renamed from: e, reason: collision with root package name */
    public final RectF f668e;

    /* renamed from: f, reason: collision with root package name */
    public final String f669f;
    public final boolean g;
    public final List<c> h;
    public final glide.b_.a.f i;

    @Nullable
    public List<m> j;

    @Nullable
    public glide.b_.a.q.c.o k;

    public d(glide.b_.a.f fVar, glide.b_.a.s.k.a aVar, glide.b_.a.s.j.j jVar) {
        this(fVar, aVar, jVar.c(), jVar.d(), e(fVar, aVar, jVar.b()), h(jVar.b()));
    }

    public static List<c> e(glide.b_.a.f fVar, glide.b_.a.s.k.a aVar, List<glide.b_.a.s.j.b> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            c a = list.get(i).a(fVar, aVar);
            if (a != null) {
                arrayList.add(a);
            }
        }
        return arrayList;
    }

    @Nullable
    public static glide.b_.a.s.i.l h(List<glide.b_.a.s.j.b> list) {
        for (int i = 0; i < list.size(); i++) {
            glide.b_.a.s.j.b bVar = list.get(i);
            if (bVar instanceof glide.b_.a.s.i.l) {
                return (glide.b_.a.s.i.l) bVar;
            }
        }
        return null;
    }

    @Override // glide.b_.a.q.c.a.b
    public void a() {
        this.i.invalidateSelf();
    }

    @Override // glide.b_.a.q.b.c
    public void b(List<c> list, List<c> list2) {
        ArrayList arrayList = new ArrayList(list.size() + this.h.size());
        arrayList.addAll(list);
        for (int size = this.h.size() - 1; size >= 0; size--) {
            c cVar = this.h.get(size);
            cVar.b(arrayList, this.h.subList(0, size));
            arrayList.add(cVar);
        }
    }

    @Override // glide.b_.a.s.e
    public void c(glide.b_.a.s.d dVar, int i, List<glide.b_.a.s.d> list, glide.b_.a.s.d dVar2) {
        if (dVar.g(getName(), i)) {
            if (!"__container".equals(getName())) {
                dVar2 = dVar2.a(getName());
                if (dVar.c(getName(), i)) {
                    list.add(dVar2.i(this));
                }
            }
            if (dVar.h(getName(), i)) {
                int e2 = i + dVar.e(getName(), i);
                for (int i2 = 0; i2 < this.h.size(); i2++) {
                    c cVar = this.h.get(i2);
                    if (cVar instanceof glide.b_.a.s.e) {
                        ((glide.b_.a.s.e) cVar).c(dVar, e2, list, dVar2);
                    }
                }
            }
        }
    }

    @Override // glide.b_.a.q.b.e
    public void d(RectF rectF, Matrix matrix, boolean z) {
        this.f666c.set(matrix);
        glide.b_.a.q.c.o oVar = this.k;
        if (oVar != null) {
            this.f666c.preConcat(oVar.f());
        }
        this.f668e.set(0.0f, 0.0f, 0.0f, 0.0f);
        for (int size = this.h.size() - 1; size >= 0; size--) {
            c cVar = this.h.get(size);
            if (cVar instanceof e) {
                ((e) cVar).d(this.f668e, this.f666c, z);
                rectF.union(this.f668e);
            }
        }
    }

    @Override // glide.b_.a.q.b.e
    public void f(Canvas canvas, Matrix matrix, int i) {
        if (this.g) {
            return;
        }
        this.f666c.set(matrix);
        glide.b_.a.q.c.o oVar = this.k;
        if (oVar != null) {
            this.f666c.preConcat(oVar.f());
            i = (int) (((((this.k.h() == null ? 100 : this.k.h().h().intValue()) / 100.0f) * i) / 255.0f) * 255.0f);
        }
        boolean z = this.i.F() && k() && i != 255;
        if (z) {
            this.b.set(0.0f, 0.0f, 0.0f, 0.0f);
            d(this.b, this.f666c, true);
            this.a.setAlpha(i);
            glide.b_.a.v.h.m(canvas, this.b, this.a);
        }
        if (z) {
            i = 255;
        }
        for (int size = this.h.size() - 1; size >= 0; size--) {
            c cVar = this.h.get(size);
            if (cVar instanceof e) {
                ((e) cVar).f(canvas, this.f666c, i);
            }
        }
        if (z) {
            canvas.restore();
        }
    }

    @Override // glide.b_.a.s.e
    public <T> void g(T t, @Nullable glide.b_.a.w.c<T> cVar) {
        glide.b_.a.q.c.o oVar = this.k;
        if (oVar != null) {
            oVar.c(t, cVar);
        }
    }

    @Override // glide.b_.a.q.b.c
    public String getName() {
        return this.f669f;
    }

    @Override // glide.b_.a.q.b.m
    public Path getPath() {
        this.f666c.reset();
        glide.b_.a.q.c.o oVar = this.k;
        if (oVar != null) {
            this.f666c.set(oVar.f());
        }
        this.f667d.reset();
        if (this.g) {
            return this.f667d;
        }
        for (int size = this.h.size() - 1; size >= 0; size--) {
            c cVar = this.h.get(size);
            if (cVar instanceof m) {
                this.f667d.addPath(((m) cVar).getPath(), this.f666c);
            }
        }
        return this.f667d;
    }

    public List<m> i() {
        if (this.j == null) {
            this.j = new ArrayList();
            for (int i = 0; i < this.h.size(); i++) {
                c cVar = this.h.get(i);
                if (cVar instanceof m) {
                    this.j.add((m) cVar);
                }
            }
        }
        return this.j;
    }

    public Matrix j() {
        glide.b_.a.q.c.o oVar = this.k;
        if (oVar != null) {
            return oVar.f();
        }
        this.f666c.reset();
        return this.f666c;
    }

    public final boolean k() {
        int i = 0;
        for (int i2 = 0; i2 < this.h.size(); i2++) {
            if ((this.h.get(i2) instanceof e) && (i = i + 1) >= 2) {
                return true;
            }
        }
        return false;
    }

    public d(glide.b_.a.f fVar, glide.b_.a.s.k.a aVar, String str, boolean z, List<c> list, @Nullable glide.b_.a.s.i.l lVar) {
        this.a = new glide.b_.a.q.a();
        this.b = new RectF();
        this.f666c = new Matrix();
        this.f667d = new Path();
        this.f668e = new RectF();
        this.f669f = str;
        this.i = fVar;
        this.g = z;
        this.h = list;
        if (lVar != null) {
            glide.b_.a.q.c.o b = lVar.b();
            this.k = b;
            b.a(aVar);
            this.k.b(this);
        }
        ArrayList arrayList = new ArrayList();
        for (int size = list.size() - 1; size >= 0; size--) {
            c cVar = list.get(size);
            if (cVar instanceof j) {
                arrayList.add((j) cVar);
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            ((j) arrayList.get(size2)).e(list.listIterator(list.size()));
        }
    }
}
