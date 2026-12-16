package f.a.c;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class q5 implements d {
    public final /* synthetic */ e0 a;
    public final /* synthetic */ n1 b;

    public q5(n1 n1Var, e0 e0Var) {
        this.b = n1Var;
        this.a = e0Var;
    }

    @Override // f.a.c.d
    public final void a(a aVar, boolean z) {
        if (z) {
            this.b.E(new r5(this, aVar));
            return;
        }
        this.b.Z();
        s.d("setBackGroundBitmap error.is adding");
        e0 e0Var = this.a;
        if (e0Var != null) {
            e0Var.onError("setBackGroundBitmap error.is bitmap is null or isRecycled...");
        }
    }
}
