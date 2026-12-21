package f.b_.a.s.k;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import androidx.annotation.FloatRange;
import androidx.annotation.Nullable;
import androidx.collection.LongSparseArray;
import com.airbnb.lottie.model.layer.Layer;
import f.b_.a.k;
import f.b_.a.q.c.p;
import f.b_.a.v.h;
import java.util.ArrayList;
import java.util.List;

/* compiled from: CompositionLayer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class b extends f.b_.a.s.k.a {
    public Paint A;

    @Nullable
    public f.b_.a.q.c.a<Float, Float> w;
    public final List<f.b_.a.s.k.a> x;
    public final RectF y;
    public final RectF z;

    /* compiled from: CompositionLayer.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Layer.MatteType.values().length];
            a = iArr;
            try {
                iArr[Layer.MatteType.ADD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[Layer.MatteType.INVERT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public b(f.b_.a.f fVar, Layer layer, List<Layer> list, f.b_.a.d dVar) {
        super(fVar, layer);
        int i;
        f.b_.a.s.k.a aVar;
        this.x = new ArrayList();
        this.y = new RectF();
        this.z = new RectF();
        this.A = new Paint();
        f.b_.a.s.i.b s = layer.s();
        if (s != null) {
            f.b_.a.q.c.a<Float, Float> a2 = s.a();
            this.w = a2;
            h(a2);
            this.w.a(this);
        } else {
            this.w = null;
        }
        LongSparseArray longSparseArray = new LongSparseArray(dVar.j().size());
        int size = list.size() - 1;
        f.b_.a.s.k.a aVar2 = null;
        while (true) {
            if (size < 0) {
                break;
            }
            Layer layer2 = list.get(size);
            f.b_.a.s.k.a t = f.b_.a.s.k.a.t(layer2, fVar, dVar);
            if (t != null) {
                longSparseArray.put(t.u().b(), t);
                if (aVar2 != null) {
                    aVar2.D(t);
                    aVar2 = null;
                } else {
                    this.x.add(0, t);
                    int i2 = a.a[layer2.f().ordinal()];
                    if (i2 == 1 || i2 == 2) {
                        aVar2 = t;
                    }
                }
            }
            size--;
        }
        for (i = 0; i < longSparseArray.size(); i++) {
            f.b_.a.s.k.a aVar3 = (f.b_.a.s.k.a) longSparseArray.get(longSparseArray.keyAt(i));
            if (aVar3 != null && (aVar = (f.b_.a.s.k.a) longSparseArray.get(aVar3.u().h())) != null) {
                aVar3.E(aVar);
            }
        }
    }

    @Override // f.b_.a.s.k.a
    public void C(f.b_.a.s.d dVar, int i, List<f.b_.a.s.d> list, f.b_.a.s.d dVar2) {
        for (int i2 = 0; i2 < this.x.size(); i2++) {
            this.x.get(i2).c(dVar, i, list, dVar2);
        }
    }

    @Override // f.b_.a.s.k.a
    public void F(@FloatRange(from = 0.0d, to = 1.0d) float f2) {
        super.F(f2);
        if (this.w != null) {
            f2 = ((this.w.h().floatValue() * this.o.a().h()) - this.o.a().o()) / (this.n.m().e() + 0.01f);
        }
        if (this.o.t() != 0.0f) {
            f2 /= this.o.t();
        }
        if (this.w == null) {
            f2 -= this.o.p();
        }
        for (int size = this.x.size() - 1; size >= 0; size--) {
            this.x.get(size).F(f2);
        }
    }

    @Override // f.b_.a.s.k.a, f.b_.a.q.b.e
    public void d(RectF rectF, Matrix matrix, boolean z) {
        super.d(rectF, matrix, z);
        for (int size = this.x.size() - 1; size >= 0; size--) {
            this.y.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.x.get(size).d(this.y, this.m, true);
            rectF.union(this.y);
        }
    }

    @Override // f.b_.a.s.k.a, f.b_.a.s.e
    public <T> void g(T t, @Nullable f.b_.a.w.c<T> cVar) {
        super.g(t, cVar);
        if (t == k.A) {
            if (cVar == null) {
                this.w = null;
                return;
            }
            p pVar = new p(cVar);
            this.w = pVar;
            h(pVar);
        }
    }

    @Override // f.b_.a.s.k.a
    public void s(Canvas canvas, Matrix matrix, int i) {
        f.b_.a.c.a("CompositionLayer#draw");
        this.z.set(0.0f, 0.0f, this.o.j(), this.o.i());
        matrix.mapRect(this.z);
        boolean z = this.n.F() && this.x.size() > 1 && i != 255;
        if (z) {
            this.A.setAlpha(i);
            h.m(canvas, this.z, this.A);
        } else {
            canvas.save();
        }
        if (z) {
            i = 255;
        }
        for (int size = this.x.size() - 1; size >= 0; size--) {
            if (!this.z.isEmpty() ? canvas.clipRect(this.z) : true) {
                this.x.get(size).f(canvas, matrix, i);
            }
        }
        canvas.restore();
        f.b_.a.c.b("CompositionLayer#draw");
    }
}
