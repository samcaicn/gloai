package f.a.c;

import android.graphics.Bitmap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class e3 implements d {
    public final /* synthetic */ e0 a;
    public /* synthetic */ Bitmap b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ r f434c;

    public e3(r rVar, e0 e0Var, Bitmap bitmap) {
        this.f434c = rVar;
        this.a = e0Var;
        this.b = bitmap;
    }

    @Override // f.a.c.d
    public final void a(a aVar, boolean z) {
        if (z) {
            this.f434c.n(new f3(this, aVar));
            return;
        }
        e0 e0Var = this.a;
        if (e0Var != null) {
            e0Var.onError("add BitmapLayer from bmp error.bmp error. input is:" + this.b);
        }
    }
}
