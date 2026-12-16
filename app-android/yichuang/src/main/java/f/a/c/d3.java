package f.a.c;

import android.content.Context;
import com.LanSongSDK.box.LSOGreenMattingType;
import com.LanSongSDK.box.LSOScaleType;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class d3 implements Runnable {
    public /* synthetic */ a a;
    public /* synthetic */ c3 b;

    public d3(c3 c3Var, a aVar) {
        this.b = c3Var;
        this.a = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        int i;
        int i2;
        int i3;
        int i4;
        p4 p4Var;
        int i5;
        int i6;
        context = this.b.f424d.h;
        e eVar = new e(context, this.a);
        i = this.b.f424d.f545f;
        i2 = this.b.f424d.g;
        i3 = this.b.f424d.f545f;
        i4 = this.b.f424d.g;
        eVar.c(i, i2, i3, i4);
        eVar.a();
        eVar.P(r.P(this.b.f424d));
        c3 c3Var = this.b;
        if (c3Var.a) {
            int i7 = eVar.i * eVar.h;
            i5 = c3Var.f424d.f545f;
            i6 = this.b.f424d.g;
            eVar.V(i7 > i5 * i6 ? LSOScaleType.VIDEO_SCALE_TYPE : LSOScaleType.ORIGINAL);
            eVar.L(LSOGreenMattingType.GREEN_MATTING);
            eVar.K(0);
            eVar.O(0.0f);
        } else {
            eVar.V(LSOScaleType.CROP_FILL_COMPOSITION);
        }
        p4Var = this.b.f424d.j;
        p4Var.e(eVar);
        e0 e0Var = this.b.b;
        if (e0Var != null) {
            e0Var.a(eVar);
        }
    }
}
