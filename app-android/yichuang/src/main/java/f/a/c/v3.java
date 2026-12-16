package f.a.c;

import android.util.Log;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class v3 implements Runnable {
    public /* synthetic */ int a;
    public /* synthetic */ int b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ z0 f584c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f585d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m1 f586e;

    public v3(m1 m1Var, int i, int i2, z0 z0Var, boolean z) {
        this.f586e = m1Var;
        this.a = i;
        this.b = i2;
        this.f584c = z0Var;
        this.f585d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r3 r3Var;
        z5 z5Var = new z5(this.a, this.b, this.f584c, new w3(this));
        z5Var.d();
        try {
            z0 z0Var = this.f584c;
            if (z0Var != null) {
                z0Var.b(z5Var.n, z5Var.o);
            }
        } catch (Exception e2) {
            s.d("outside code error. :" + Log.getStackTraceString(e2));
        }
        if (this.f585d) {
            r3Var = this.f586e.j;
            r3Var.a(z5Var);
        }
    }
}
