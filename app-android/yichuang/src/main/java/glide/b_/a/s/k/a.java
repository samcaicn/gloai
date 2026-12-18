package glide.b_.a.s.k;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.os.Build;
import androidx.annotation.CallSuper;
import androidx.annotation.FloatRange;
import androidx.annotation.Nullable;
import com.airbnb.lottie.model.content.Mask;
import com.airbnb.lottie.model.layer.Layer;
import glide.b_.a.q.c.a;
import glide.b_.a.q.c.o;
import glide.b_.a.s.j.h;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: BaseLayer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public abstract class a implements glide.b_.a.q.b.e, a.b, glide.b_.a.s.e {
    public final Path a = new Path();
    public final Matrix b = new Matrix();

    /* renamed from: c, reason: collision with root package name */
    public final Paint f761c = new glide.b_.a.q.a(1);

    /* renamed from: d, reason: collision with root package name */
    public final Paint f762d = new glide.b_.a.q.a(1, PorterDuff.Mode.DST_IN);

    /* renamed from: e, reason: collision with root package name */
    public final Paint f763e = new glide.b_.a.q.a(1, PorterDuff.Mode.DST_OUT);

    /* renamed from: f, reason: collision with root package name */
    public final Paint f764f;
    public final Paint g;
    public final RectF h;
    public final RectF i;
    public final RectF j;
    public final RectF k;
    public final String l;
    public final Matrix m;
    public final glide.b_.a.f n;
    public final Layer o;

    @Nullable
    public glide.b_.a.q.c.g p;

    @Nullable
    public a q;

    @Nullable
    public a r;
    public List<a> s;
    public final List<glide.b_.a.q.c.a<?, ?>> t;
    public final o u;
    public boolean v;

    /* compiled from: BaseLayer.java */
    /* renamed from: glide.b_.a.s.k.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class C0024a implements a.b {
        public final /* synthetic */ glide.b_.a.q.c.c a;

        public C0024a(glide.b_.a.q.c.c cVar) {
            this.a = cVar;
        }

        @Override // glide.b_.a.q.c.a.b
        public void a() {
            a.this.G(this.a.o() == 1.0f);
        }
    }

    /* compiled from: BaseLayer.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static /* synthetic */ class b {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[Mask.MaskMode.values().length];
            b = iArr;
            try {
                iArr[Mask.MaskMode.MASK_MODE_NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[Mask.MaskMode.MASK_MODE_SUBTRACT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[Mask.MaskMode.MASK_MODE_INTERSECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[Mask.MaskMode.MASK_MODE_ADD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[Layer.LayerType.values().length];
            a = iArr2;
            try {
                iArr2[Layer.LayerType.SHAPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[Layer.LayerType.PRE_COMP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[Layer.LayerType.SOLID.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[Layer.LayerType.IMAGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[Layer.LayerType.NULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[Layer.LayerType.TEXT.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[Layer.LayerType.UNKNOWN.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    public a(glide.b_.a.f fVar, Layer layer) {
        glide.b_.a.q.a aVar = new glide.b_.a.q.a(1);
        this.f764f = aVar;
        this.g = new glide.b_.a.q.a(PorterDuff.Mode.CLEAR);
        this.h = new RectF();
        this.i = new RectF();
        this.j = new RectF();
        this.k = new RectF();
        this.m = new Matrix();
        this.t = new ArrayList();
        this.v = true;
        this.n = fVar;
        this.o = layer;
        this.l = layer.g() + "#draw";
        if (layer.f() == Layer.MatteType.INVERT) {
            aVar.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        } else {
            aVar.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        }
        o b2 = layer.u().b();
        this.u = b2;
        b2.b(this);
        if (layer.e() != null && !layer.e().isEmpty()) {
            glide.b_.a.q.c.g gVar = new glide.b_.a.q.c.g(layer.e());
            this.p = gVar;
            Iterator<glide.b_.a.q.c.a<h, Path>> it = gVar.a().iterator();
            while (it.hasNext()) {
                it.next().a(this);
            }
            for (glide.b_.a.q.c.a<Integer, Integer> aVar2 : this.p.c()) {
                h(aVar2);
                aVar2.a(this);
            }
        }
        H();
    }

    @Nullable
    public static a t(Layer layer, glide.b_.a.f fVar, glide.b_.a.d dVar) {
        switch (b.a[layer.d().ordinal()]) {
            case 1:
                return new e(fVar, layer);
            case 2:
                return new glide.b_.a.s.k.b(fVar, layer, dVar.n(layer.k()), dVar);
            case 3:
                return new f(fVar, layer);
            case 4:
                return new c(fVar, layer);
            case 5:
                return new d(fVar, layer);
            case 6:
                return new g(fVar, layer);
            default:
                glide.b_.a.v.d.c("Unknown layer type " + layer.d());
                return null;
        }
    }

    public final void A(float f2) {
        this.n.m().m().a(this.o.g(), f2);
    }

    public void B(glide.b_.a.q.c.a<?, ?> aVar) {
        this.t.remove(aVar);
    }

    public void C(glide.b_.a.s.d dVar, int i, List<glide.b_.a.s.d> list, glide.b_.a.s.d dVar2) {
    }

    public void D(@Nullable a aVar) {
        this.q = aVar;
    }

    public void E(@Nullable a aVar) {
        this.r = aVar;
    }

    public void F(@FloatRange(from = 0.0d, to = 1.0d) float f2) {
        this.u.j(f2);
        if (this.p != null) {
            for (int i = 0; i < this.p.a().size(); i++) {
                this.p.a().get(i).l(f2);
            }
        }
        if (this.o.t() != 0.0f) {
            f2 /= this.o.t();
        }
        a aVar = this.q;
        if (aVar != null) {
            this.q.F(aVar.o.t() * f2);
        }
        for (int i2 = 0; i2 < this.t.size(); i2++) {
            this.t.get(i2).l(f2);
        }
    }

    public final void G(boolean z) {
        if (z != this.v) {
            this.v = z;
            z();
        }
    }

    public final void H() {
        if (!this.o.c().isEmpty()) {
            glide.b_.a.q.c.c cVar = new glide.b_.a.q.c.c(this.o.c());
            cVar.k();
            cVar.a(new C0024a(cVar));
            G(cVar.h().floatValue() == 1.0f);
            h(cVar);
            return;
        }
        G(true);
    }

    @Override // glide.b_.a.q.c.a.b
    public void a() {
        z();
    }

    @Override // glide.b_.a.q.b.c
    public void b(List<glide.b_.a.q.b.c> list, List<glide.b_.a.q.b.c> list2) {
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
                C(dVar, i + dVar.e(getName(), i), list, dVar2);
            }
        }
    }

    @Override // glide.b_.a.q.b.e
    @CallSuper
    public void d(RectF rectF, Matrix matrix, boolean z) {
        this.h.set(0.0f, 0.0f, 0.0f, 0.0f);
        q();
        this.m.set(matrix);
        if (z) {
            List<a> list = this.s;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.m.preConcat(this.s.get(size).u.f());
                }
            } else {
                a aVar = this.r;
                if (aVar != null) {
                    this.m.preConcat(aVar.u.f());
                }
            }
        }
        this.m.preConcat(this.u.f());
    }

    @Override // glide.b_.a.q.b.e
    public void f(Canvas canvas, Matrix matrix, int i) {
        glide.b_.a.c.a(this.l);
        if (this.v && !this.o.v()) {
            q();
            glide.b_.a.c.a("Layer#parentMatrix");
            this.b.reset();
            this.b.set(matrix);
            for (int size = this.s.size() - 1; size >= 0; size--) {
                this.b.preConcat(this.s.get(size).u.f());
            }
            glide.b_.a.c.b("Layer#parentMatrix");
            int intValue = (int) ((((i / 255.0f) * (this.u.h() == null ? 100 : this.u.h().h().intValue())) / 100.0f) * 255.0f);
            if (!w() && !v()) {
                this.b.preConcat(this.u.f());
                glide.b_.a.c.a("Layer#drawLayer");
                s(canvas, this.b, intValue);
                glide.b_.a.c.b("Layer#drawLayer");
                A(glide.b_.a.c.b(this.l));
                return;
            }
            glide.b_.a.c.a("Layer#computeBounds");
            d(this.h, this.b, false);
            y(this.h, matrix);
            this.b.preConcat(this.u.f());
            x(this.h, this.b);
            if (!this.h.intersect(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight())) {
                this.h.set(0.0f, 0.0f, 0.0f, 0.0f);
            }
            glide.b_.a.c.b("Layer#computeBounds");
            if (!this.h.isEmpty()) {
                glide.b_.a.c.a("Layer#saveLayer");
                glide.b_.a.v.h.m(canvas, this.h, this.f761c);
                glide.b_.a.c.b("Layer#saveLayer");
                r(canvas);
                glide.b_.a.c.a("Layer#drawLayer");
                s(canvas, this.b, intValue);
                glide.b_.a.c.b("Layer#drawLayer");
                if (v()) {
                    n(canvas, this.b);
                }
                if (w()) {
                    glide.b_.a.c.a("Layer#drawMatte");
                    glide.b_.a.c.a("Layer#saveLayer");
                    glide.b_.a.v.h.n(canvas, this.h, this.f764f, 19);
                    glide.b_.a.c.b("Layer#saveLayer");
                    r(canvas);
                    this.q.f(canvas, matrix, intValue);
                    glide.b_.a.c.a("Layer#restoreLayer");
                    canvas.restore();
                    glide.b_.a.c.b("Layer#restoreLayer");
                    glide.b_.a.c.b("Layer#drawMatte");
                }
                glide.b_.a.c.a("Layer#restoreLayer");
                canvas.restore();
                glide.b_.a.c.b("Layer#restoreLayer");
            }
            A(glide.b_.a.c.b(this.l));
            return;
        }
        glide.b_.a.c.b(this.l);
    }

    @Override // glide.b_.a.s.e
    @CallSuper
    public <T> void g(T t, @Nullable glide.b_.a.w.c<T> cVar) {
        this.u.c(t, cVar);
    }

    @Override // glide.b_.a.q.b.c
    public String getName() {
        return this.o.g();
    }

    public void h(@Nullable glide.b_.a.q.c.a<?, ?> aVar) {
        if (aVar == null) {
            return;
        }
        this.t.add(aVar);
    }

    public final void i(Canvas canvas, Matrix matrix, Mask mask, glide.b_.a.q.c.a<h, Path> aVar, glide.b_.a.q.c.a<Integer, Integer> aVar2) {
        this.a.set(aVar.h());
        this.a.transform(matrix);
        this.f761c.setAlpha((int) (aVar2.h().intValue() * 2.55f));
        canvas.drawPath(this.a, this.f761c);
    }

    public final void j(Canvas canvas, Matrix matrix, Mask mask, glide.b_.a.q.c.a<h, Path> aVar, glide.b_.a.q.c.a<Integer, Integer> aVar2) {
        glide.b_.a.v.h.m(canvas, this.h, this.f762d);
        this.a.set(aVar.h());
        this.a.transform(matrix);
        this.f761c.setAlpha((int) (aVar2.h().intValue() * 2.55f));
        canvas.drawPath(this.a, this.f761c);
        canvas.restore();
    }

    public final void k(Canvas canvas, Matrix matrix, Mask mask, glide.b_.a.q.c.a<h, Path> aVar, glide.b_.a.q.c.a<Integer, Integer> aVar2) {
        glide.b_.a.v.h.m(canvas, this.h, this.f761c);
        canvas.drawRect(this.h, this.f761c);
        this.a.set(aVar.h());
        this.a.transform(matrix);
        this.f761c.setAlpha((int) (aVar2.h().intValue() * 2.55f));
        canvas.drawPath(this.a, this.f763e);
        canvas.restore();
    }

    public final void l(Canvas canvas, Matrix matrix, Mask mask, glide.b_.a.q.c.a<h, Path> aVar, glide.b_.a.q.c.a<Integer, Integer> aVar2) {
        glide.b_.a.v.h.m(canvas, this.h, this.f762d);
        canvas.drawRect(this.h, this.f761c);
        this.f763e.setAlpha((int) (aVar2.h().intValue() * 2.55f));
        this.a.set(aVar.h());
        this.a.transform(matrix);
        canvas.drawPath(this.a, this.f763e);
        canvas.restore();
    }

    public final void m(Canvas canvas, Matrix matrix, Mask mask, glide.b_.a.q.c.a<h, Path> aVar, glide.b_.a.q.c.a<Integer, Integer> aVar2) {
        glide.b_.a.v.h.m(canvas, this.h, this.f763e);
        canvas.drawRect(this.h, this.f761c);
        this.f763e.setAlpha((int) (aVar2.h().intValue() * 2.55f));
        this.a.set(aVar.h());
        this.a.transform(matrix);
        canvas.drawPath(this.a, this.f763e);
        canvas.restore();
    }

    public final void n(Canvas canvas, Matrix matrix) {
        glide.b_.a.c.a("Layer#saveLayer");
        glide.b_.a.v.h.n(canvas, this.h, this.f762d, 19);
        if (Build.VERSION.SDK_INT < 28) {
            canvas.drawColor(0);
        }
        glide.b_.a.c.b("Layer#saveLayer");
        for (int i = 0; i < this.p.b().size(); i++) {
            Mask mask = this.p.b().get(i);
            glide.b_.a.q.c.a<h, Path> aVar = this.p.a().get(i);
            glide.b_.a.q.c.a<Integer, Integer> aVar2 = this.p.c().get(i);
            int i2 = b.b[mask.a().ordinal()];
            if (i2 != 1) {
                if (i2 == 2) {
                    if (i == 0) {
                        this.f761c.setColor(-16777216);
                        this.f761c.setAlpha(255);
                        canvas.drawRect(this.h, this.f761c);
                    }
                    if (mask.d()) {
                        m(canvas, matrix, mask, aVar, aVar2);
                    } else {
                        o(canvas, matrix, mask, aVar, aVar2);
                    }
                } else if (i2 != 3) {
                    if (i2 == 4) {
                        if (mask.d()) {
                            k(canvas, matrix, mask, aVar, aVar2);
                        } else {
                            i(canvas, matrix, mask, aVar, aVar2);
                        }
                    }
                } else if (mask.d()) {
                    l(canvas, matrix, mask, aVar, aVar2);
                } else {
                    j(canvas, matrix, mask, aVar, aVar2);
                }
            } else if (p()) {
                this.f761c.setAlpha(255);
                canvas.drawRect(this.h, this.f761c);
            }
        }
        glide.b_.a.c.a("Layer#restoreLayer");
        canvas.restore();
        glide.b_.a.c.b("Layer#restoreLayer");
    }

    public final void o(Canvas canvas, Matrix matrix, Mask mask, glide.b_.a.q.c.a<h, Path> aVar, glide.b_.a.q.c.a<Integer, Integer> aVar2) {
        this.a.set(aVar.h());
        this.a.transform(matrix);
        canvas.drawPath(this.a, this.f763e);
    }

    public final boolean p() {
        if (this.p.a().isEmpty()) {
            return false;
        }
        for (int i = 0; i < this.p.b().size(); i++) {
            if (this.p.b().get(i).a() != Mask.MaskMode.MASK_MODE_NONE) {
                return false;
            }
        }
        return true;
    }

    public final void q() {
        if (this.s != null) {
            return;
        }
        if (this.r == null) {
            this.s = Collections.emptyList();
            return;
        }
        this.s = new ArrayList();
        for (a aVar = this.r; aVar != null; aVar = aVar.r) {
            this.s.add(aVar);
        }
    }

    public final void r(Canvas canvas) {
        glide.b_.a.c.a("Layer#clearLayer");
        RectF rectF = this.h;
        canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.g);
        glide.b_.a.c.b("Layer#clearLayer");
    }

    public abstract void s(Canvas canvas, Matrix matrix, int i);

    public Layer u() {
        return this.o;
    }

    public boolean v() {
        glide.b_.a.q.c.g gVar = this.p;
        return (gVar == null || gVar.a().isEmpty()) ? false : true;
    }

    public boolean w() {
        return this.q != null;
    }

    public final void x(RectF rectF, Matrix matrix) {
        this.i.set(0.0f, 0.0f, 0.0f, 0.0f);
        if (v()) {
            int size = this.p.b().size();
            for (int i = 0; i < size; i++) {
                Mask mask = this.p.b().get(i);
                this.a.set(this.p.a().get(i).h());
                this.a.transform(matrix);
                int i2 = b.b[mask.a().ordinal()];
                if (i2 == 1 || i2 == 2) {
                    return;
                }
                if ((i2 == 3 || i2 == 4) && mask.d()) {
                    return;
                }
                this.a.computeBounds(this.k, false);
                if (i == 0) {
                    this.i.set(this.k);
                } else {
                    RectF rectF2 = this.i;
                    rectF2.set(Math.min(rectF2.left, this.k.left), Math.min(this.i.top, this.k.top), Math.max(this.i.right, this.k.right), Math.max(this.i.bottom, this.k.bottom));
                }
            }
            if (rectF.intersect(this.i)) {
                return;
            }
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    public final void y(RectF rectF, Matrix matrix) {
        if (w() && this.o.f() != Layer.MatteType.INVERT) {
            this.j.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.q.d(this.j, matrix, true);
            if (rectF.intersect(this.j)) {
                return;
            }
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    public final void z() {
        this.n.invalidateSelf();
    }
}
