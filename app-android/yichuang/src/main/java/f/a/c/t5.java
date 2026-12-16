package f.a.c;

import android.content.Context;
import com.LanSongSDK.box.LSOScaleType;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class t5 implements Runnable {
    public /* synthetic */ long a;
    public /* synthetic */ s5 b;

    public t5(s5 s5Var, long j) {
        this.b = s5Var;
        this.a = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        int i;
        int i2;
        int i3;
        int i4;
        long unused;
        context = this.b.f568c.s;
        h1 h1Var = new h1(context, this.b.a, this.a);
        i = this.b.f568c.q;
        i2 = this.b.f568c.r;
        i3 = this.b.f568c.q;
        i4 = this.b.f568c.r;
        h1Var.c(i, i2, i3, i4);
        unused = this.b.f568c.X;
        h1Var.N(true);
        h1Var.a();
        h1Var.V(LSOScaleType.CROP_FILL_COMPOSITION);
        this.b.f568c.B(h1Var);
        e0 e0Var = this.b.b;
        if (e0Var != null) {
            e0Var.a(h1Var);
        }
    }
}
