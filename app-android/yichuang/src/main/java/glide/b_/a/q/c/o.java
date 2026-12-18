package glide.b_.a.q.c;

import android.graphics.Matrix;
import android.graphics.PointF;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import glide.b_.a.q.c.a;
import java.util.Collections;

/* compiled from: TransformKeyframeAnimation.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class o {
    public final Matrix a = new Matrix();
    public final Matrix b;

    /* renamed from: c, reason: collision with root package name */
    public final Matrix f712c;

    /* renamed from: d, reason: collision with root package name */
    public final Matrix f713d;

    /* renamed from: e, reason: collision with root package name */
    public final float[] f714e;

    /* renamed from: f, reason: collision with root package name */
    @NonNull
    public a<PointF, PointF> f715f;

    @NonNull
    public a<?, PointF> g;

    @NonNull
    public a<glide.b_.a.w.d, glide.b_.a.w.d> h;

    @NonNull
    public a<Float, Float> i;

    @NonNull
    public a<Integer, Integer> j;

    @Nullable
    public c k;

    @Nullable
    public c l;

    @Nullable
    public a<?, Float> m;

    @Nullable
    public a<?, Float> n;

    public o(glide.b_.a.s.i.l lVar) {
        this.f715f = lVar.c() == null ? null : lVar.c().a();
        this.g = lVar.f() == null ? null : lVar.f().a();
        this.h = lVar.h() == null ? null : lVar.h().a();
        this.i = lVar.g() == null ? null : lVar.g().a();
        c cVar = lVar.i() == null ? null : (c) lVar.i().a();
        this.k = cVar;
        if (cVar != null) {
            this.b = new Matrix();
            this.f712c = new Matrix();
            this.f713d = new Matrix();
            this.f714e = new float[9];
        } else {
            this.b = null;
            this.f712c = null;
            this.f713d = null;
            this.f714e = null;
        }
        this.l = lVar.j() == null ? null : (c) lVar.j().a();
        if (lVar.e() != null) {
            this.j = lVar.e().a();
        }
        if (lVar.k() != null) {
            this.m = lVar.k().a();
        } else {
            this.m = null;
        }
        if (lVar.d() != null) {
            this.n = lVar.d().a();
        } else {
            this.n = null;
        }
    }

    public void a(glide.b_.a.s.k.a aVar) {
        aVar.h(this.j);
        aVar.h(this.m);
        aVar.h(this.n);
        aVar.h(this.f715f);
        aVar.h(this.g);
        aVar.h(this.h);
        aVar.h(this.i);
        aVar.h(this.k);
        aVar.h(this.l);
    }

    public void b(a.b bVar) {
        a<Integer, Integer> aVar = this.j;
        if (aVar != null) {
            aVar.a(bVar);
        }
        a<?, Float> aVar2 = this.m;
        if (aVar2 != null) {
            aVar2.a(bVar);
        }
        a<?, Float> aVar3 = this.n;
        if (aVar3 != null) {
            aVar3.a(bVar);
        }
        a<PointF, PointF> aVar4 = this.f715f;
        if (aVar4 != null) {
            aVar4.a(bVar);
        }
        a<?, PointF> aVar5 = this.g;
        if (aVar5 != null) {
            aVar5.a(bVar);
        }
        a<glide.b_.a.w.d, glide.b_.a.w.d> aVar6 = this.h;
        if (aVar6 != null) {
            aVar6.a(bVar);
        }
        a<Float, Float> aVar7 = this.i;
        if (aVar7 != null) {
            aVar7.a(bVar);
        }
        c cVar = this.k;
        if (cVar != null) {
            cVar.a(bVar);
        }
        c cVar2 = this.l;
        if (cVar2 != null) {
            cVar2.a(bVar);
        }
    }

    public <T> boolean c(T t, @Nullable glide.b_.a.w.c<T> cVar) {
        c cVar2;
        c cVar3;
        a<?, Float> aVar;
        a<?, Float> aVar2;
        if (t == glide.b_.a.k.f656e) {
            a<PointF, PointF> aVar3 = this.f715f;
            if (aVar3 == null) {
                this.f715f = new p(cVar, new PointF());
                return true;
            }
            aVar3.m(cVar);
            return true;
        }
        if (t == glide.b_.a.k.f657f) {
            a<?, PointF> aVar4 = this.g;
            if (aVar4 == null) {
                this.g = new p(cVar, new PointF());
                return true;
            }
            aVar4.m(cVar);
            return true;
        }
        if (t == glide.b_.a.k.k) {
            a<glide.b_.a.w.d, glide.b_.a.w.d> aVar5 = this.h;
            if (aVar5 == null) {
                this.h = new p(cVar, new glide.b_.a.w.d());
                return true;
            }
            aVar5.m(cVar);
            return true;
        }
        if (t == glide.b_.a.k.l) {
            a<Float, Float> aVar6 = this.i;
            if (aVar6 == null) {
                this.i = new p(cVar, Float.valueOf(0.0f));
                return true;
            }
            aVar6.m(cVar);
            return true;
        }
        if (t == glide.b_.a.k.f654c) {
            a<Integer, Integer> aVar7 = this.j;
            if (aVar7 == null) {
                this.j = new p(cVar, 100);
                return true;
            }
            aVar7.m(cVar);
            return true;
        }
        if (t == glide.b_.a.k.y && (aVar2 = this.m) != null) {
            if (aVar2 == null) {
                this.m = new p(cVar, 100);
                return true;
            }
            aVar2.m(cVar);
            return true;
        }
        if (t == glide.b_.a.k.z && (aVar = this.n) != null) {
            if (aVar == null) {
                this.n = new p(cVar, 100);
                return true;
            }
            aVar.m(cVar);
            return true;
        }
        if (t == glide.b_.a.k.m && (cVar3 = this.k) != null) {
            if (cVar3 == null) {
                this.k = new c(Collections.singletonList(new glide.b_.a.w.a(Float.valueOf(0.0f))));
            }
            this.k.m(cVar);
            return true;
        }
        if (t != glide.b_.a.k.n || (cVar2 = this.l) == null) {
            return false;
        }
        if (cVar2 == null) {
            this.l = new c(Collections.singletonList(new glide.b_.a.w.a(Float.valueOf(0.0f))));
        }
        this.l.m(cVar);
        return true;
    }

    public final void d() {
        for (int i = 0; i < 9; i++) {
            this.f714e[i] = 0.0f;
        }
    }

    @Nullable
    public a<?, Float> e() {
        return this.n;
    }

    public Matrix f() {
        float o;
        this.a.reset();
        a<?, PointF> aVar = this.g;
        if (aVar != null) {
            PointF h = aVar.h();
            float f2 = h.x;
            if (f2 != 0.0f || h.y != 0.0f) {
                this.a.preTranslate(f2, h.y);
            }
        }
        a<Float, Float> aVar2 = this.i;
        if (aVar2 != null) {
            if (aVar2 instanceof p) {
                o = aVar2.h().floatValue();
            } else {
                o = ((c) aVar2).o();
            }
            if (o != 0.0f) {
                this.a.preRotate(o);
            }
        }
        if (this.k != null) {
            float cos = this.l == null ? 0.0f : (float) Math.cos(Math.toRadians((-r0.o()) + 90.0f));
            float sin = this.l == null ? 1.0f : (float) Math.sin(Math.toRadians((-r4.o()) + 90.0f));
            float tan = (float) Math.tan(Math.toRadians(this.k.o()));
            d();
            float[] fArr = this.f714e;
            fArr[0] = cos;
            fArr[1] = sin;
            float f3 = -sin;
            fArr[3] = f3;
            fArr[4] = cos;
            fArr[8] = 1.0f;
            this.b.setValues(fArr);
            d();
            float[] fArr2 = this.f714e;
            fArr2[0] = 1.0f;
            fArr2[3] = tan;
            fArr2[4] = 1.0f;
            fArr2[8] = 1.0f;
            this.f712c.setValues(fArr2);
            d();
            float[] fArr3 = this.f714e;
            fArr3[0] = cos;
            fArr3[1] = f3;
            fArr3[3] = sin;
            fArr3[4] = cos;
            fArr3[8] = 1.0f;
            this.f713d.setValues(fArr3);
            this.f712c.preConcat(this.b);
            this.f713d.preConcat(this.f712c);
            this.a.preConcat(this.f713d);
        }
        a<glide.b_.a.w.d, glide.b_.a.w.d> aVar3 = this.h;
        if (aVar3 != null) {
            glide.b_.a.w.d h2 = aVar3.h();
            if (h2.b() != 1.0f || h2.c() != 1.0f) {
                this.a.preScale(h2.b(), h2.c());
            }
        }
        a<PointF, PointF> aVar4 = this.f715f;
        if (aVar4 != null) {
            PointF h3 = aVar4.h();
            float f4 = h3.x;
            if (f4 != 0.0f || h3.y != 0.0f) {
                this.a.preTranslate(-f4, -h3.y);
            }
        }
        return this.a;
    }

    public Matrix g(float f2) {
        a<?, PointF> aVar = this.g;
        PointF h = aVar == null ? null : aVar.h();
        a<glide.b_.a.w.d, glide.b_.a.w.d> aVar2 = this.h;
        glide.b_.a.w.d h2 = aVar2 == null ? null : aVar2.h();
        this.a.reset();
        if (h != null) {
            this.a.preTranslate(h.x * f2, h.y * f2);
        }
        if (h2 != null) {
            double d2 = f2;
            this.a.preScale((float) Math.pow(h2.b(), d2), (float) Math.pow(h2.c(), d2));
        }
        a<Float, Float> aVar3 = this.i;
        if (aVar3 != null) {
            float floatValue = aVar3.h().floatValue();
            a<PointF, PointF> aVar4 = this.f715f;
            PointF h3 = aVar4 != null ? aVar4.h() : null;
            this.a.preRotate(floatValue * f2, h3 == null ? 0.0f : h3.x, h3 != null ? h3.y : 0.0f);
        }
        return this.a;
    }

    @Nullable
    public a<?, Integer> h() {
        return this.j;
    }

    @Nullable
    public a<?, Float> i() {
        return this.m;
    }

    public void j(float f2) {
        a<Integer, Integer> aVar = this.j;
        if (aVar != null) {
            aVar.l(f2);
        }
        a<?, Float> aVar2 = this.m;
        if (aVar2 != null) {
            aVar2.l(f2);
        }
        a<?, Float> aVar3 = this.n;
        if (aVar3 != null) {
            aVar3.l(f2);
        }
        a<PointF, PointF> aVar4 = this.f715f;
        if (aVar4 != null) {
            aVar4.l(f2);
        }
        a<?, PointF> aVar5 = this.g;
        if (aVar5 != null) {
            aVar5.l(f2);
        }
        a<glide.b_.a.w.d, glide.b_.a.w.d> aVar6 = this.h;
        if (aVar6 != null) {
            aVar6.l(f2);
        }
        a<Float, Float> aVar7 = this.i;
        if (aVar7 != null) {
            aVar7.l(f2);
        }
        c cVar = this.k;
        if (cVar != null) {
            cVar.l(f2);
        }
        c cVar2 = this.l;
        if (cVar2 != null) {
            cVar2.l(f2);
        }
    }
}
