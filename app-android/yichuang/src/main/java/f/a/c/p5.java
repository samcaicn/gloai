package f.a.c;

import android.content.Context;
import com.LanSongSDK.box.LSOScaleType;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class p5 implements Runnable {
    public /* synthetic */ a a;
    public /* synthetic */ o5 b;

    public p5(o5 o5Var, a aVar) {
        this.b = o5Var;
        this.a = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        int i;
        int i2;
        int i3;
        int i4;
        context = this.b.f517c.s;
        e eVar = new e(context, this.a);
        i = this.b.f517c.q;
        i2 = this.b.f517c.r;
        i3 = this.b.f517c.l;
        i4 = this.b.f517c.m;
        eVar.c(i, i2, i3, i4);
        eVar.a();
        eVar.P(n1.x0(this.b.f517c));
        s.c("setBackGroundBitmapPath...." + eVar.q());
        eVar.V(LSOScaleType.CROP_FILL_COMPOSITION);
        this.b.f517c.B(eVar);
        e0 e0Var = this.b.a;
        if (e0Var != null) {
            e0Var.a(eVar);
        }
    }
}
