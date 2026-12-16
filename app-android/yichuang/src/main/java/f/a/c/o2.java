package f.a.c;

import com.LanSongSDK.box.LSOScaleType;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class o2 implements Runnable {
    public /* synthetic */ c2 a;
    public /* synthetic */ r b;

    public o2(r rVar, c2 c2Var) {
        this.b = rVar;
        this.a = c2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        c2 c2Var;
        LSOScaleType lSOScaleType;
        p4 p4Var;
        c2 c2Var2 = this.a;
        i = this.b.f545f;
        i2 = this.b.g;
        i3 = this.b.f545f;
        i4 = this.b.g;
        c2Var2.c(i, i2, i3, i4);
        c2 c2Var3 = this.a;
        int i7 = c2Var3.i * c2Var3.h;
        i5 = this.b.f545f;
        i6 = this.b.g;
        if (i7 > i5 * i6) {
            c2Var = this.a;
            lSOScaleType = LSOScaleType.VIDEO_SCALE_TYPE;
        } else {
            c2Var = this.a;
            lSOScaleType = LSOScaleType.ORIGINAL;
        }
        c2Var.V(lSOScaleType);
        this.a.a();
        p4Var = this.b.j;
        p4Var.m().add(this.a);
    }
}
