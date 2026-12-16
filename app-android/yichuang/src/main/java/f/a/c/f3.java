package f.a.c;

import android.content.Context;
import com.LanSongSDK.box.LSOScaleType;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class f3 implements Runnable {
    public /* synthetic */ a a;
    public /* synthetic */ e3 b;

    public f3(e3 e3Var, a aVar) {
        this.b = e3Var;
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
        long unused;
        context = this.b.f434c.h;
        e eVar = new e(context, this.a);
        i = this.b.f434c.f545f;
        i2 = this.b.f434c.g;
        i3 = this.b.f434c.f545f;
        i4 = this.b.f434c.g;
        eVar.c(i, i2, i3, i4);
        unused = this.b.f434c.v;
        eVar.a();
        eVar.V(LSOScaleType.CROP_FILL_COMPOSITION);
        p4Var = this.b.f434c.j;
        p4Var.e(eVar);
        e0 e0Var = this.b.a;
        if (e0Var != null) {
            e0Var.a(eVar);
        }
    }
}
