package f.a.c;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class e4 implements Runnable {
    public /* synthetic */ n1 a;

    public e4(n1 n1Var) {
        this.a = n1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e5 e5Var;
        e5 e5Var2;
        e5Var = this.a.h;
        if (e5Var != null) {
            e5Var2 = this.a.h;
            if (!e5Var2.F) {
                e5Var2.m();
                e5Var2.F = true;
            }
            n1.H(this.a);
        }
    }
}
