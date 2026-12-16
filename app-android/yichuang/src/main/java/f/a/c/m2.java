package f.a.c;

import android.content.Context;
import com.LanSongSDK.box.LSOScaleType;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class m2 implements Runnable {
    public /* synthetic */ long a;
    public /* synthetic */ l1 b;

    public m2(l1 l1Var, long j) {
        this.b = l1Var;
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
        context = this.b.f487c.h;
        h1 h1Var = new h1(context, this.b.a, this.a);
        i = this.b.f487c.f545f;
        i2 = this.b.f487c.g;
        i3 = this.b.f487c.f545f;
        i4 = this.b.f487c.g;
        h1Var.c(i, i2, i3, i4);
        unused = this.b.f487c.v;
        h1Var.N(true);
        h1Var.a();
        h1Var.V(LSOScaleType.CROP_FILL_COMPOSITION);
        this.b.f487c.i(h1Var);
        e0 e0Var = this.b.b;
        if (e0Var != null) {
            e0Var.a(h1Var);
        }
    }
}
