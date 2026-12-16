package f.a.c;

import android.content.Context;
import com.LanSongSDK.box.LSOScaleType;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class r2 implements Runnable {
    public /* synthetic */ long a;
    public /* synthetic */ q2 b;

    public r2(q2 q2Var, long j) {
        this.b = q2Var;
        this.a = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        p4 p4Var;
        long unused;
        context = this.b.f530c.h;
        h1 h1Var = new h1(context, this.b.a, this.a);
        i = this.b.f530c.f545f;
        i2 = this.b.f530c.g;
        i3 = this.b.f530c.f545f;
        i4 = this.b.f530c.g;
        h1Var.c(i, i2, i3, i4);
        unused = this.b.f530c.v;
        h1Var.N(true);
        h1Var.a();
        int i7 = h1Var.i * h1Var.h;
        i5 = this.b.f530c.f545f;
        i6 = this.b.f530c.g;
        h1Var.V(i7 > i5 * i6 ? LSOScaleType.VIDEO_SCALE_TYPE : LSOScaleType.ORIGINAL);
        p4Var = this.b.f530c.j;
        p4Var.m().add(h1Var);
        this.b.b.a(h1Var);
    }
}
