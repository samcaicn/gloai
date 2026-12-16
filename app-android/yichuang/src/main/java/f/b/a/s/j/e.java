package f.b.a.s.j;

import androidx.annotation.Nullable;
import com.airbnb.lottie.model.content.GradientType;
import com.airbnb.lottie.model.content.ShapeStroke;
import java.util.List;

/* compiled from: GradientStroke.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class e implements b {
    public final String a;
    public final GradientType b;

    /* renamed from: c, reason: collision with root package name */
    public final f.b.a.s.i.c f743c;

    /* renamed from: d, reason: collision with root package name */
    public final f.b.a.s.i.d f744d;

    /* renamed from: e, reason: collision with root package name */
    public final f.b.a.s.i.f f745e;

    /* renamed from: f, reason: collision with root package name */
    public final f.b.a.s.i.f f746f;
    public final f.b.a.s.i.b g;
    public final ShapeStroke.LineCapType h;
    public final ShapeStroke.LineJoinType i;
    public final float j;
    public final List<f.b.a.s.i.b> k;

    @Nullable
    public final f.b.a.s.i.b l;
    public final boolean m;

    public e(String str, GradientType gradientType, f.b.a.s.i.c cVar, f.b.a.s.i.d dVar, f.b.a.s.i.f fVar, f.b.a.s.i.f fVar2, f.b.a.s.i.b bVar, ShapeStroke.LineCapType lineCapType, ShapeStroke.LineJoinType lineJoinType, float f2, List<f.b.a.s.i.b> list, @Nullable f.b.a.s.i.b bVar2, boolean z) {
        this.a = str;
        this.b = gradientType;
        this.f743c = cVar;
        this.f744d = dVar;
        this.f745e = fVar;
        this.f746f = fVar2;
        this.g = bVar;
        this.h = lineCapType;
        this.i = lineJoinType;
        this.j = f2;
        this.k = list;
        this.l = bVar2;
        this.m = z;
    }

    @Override // f.b.a.s.j.b
    public f.b.a.q.b.c a(f.b.a.f fVar, f.b.a.s.k.a aVar) {
        return new f.b.a.q.b.i(fVar, aVar, this);
    }

    public ShapeStroke.LineCapType b() {
        return this.h;
    }

    @Nullable
    public f.b.a.s.i.b c() {
        return this.l;
    }

    public f.b.a.s.i.f d() {
        return this.f746f;
    }

    public f.b.a.s.i.c e() {
        return this.f743c;
    }

    public GradientType f() {
        return this.b;
    }

    public ShapeStroke.LineJoinType g() {
        return this.i;
    }

    public List<f.b.a.s.i.b> h() {
        return this.k;
    }

    public float i() {
        return this.j;
    }

    public String j() {
        return this.a;
    }

    public f.b.a.s.i.d k() {
        return this.f744d;
    }

    public f.b.a.s.i.f l() {
        return this.f745e;
    }

    public f.b.a.s.i.b m() {
        return this.g;
    }

    public boolean n() {
        return this.m;
    }
}
