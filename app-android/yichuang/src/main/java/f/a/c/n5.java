package f.a.c;

import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class n5 implements Runnable {
    public /* synthetic */ List a;
    public /* synthetic */ long b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ n1 f503c;

    public n5(n1 n1Var, List list, long j) {
        this.f503c = n1Var;
        this.a = list;
        this.b = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l4 l4Var;
        n1 n1Var;
        l4 l4Var2;
        l4Var = this.f503c.B;
        l4 l4Var3 = null;
        if (l4Var != null) {
            l4Var2 = this.f503c.B;
            l4Var2.f490e = true;
            l4Var2.d();
            if (!l4Var2.f489d.get()) {
                l4Var2.c();
            }
            this.f503c.B = null;
        }
        List list = this.a;
        if (list == null || list.size() <= 0) {
            n1Var = this.f503c;
        } else {
            n1Var = this.f503c;
            l4Var3 = new l4(this.a, this.b);
        }
        n1Var.B = l4Var3;
    }
}
