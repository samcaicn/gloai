package f.a.c;

import android.content.Context;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class p2 implements Runnable {
    public /* synthetic */ o a;
    public /* synthetic */ boolean b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ e0 f518c;

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ r f519d;

    public p2(r rVar, o oVar, boolean z, e0 e0Var) {
        this.f519d = rVar;
        this.a = oVar;
        this.b = z;
        this.f518c = e0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        int i;
        int i2;
        int i3;
        int i4;
        p4 p4Var;
        context = this.f519d.h;
        b0 b0Var = new b0(context, this.a, this.b);
        i = this.f519d.f545f;
        i2 = this.f519d.g;
        i3 = this.f519d.f545f;
        i4 = this.f519d.g;
        b0Var.c(i, i2, i3, i4);
        b0Var.a();
        b0Var.W(this.a.w(), this.a.v());
        p4Var = this.f519d.j;
        p4Var.e(b0Var);
        e0 e0Var = this.f518c;
        if (e0Var != null) {
            e0Var.a(b0Var);
        }
    }
}
