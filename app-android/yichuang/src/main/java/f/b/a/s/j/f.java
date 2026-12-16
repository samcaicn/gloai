package f.b.a.s.j;

import android.graphics.PointF;
import f.b.a.q.b.o;
import f.b.a.s.i.m;

/* compiled from: RectangleShape.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class f implements b {
    public final String a;
    public final m<PointF, PointF> b;

    /* renamed from: c, reason: collision with root package name */
    public final f.b.a.s.i.f f747c;

    /* renamed from: d, reason: collision with root package name */
    public final f.b.a.s.i.b f748d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f749e;

    public f(String str, m<PointF, PointF> mVar, f.b.a.s.i.f fVar, f.b.a.s.i.b bVar, boolean z) {
        this.a = str;
        this.b = mVar;
        this.f747c = fVar;
        this.f748d = bVar;
        this.f749e = z;
    }

    @Override // f.b.a.s.j.b
    public f.b.a.q.b.c a(f.b.a.f fVar, f.b.a.s.k.a aVar) {
        return new o(fVar, aVar, this);
    }

    public f.b.a.s.i.b b() {
        return this.f748d;
    }

    public String c() {
        return this.a;
    }

    public m<PointF, PointF> d() {
        return this.b;
    }

    public f.b.a.s.i.f e() {
        return this.f747c;
    }

    public boolean f() {
        return this.f749e;
    }

    public String toString() {
        return "RectangleShape{position=" + this.b + ", size=" + this.f747c + '}';
    }
}
