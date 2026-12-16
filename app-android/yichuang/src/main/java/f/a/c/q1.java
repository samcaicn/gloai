package f.a.c;

import android.content.Context;
import com.LanSongSDK.box.LSOScaleType;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class q1 implements Runnable {
    public /* synthetic */ a a;
    public /* synthetic */ l3 b;

    public q1(l3 l3Var, a aVar) {
        this.b = l3Var;
        this.a = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        int i;
        int i2;
        int i3;
        int i4;
        context = this.b.b.h;
        e eVar = new e(context, this.a);
        i = this.b.b.f545f;
        i2 = this.b.b.g;
        i3 = this.b.b.f545f;
        i4 = this.b.b.g;
        eVar.c(i, i2, i3, i4);
        eVar.a();
        eVar.P(r.P(this.b.b));
        eVar.V(LSOScaleType.CROP_FILL_COMPOSITION);
        this.b.b.i(eVar);
        e0 e0Var = this.b.a;
        if (e0Var != null) {
            e0Var.a(eVar);
        }
    }
}
