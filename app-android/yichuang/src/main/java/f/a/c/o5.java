package f.a.c;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class o5 implements d {
    public final /* synthetic */ e0 a;
    public /* synthetic */ String b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ n1 f517c;

    public o5(n1 n1Var, e0 e0Var, String str) {
        this.f517c = n1Var;
        this.a = e0Var;
        this.b = str;
    }

    @Override // f.a.c.d
    public final void a(a aVar, boolean z) {
        if (z) {
            this.f517c.E(new p5(this, aVar));
            return;
        }
        this.f517c.Z();
        s.d("setBackGroundBitmapPath error.not support this path " + this.b);
        e0 e0Var = this.a;
        if (e0Var != null) {
            e0Var.onError("setBackGroundBitmapPath error. not support this path " + this.b);
        }
    }
}
