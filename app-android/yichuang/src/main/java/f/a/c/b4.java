package f.a.c;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class b4 implements Runnable {
    public /* synthetic */ a a;
    public /* synthetic */ boolean b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ y0 f409c;

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ m1 f410d;

    public b4(m1 m1Var, a aVar, boolean z, y0 y0Var) {
        this.f410d = m1Var;
        this.a = aVar;
        this.b = z;
        this.f409c = y0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r3 r3Var;
        d5 d5Var = new d5(this.a);
        d5Var.b = this.b;
        d5Var.f470c = this.f409c;
        r3Var = this.f410d.j;
        r3Var.a(d5Var);
    }
}
