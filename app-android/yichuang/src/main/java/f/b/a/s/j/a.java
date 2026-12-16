package f.b.a.s.j;

import android.graphics.PointF;
import f.b.a.s.i.m;

/* compiled from: CircleShape.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class a implements b {
    public final String a;
    public final m<PointF, PointF> b;

    /* renamed from: c, reason: collision with root package name */
    public final f.b.a.s.i.f f736c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f737d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f738e;

    public a(String str, m<PointF, PointF> mVar, f.b.a.s.i.f fVar, boolean z, boolean z2) {
        this.a = str;
        this.b = mVar;
        this.f736c = fVar;
        this.f737d = z;
        this.f738e = z2;
    }

    @Override // f.b.a.s.j.b
    public f.b.a.q.b.c a(f.b.a.f fVar, f.b.a.s.k.a aVar) {
        return new f.b.a.q.b.f(fVar, aVar, this);
    }

    public String b() {
        return this.a;
    }

    public m<PointF, PointF> c() {
        return this.b;
    }

    public f.b.a.s.i.f d() {
        return this.f736c;
    }

    public boolean e() {
        return this.f738e;
    }

    public boolean f() {
        return this.f737d;
    }
}
