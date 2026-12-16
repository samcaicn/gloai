package f.a.c;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class a4 implements Runnable {
    public /* synthetic */ long a;
    public /* synthetic */ z3 b;

    public a4(z3 z3Var, long j) {
        this.b = z3Var;
        this.a = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r3 r3Var;
        q3 q3Var = new q3(this.b.a, this.a);
        z3 z3Var = this.b;
        q3Var.f470c = z3Var.b;
        r3Var = z3Var.f623c.j;
        r3Var.a(q3Var);
    }
}
