package f.a.c;

import android.content.Context;
import com.LanSongSDK.box.LSOScaleType;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class k3 implements Runnable {
    public /* synthetic */ a a;
    public /* synthetic */ j3 b;

    public k3(j3 j3Var, a aVar) {
        this.b = j3Var;
        this.a = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        int i;
        int i2;
        int i3;
        int i4;
        context = this.b.f476c.h;
        e eVar = new e(context, this.a);
        i = this.b.f476c.f545f;
        i2 = this.b.f476c.g;
        i3 = this.b.f476c.f545f;
        i4 = this.b.f476c.g;
        eVar.c(i, i2, i3, i4);
        eVar.a();
        eVar.P(r.P(this.b.f476c));
        eVar.V(LSOScaleType.CROP_FILL_COMPOSITION);
        this.b.f476c.i(eVar);
        e0 e0Var = this.b.a;
        if (e0Var != null) {
            e0Var.a(eVar);
        }
    }
}
