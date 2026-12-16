package f.a.c;

import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class d5 extends i4 {

    /* renamed from: d, reason: collision with root package name */
    public int f428d;

    /* renamed from: e, reason: collision with root package name */
    public a f429e;

    /* renamed from: f, reason: collision with root package name */
    public b6 f430f;
    public AtomicBoolean g;

    public d5(a aVar) {
        super(aVar.f396f);
        this.f428d = -1;
        this.g = new AtomicBoolean(false);
        this.f429e = aVar;
    }

    @Override // f.a.c.i4
    public final b6 a() {
        if (this.f428d == -1) {
            int g = this.f429e.g();
            this.f428d = g;
            a aVar = this.f429e;
            this.f430f = new b6(g, aVar.f394d, aVar.f395e);
        }
        b6 b6Var = this.f430f;
        b6Var.a = this.f428d;
        b6Var.f414e = this.b;
        return b6Var;
    }

    @Override // f.a.c.i4
    public final boolean b() {
        return this.g.get();
    }

    @Override // f.a.c.i4
    public final void c() {
        this.g.set(true);
        a aVar = this.f429e;
        if (aVar != null) {
            aVar.c();
            this.f429e = null;
        }
    }
}
