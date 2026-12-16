package f.a.c;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class g4 implements Runnable {
    public /* synthetic */ m1 a;
    public /* synthetic */ v0 b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ n1 f447c;

    public g4(n1 n1Var, m1 m1Var, v0 v0Var) {
        this.f447c = n1Var;
        this.a = m1Var;
        this.b = v0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d4 d4Var;
        d4 d4Var2;
        d4Var = this.f447c.u;
        if (d4Var.i().contains(this.a)) {
            d4Var2 = this.f447c.u;
            d4Var2.f(this.a);
        }
        if (!this.a.d0()) {
            this.a.r();
        }
        v0 v0Var = this.b;
        if (v0Var != null) {
            v0Var.onSuccess();
        }
    }
}
