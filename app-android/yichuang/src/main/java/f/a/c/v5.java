package f.a.c;

import android.content.Context;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class v5 implements Runnable {
    public /* synthetic */ d0 a;
    public /* synthetic */ n1 b;

    public v5(n1 n1Var, d0 d0Var) {
        this.b = n1Var;
        this.a = d0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        int i;
        int i2;
        int i3;
        int i4;
        x5 x5Var;
        d4 d4Var;
        context = this.b.s;
        i = this.b.q;
        i2 = this.b.r;
        i3 = this.b.l;
        i4 = this.b.m;
        m1 m1Var = new m1(context, i, i2, i3, i4);
        x5Var = this.b.i;
        m1Var.H0(x5Var);
        m1Var.w0(n1.D0(this.b));
        s.c("addForeGroundLayer...." + m1Var.J());
        d4Var = this.b.u;
        d4Var.c(m1Var);
        d0 d0Var = this.a;
        if (d0Var != null) {
            d0Var.a(m1Var);
        }
    }
}
