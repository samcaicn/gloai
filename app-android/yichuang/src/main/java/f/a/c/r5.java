package f.a.c;

import android.content.Context;
import com.LanSongSDK.box.LSOScaleType;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class r5 implements Runnable {
    public /* synthetic */ a a;
    public /* synthetic */ q5 b;

    public r5(q5 q5Var, a aVar) {
        this.b = q5Var;
        this.a = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        int i;
        int i2;
        int i3;
        int i4;
        context = this.b.b.s;
        e eVar = new e(context, this.a);
        i = this.b.b.q;
        i2 = this.b.b.r;
        i3 = this.b.b.l;
        i4 = this.b.b.m;
        eVar.c(i, i2, i3, i4);
        eVar.a();
        eVar.P(n1.x0(this.b.b));
        s.c("setBackGroundBitmapPath...." + eVar.q());
        eVar.V(LSOScaleType.CROP_FILL_COMPOSITION);
        this.b.b.B(eVar);
        e0 e0Var = this.b.a;
        if (e0Var != null) {
            e0Var.a(eVar);
        }
    }
}
