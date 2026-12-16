package f.b.a.q.b;

import android.graphics.Path;
import android.graphics.PointF;
import androidx.annotation.Nullable;
import com.airbnb.lottie.model.content.PolystarShape;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.faceunity.param.MakeupParamHelper;
import f.b.a.q.c.a;
import java.util.List;

/* compiled from: PolystarContent.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class n implements m, a.b, k {
    public final String b;

    /* renamed from: c, reason: collision with root package name */
    public final f.b.a.f f685c;

    /* renamed from: d, reason: collision with root package name */
    public final PolystarShape.Type f686d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f687e;

    /* renamed from: f, reason: collision with root package name */
    public final f.b.a.q.c.a<?, Float> f688f;
    public final f.b.a.q.c.a<?, PointF> g;
    public final f.b.a.q.c.a<?, Float> h;

    @Nullable
    public final f.b.a.q.c.a<?, Float> i;
    public final f.b.a.q.c.a<?, Float> j;

    @Nullable
    public final f.b.a.q.c.a<?, Float> k;
    public final f.b.a.q.c.a<?, Float> l;
    public boolean n;
    public final Path a = new Path();
    public b m = new b();

    /* compiled from: PolystarContent.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[PolystarShape.Type.values().length];
            a = iArr;
            try {
                iArr[PolystarShape.Type.STAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[PolystarShape.Type.POLYGON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public n(f.b.a.f fVar, f.b.a.s.k.a aVar, PolystarShape polystarShape) {
        this.f685c = fVar;
        this.b = polystarShape.d();
        PolystarShape.Type j = polystarShape.j();
        this.f686d = j;
        this.f687e = polystarShape.k();
        f.b.a.q.c.a<Float, Float> a2 = polystarShape.g().a();
        this.f688f = a2;
        f.b.a.q.c.a<?, PointF> a3 = polystarShape.h().a();
        this.g = a3;
        f.b.a.q.c.a<Float, Float> a4 = polystarShape.i().a();
        this.h = a4;
        f.b.a.q.c.a<Float, Float> a5 = polystarShape.e().a();
        this.j = a5;
        f.b.a.q.c.a<Float, Float> a6 = polystarShape.f().a();
        this.l = a6;
        PolystarShape.Type type = PolystarShape.Type.STAR;
        if (j == type) {
            this.i = polystarShape.b().a();
            this.k = polystarShape.c().a();
        } else {
            this.i = null;
            this.k = null;
        }
        aVar.h(a2);
        aVar.h(a3);
        aVar.h(a4);
        aVar.h(a5);
        aVar.h(a6);
        if (j == type) {
            aVar.h(this.i);
            aVar.h(this.k);
        }
        a2.a(this);
        a3.a(this);
        a4.a(this);
        a5.a(this);
        a6.a(this);
        if (j == type) {
            this.i.a(this);
            this.k.a(this);
        }
    }

    @Override // f.b.a.q.c.a.b
    public void a() {
        i();
    }

    @Override // f.b.a.q.b.c
    public void b(List<c> list, List<c> list2) {
        for (int i = 0; i < list.size(); i++) {
            c cVar = list.get(i);
            if (cVar instanceof s) {
                s sVar = (s) cVar;
                if (sVar.i() == ShapeTrimPath.Type.SIMULTANEOUSLY) {
                    this.m.a(sVar);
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
        double d2;
        double d3;
        double d4;
        int i;
        int floor = (int) Math.floor(this.f688f.h().floatValue());
        double radians = Math.toRadians((this.h == null ? MakeupParamHelper.MakeupParam.BROW_WARP_TYPE_WILLOW : r2.h().floatValue()) - 90.0d);
        double d5 = floor;
        float floatValue = this.l.h().floatValue() / 100.0f;
        float floatValue2 = this.j.h().floatValue();
        double d6 = floatValue2;
        float cos = (float) (Math.cos(radians) * d6);
        float sin = (float) (Math.sin(radians) * d6);
        this.a.moveTo(cos, sin);
        double d7 = (float) (6.283185307179586d / d5);
        double d8 = radians + d7;
        double ceil = Math.ceil(d5);
        int i2 = 0;
        while (i2 < ceil) {
            float cos2 = (float) (Math.cos(d8) * d6);
            double d9 = ceil;
            float sin2 = (float) (d6 * Math.sin(d8));
            if (floatValue != 0.0f) {
                d3 = d6;
                i = i2;
                d2 = d8;
                double atan2 = (float) (Math.atan2(sin, cos) - 1.5707963267948966d);
                float cos3 = (float) Math.cos(atan2);
                float sin3 = (float) Math.sin(atan2);
                d4 = d7;
                double atan22 = (float) (Math.atan2(sin2, cos2) - 1.5707963267948966d);
                float f2 = floatValue2 * floatValue * 0.25f;
                this.a.cubicTo(cos - (cos3 * f2), sin - (sin3 * f2), cos2 + (((float) Math.cos(atan22)) * f2), sin2 + (f2 * ((float) Math.sin(atan22))), cos2, sin2);
            } else {
                d2 = d8;
                d3 = d6;
                d4 = d7;
                i = i2;
                this.a.lineTo(cos2, sin2);
            }
            d8 = d2 + d4;
            i2 = i + 1;
            sin = sin2;
            cos = cos2;
            ceil = d9;
            d6 = d3;
            d7 = d4;
        }
        PointF h = this.g.h();
        this.a.offset(h.x, h.y);
        this.a.close();
    }

    @Override // f.b.a.s.e
    public <T> void g(T t, @Nullable f.b.a.w.c<T> cVar) {
        f.b.a.q.c.a<?, Float> aVar;
        f.b.a.q.c.a<?, Float> aVar2;
        if (t == f.b.a.k.s) {
            this.f688f.m(cVar);
            return;
        }
        if (t == f.b.a.k.t) {
            this.h.m(cVar);
            return;
        }
        if (t == f.b.a.k.j) {
            this.g.m(cVar);
            return;
        }
        if (t == f.b.a.k.u && (aVar2 = this.i) != null) {
            aVar2.m(cVar);
            return;
        }
        if (t == f.b.a.k.v) {
            this.j.m(cVar);
            return;
        }
        if (t == f.b.a.k.w && (aVar = this.k) != null) {
            aVar.m(cVar);
        } else if (t == f.b.a.k.x) {
            this.l.m(cVar);
        }
    }

    @Override // f.b.a.q.b.c
    public String getName() {
        return this.b;
    }

    @Override // f.b.a.q.b.m
    public Path getPath() {
        if (this.n) {
            return this.a;
        }
        this.a.reset();
        if (this.f687e) {
            this.n = true;
            return this.a;
        }
        int i = a.a[this.f686d.ordinal()];
        if (i == 1) {
            h();
        } else if (i == 2) {
            e();
        }
        this.a.close();
        this.m.b(this.a);
        this.n = true;
        return this.a;
    }

    public final void h() {
        double d2;
        int i;
        double d3;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        double d4;
        float f8;
        float f9;
        float f10;
        float floatValue = this.f688f.h().floatValue();
        double radians = Math.toRadians((this.h == null ? MakeupParamHelper.MakeupParam.BROW_WARP_TYPE_WILLOW : r2.h().floatValue()) - 90.0d);
        double d5 = floatValue;
        float f11 = (float) (6.283185307179586d / d5);
        float f12 = f11 / 2.0f;
        float f13 = floatValue - ((int) floatValue);
        int i2 = (f13 > 0.0f ? 1 : (f13 == 0.0f ? 0 : -1));
        if (i2 != 0) {
            radians += (1.0f - f13) * f12;
        }
        float floatValue2 = this.j.h().floatValue();
        float floatValue3 = this.i.h().floatValue();
        f.b.a.q.c.a<?, Float> aVar = this.k;
        float floatValue4 = aVar != null ? aVar.h().floatValue() / 100.0f : 0.0f;
        f.b.a.q.c.a<?, Float> aVar2 = this.l;
        float floatValue5 = aVar2 != null ? aVar2.h().floatValue() / 100.0f : 0.0f;
        if (i2 != 0) {
            f4 = ((floatValue2 - floatValue3) * f13) + floatValue3;
            i = i2;
            double d6 = f4;
            d2 = d5;
            f2 = (float) (d6 * Math.cos(radians));
            f3 = (float) (d6 * Math.sin(radians));
            this.a.moveTo(f2, f3);
            d3 = radians + ((f11 * f13) / 2.0f);
        } else {
            d2 = d5;
            i = i2;
            double d7 = floatValue2;
            float cos = (float) (Math.cos(radians) * d7);
            float sin = (float) (d7 * Math.sin(radians));
            this.a.moveTo(cos, sin);
            d3 = radians + f12;
            f2 = cos;
            f3 = sin;
            f4 = 0.0f;
        }
        double ceil = Math.ceil(d2) * 2.0d;
        int i3 = 0;
        boolean z = false;
        while (true) {
            double d8 = i3;
            if (d8 < ceil) {
                float f14 = z ? floatValue2 : floatValue3;
                if (f4 == 0.0f || d8 != ceil - 2.0d) {
                    f5 = f11;
                    f6 = f12;
                } else {
                    f5 = f11;
                    f6 = (f11 * f13) / 2.0f;
                }
                if (f4 == 0.0f || d8 != ceil - 1.0d) {
                    f7 = f12;
                    d4 = d8;
                    f8 = f14;
                } else {
                    f7 = f12;
                    d4 = d8;
                    f8 = f4;
                }
                double d9 = f8;
                double d10 = ceil;
                float cos2 = (float) (d9 * Math.cos(d3));
                float sin2 = (float) (d9 * Math.sin(d3));
                if (floatValue4 == 0.0f && floatValue5 == 0.0f) {
                    this.a.lineTo(cos2, sin2);
                    f9 = floatValue4;
                    f10 = f4;
                } else {
                    f9 = floatValue4;
                    f10 = f4;
                    double atan2 = (float) (Math.atan2(f3, f2) - 1.5707963267948966d);
                    float cos3 = (float) Math.cos(atan2);
                    float sin3 = (float) Math.sin(atan2);
                    double atan22 = (float) (Math.atan2(sin2, cos2) - 1.5707963267948966d);
                    float cos4 = (float) Math.cos(atan22);
                    float sin4 = (float) Math.sin(atan22);
                    float f15 = z ? f9 : floatValue5;
                    float f16 = z ? floatValue5 : f9;
                    float f17 = (z ? floatValue3 : floatValue2) * f15 * 0.47829f;
                    float f18 = cos3 * f17;
                    float f19 = f17 * sin3;
                    float f20 = (z ? floatValue2 : floatValue3) * f16 * 0.47829f;
                    float f21 = cos4 * f20;
                    float f22 = f20 * sin4;
                    if (i != 0) {
                        if (i3 == 0) {
                            f18 *= f13;
                            f19 *= f13;
                        } else if (d4 == d10 - 1.0d) {
                            f21 *= f13;
                            f22 *= f13;
                        }
                    }
                    this.a.cubicTo(f2 - f18, f3 - f19, cos2 + f21, sin2 + f22, cos2, sin2);
                }
                d3 += f6;
                z = !z;
                i3++;
                f2 = cos2;
                f3 = sin2;
                floatValue4 = f9;
                f4 = f10;
                f12 = f7;
                f11 = f5;
                ceil = d10;
            } else {
                PointF h = this.g.h();
                this.a.offset(h.x, h.y);
                this.a.close();
                return;
            }
        }
    }

    public final void i() {
        this.n = false;
        this.f685c.invalidateSelf();
    }
}
