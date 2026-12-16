package f.a.c;

import android.content.Context;
import com.LanSongSDK.box.LSOScaleType;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class w2 implements Runnable {
    public /* synthetic */ v2 a;

    public w2(v2 v2Var) {
        this.a = v2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        int i;
        int i2;
        int i3;
        int i4;
        w1 w1Var;
        int i5;
        int i6;
        p4 p4Var;
        context = this.a.f583d.h;
        v2 v2Var = this.a;
        f2 f2Var = new f2(context, v2Var.a, v2Var.b, 1.0f);
        i = this.a.f583d.f545f;
        i2 = this.a.f583d.g;
        i3 = this.a.f583d.f545f;
        i4 = this.a.f583d.g;
        f2Var.c(i, i2, i3, i4);
        f2Var.a();
        w1Var = this.a.f583d.f542c;
        f2Var.r0 = w1Var;
        int i7 = f2Var.i * f2Var.h;
        i5 = this.a.f583d.f545f;
        i6 = this.a.f583d.g;
        f2Var.V(i7 > i5 * i6 ? LSOScaleType.VIDEO_SCALE_TYPE : LSOScaleType.ORIGINAL);
        p4Var = this.a.f583d.j;
        p4Var.e(f2Var);
        e0 e0Var = this.a.f582c;
        if (e0Var != null) {
            e0Var.a(f2Var);
        }
    }
}
