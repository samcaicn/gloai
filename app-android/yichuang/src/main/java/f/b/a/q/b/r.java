package f.b.a.q.b;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import androidx.annotation.Nullable;
import com.airbnb.lottie.model.content.ShapeStroke;

/* compiled from: StrokeContent.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class r extends a {
    public final f.b.a.s.k.a o;
    public final String p;
    public final boolean q;
    public final f.b.a.q.c.a<Integer, Integer> r;

    @Nullable
    public f.b.a.q.c.a<ColorFilter, ColorFilter> s;

    public r(f.b.a.f fVar, f.b.a.s.k.a aVar, ShapeStroke shapeStroke) {
        super(fVar, aVar, shapeStroke.b().toPaintCap(), shapeStroke.e().toPaintJoin(), shapeStroke.g(), shapeStroke.i(), shapeStroke.j(), shapeStroke.f(), shapeStroke.d());
        this.o = aVar;
        this.p = shapeStroke.h();
        this.q = shapeStroke.k();
        f.b.a.q.c.a<Integer, Integer> a = shapeStroke.c().a();
        this.r = a;
        a.a(this);
        aVar.h(a);
    }

    @Override // f.b.a.q.b.a, f.b.a.q.b.e
    public void f(Canvas canvas, Matrix matrix, int i) {
        if (this.q) {
            return;
        }
        this.i.setColor(((f.b.a.q.c.b) this.r).o());
        f.b.a.q.c.a<ColorFilter, ColorFilter> aVar = this.s;
        if (aVar != null) {
            this.i.setColorFilter(aVar.h());
        }
        super.f(canvas, matrix, i);
    }

    @Override // f.b.a.q.b.a, f.b.a.s.e
    public <T> void g(T t, @Nullable f.b.a.w.c<T> cVar) {
        super.g(t, cVar);
        if (t == f.b.a.k.b) {
            this.r.m(cVar);
            return;
        }
        if (t == f.b.a.k.C) {
            if (cVar == null) {
                this.s = null;
                return;
            }
            f.b.a.q.c.p pVar = new f.b.a.q.c.p(cVar);
            this.s = pVar;
            pVar.a(this);
            this.o.h(this.r);
        }
    }

    @Override // f.b.a.q.b.c
    public String getName() {
        return this.p;
    }
}
