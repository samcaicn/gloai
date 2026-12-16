package f.b.a.s.j;

import android.graphics.Path;
import com.airbnb.lottie.model.content.GradientType;

/* compiled from: GradientFill.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class d implements b {
    public final GradientType a;
    public final Path.FillType b;

    /* renamed from: c, reason: collision with root package name */
    public final f.b.a.s.i.c f739c;

    /* renamed from: d, reason: collision with root package name */
    public final f.b.a.s.i.d f740d;

    /* renamed from: e, reason: collision with root package name */
    public final f.b.a.s.i.f f741e;

    /* renamed from: f, reason: collision with root package name */
    public final f.b.a.s.i.f f742f;
    public final String g;
    public final boolean h;

    public d(String str, GradientType gradientType, Path.FillType fillType, f.b.a.s.i.c cVar, f.b.a.s.i.d dVar, f.b.a.s.i.f fVar, f.b.a.s.i.f fVar2, f.b.a.s.i.b bVar, f.b.a.s.i.b bVar2, boolean z) {
        this.a = gradientType;
        this.b = fillType;
        this.f739c = cVar;
        this.f740d = dVar;
        this.f741e = fVar;
        this.f742f = fVar2;
        this.g = str;
        this.h = z;
    }

    @Override // f.b.a.s.j.b
    public f.b.a.q.b.c a(f.b.a.f fVar, f.b.a.s.k.a aVar) {
        return new f.b.a.q.b.h(fVar, aVar, this);
    }

    public f.b.a.s.i.f b() {
        return this.f742f;
    }

    public Path.FillType c() {
        return this.b;
    }

    public f.b.a.s.i.c d() {
        return this.f739c;
    }

    public GradientType e() {
        return this.a;
    }

    public String f() {
        return this.g;
    }

    public f.b.a.s.i.d g() {
        return this.f740d;
    }

    public f.b.a.s.i.f h() {
        return this.f741e;
    }

    public boolean i() {
        return this.h;
    }
}
