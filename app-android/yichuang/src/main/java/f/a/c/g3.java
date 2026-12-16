package f.a.c;

import android.content.Context;
import com.LanSongSDK.box.LSOScaleType;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class g3 implements Runnable {
    public /* synthetic */ int a;
    public /* synthetic */ int b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ e0 f445c;

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ r f446d;

    public g3(r rVar, int i, int i2, e0 e0Var) {
        this.f446d = rVar;
        this.a = i;
        this.b = i2;
        this.f445c = e0Var;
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
        context = this.f446d.h;
        b2 b2Var = new b2(context, this.a, this.b);
        i = this.f446d.f545f;
        i2 = this.f446d.g;
        i3 = this.f446d.f545f;
        i4 = this.f446d.g;
        b2Var.c(i, i2, i3, i4);
        unused = this.f446d.v;
        b2Var.a();
        b2Var.V(LSOScaleType.CROP_FILL_COMPOSITION);
        p4Var = this.f446d.j;
        p4Var.e(b2Var);
        e0 e0Var = this.f445c;
        if (e0Var != null) {
            e0Var.a(b2Var);
        }
    }
}
