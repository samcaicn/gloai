package f.a.c;

import android.content.Context;
import com.LanSongSDK.box.LSOGreenMattingType;
import com.LanSongSDK.box.LSOScaleType;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class t2 implements Runnable {
    public /* synthetic */ s2 a;

    public t2(s2 s2Var) {
        this.a = s2Var;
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
        w1 w1Var;
        p4 p4Var;
        context = this.a.f564d.h;
        s2 s2Var = this.a;
        f2 f2Var = new f2(context, s2Var.a, s2Var.b, 0.0f);
        i = this.a.f564d.f545f;
        i2 = this.a.f564d.g;
        i3 = this.a.f564d.f545f;
        i4 = this.a.f564d.g;
        f2Var.c(i, i2, i3, i4);
        f2Var.a();
        int i7 = f2Var.i * f2Var.h;
        i5 = this.a.f564d.f545f;
        i6 = this.a.f564d.g;
        f2Var.V(i7 > i5 * i6 ? LSOScaleType.VIDEO_SCALE_TYPE : LSOScaleType.ORIGINAL);
        f2Var.L(LSOGreenMattingType.GREEN_MATTING);
        f2Var.K(0);
        f2Var.O(0.0f);
        w1Var = this.a.f564d.f542c;
        f2Var.r0 = w1Var;
        f2Var.N(true);
        p4Var = this.a.f564d.j;
        p4Var.e(f2Var);
        e0 e0Var = this.a.f563c;
        if (e0Var != null) {
            e0Var.a(f2Var);
        }
    }
}
