package f.a.c;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class h3 implements Runnable {
    public /* synthetic */ o a;
    public /* synthetic */ v0 b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ r f460c;

    public h3(r rVar, o oVar, v0 v0Var) {
        this.f460c = rVar;
        this.a = oVar;
        this.b = v0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p4 p4Var;
        p4 p4Var2;
        p4Var = this.f460c.i;
        p4Var.l(this.a);
        p4Var2 = this.f460c.j;
        p4Var2.l(this.a);
        if (!this.a.B()) {
            this.a.y();
        }
        v0 v0Var = this.b;
        if (v0Var != null) {
            v0Var.onSuccess();
        }
    }
}
