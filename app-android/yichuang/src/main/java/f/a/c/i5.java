package f.a.c;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class i5 implements Runnable {
    public /* synthetic */ boolean a;
    public /* synthetic */ u0 b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ n1 f471c;

    public i5(n1 n1Var, boolean z, u0 u0Var) {
        this.f471c = n1Var;
        this.a = z;
        this.b = u0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        n1 n1Var = this.f471c;
        i = n1Var.q;
        i2 = this.f471c.r;
        n1Var.C = new i(i, i2, !this.a);
        this.f471c.g0 = this.b;
    }
}
