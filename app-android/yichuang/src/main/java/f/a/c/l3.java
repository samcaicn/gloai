package f.a.c;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class l3 implements d {
    public final /* synthetic */ e0 a;
    public final /* synthetic */ r b;

    public l3(r rVar, e0 e0Var) {
        this.b = rVar;
        this.a = e0Var;
    }

    @Override // f.a.c.d
    public final void a(a aVar, boolean z) {
        if (z) {
            this.b.n(new q1(this, aVar));
            return;
        }
        this.b.L();
        s.d("setBackGroundBitmap error bitmap is error. maybe is null or recycled or width x height<0");
        e0 e0Var = this.a;
        if (e0Var != null) {
            e0Var.onError("setBackGroundBitmap error.is bitmap is null or isRecycled...");
        }
    }
}
