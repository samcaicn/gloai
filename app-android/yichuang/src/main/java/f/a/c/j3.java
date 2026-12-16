package f.a.c;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class j3 implements d {
    public final /* synthetic */ e0 a;
    public /* synthetic */ String b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ r f476c;

    public j3(r rVar, e0 e0Var, String str) {
        this.f476c = rVar;
        this.a = e0Var;
        this.b = str;
    }

    @Override // f.a.c.d
    public final void a(a aVar, boolean z) {
        if (z) {
            this.f476c.n(new k3(this, aVar));
            return;
        }
        this.f476c.L();
        s.d("setBackGroundBitmapPath error. this path not support. path " + this.b);
        e0 e0Var = this.a;
        if (e0Var != null) {
            e0Var.onError("setBackGroundBitmapPath error. path " + this.b);
        }
    }
}
