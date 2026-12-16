package f.b.a.s.j;

import f.b.a.q.b.q;

/* compiled from: ShapePath.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class k implements b {
    public final String a;
    public final int b;

    /* renamed from: c, reason: collision with root package name */
    public final f.b.a.s.i.h f759c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f760d;

    public k(String str, int i, f.b.a.s.i.h hVar, boolean z) {
        this.a = str;
        this.b = i;
        this.f759c = hVar;
        this.f760d = z;
    }

    @Override // f.b.a.s.j.b
    public f.b.a.q.b.c a(f.b.a.f fVar, f.b.a.s.k.a aVar) {
        return new q(fVar, aVar, this);
    }

    public String b() {
        return this.a;
    }

    public f.b.a.s.i.h c() {
        return this.f759c;
    }

    public boolean d() {
        return this.f760d;
    }

    public String toString() {
        return "ShapePath{name=" + this.a + ", index=" + this.b + '}';
    }
}
