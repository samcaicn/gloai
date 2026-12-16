package f.a.c;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class j5 implements Runnable {
    public /* synthetic */ n1 a;

    public j5(n1 n1Var) {
        this.a = n1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i iVar;
        i iVar2;
        u0 u0Var;
        u0 u0Var2;
        iVar = this.a.C;
        if (iVar != null) {
            iVar2 = this.a.C;
            String a = iVar2.a();
            u0Var = this.a.g0;
            if (u0Var != null) {
                u0Var2 = this.a.g0;
                u0Var2.b(a);
            }
            this.a.C = null;
        }
    }
}
