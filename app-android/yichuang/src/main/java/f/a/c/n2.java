package f.a.c;

import android.content.Context;
import com.LanSongSDK.box.LSOScaleType;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class n2 implements Runnable {
    public /* synthetic */ int a;
    public /* synthetic */ int b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ f0 f501c;

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ r f502d;

    public n2(r rVar, int i, int i2, f0 f0Var) {
        this.f502d = rVar;
        this.a = i;
        this.b = i2;
        this.f501c = f0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        w1 w1Var;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        p4 p4Var;
        context = this.f502d.h;
        int i7 = this.a;
        int i8 = this.b;
        f0 f0Var = this.f501c;
        w1Var = this.f502d.f542c;
        c2 c2Var = new c2(context, i7, i8, f0Var, w1Var);
        i = this.f502d.f545f;
        i2 = this.f502d.g;
        i3 = this.f502d.f545f;
        i4 = this.f502d.g;
        c2Var.c(i, i2, i3, i4);
        int i9 = c2Var.i * c2Var.h;
        i5 = this.f502d.f545f;
        i6 = this.f502d.g;
        c2Var.V(i9 > i5 * i6 ? LSOScaleType.VIDEO_SCALE_TYPE : LSOScaleType.ORIGINAL);
        c2Var.a();
        p4Var = this.f502d.j;
        p4Var.m().add(c2Var);
    }
}
