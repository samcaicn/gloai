package f.a.c;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class c3 implements d {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ e0 b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ String f423c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f424d;

    public c3(r rVar, boolean z, e0 e0Var, String str) {
        this.f424d = rVar;
        this.a = z;
        this.b = e0Var;
        this.f423c = str;
    }

    @Override // f.a.c.d
    public final void a(a aVar, boolean z) {
        if (z) {
            this.f424d.n(new d3(this, aVar));
            return;
        }
        e0 e0Var = this.b;
        if (e0Var != null) {
            e0Var.onError("addBitmapLayer error. path " + this.f423c);
        }
        s.d("addBitmapLayer error. this path not support. path " + this.f423c);
    }
}
