package f.b.a.s.j;

import androidx.annotation.Nullable;
import f.b.a.q.b.p;
import f.b.a.s.i.l;

/* compiled from: Repeater.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class g implements b {
    public final String a;
    public final f.b.a.s.i.b b;

    /* renamed from: c, reason: collision with root package name */
    public final f.b.a.s.i.b f750c;

    /* renamed from: d, reason: collision with root package name */
    public final l f751d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f752e;

    public g(String str, f.b.a.s.i.b bVar, f.b.a.s.i.b bVar2, l lVar, boolean z) {
        this.a = str;
        this.b = bVar;
        this.f750c = bVar2;
        this.f751d = lVar;
        this.f752e = z;
    }

    @Override // f.b.a.s.j.b
    @Nullable
    public f.b.a.q.b.c a(f.b.a.f fVar, f.b.a.s.k.a aVar) {
        return new p(fVar, aVar, this);
    }

    public f.b.a.s.i.b b() {
        return this.b;
    }

    public String c() {
        return this.a;
    }

    public f.b.a.s.i.b d() {
        return this.f750c;
    }

    public l e() {
        return this.f751d;
    }

    public boolean f() {
        return this.f752e;
    }
}
