package f.a.c;

import android.content.Context;
import com.LanSongSDK.box.LSODataFormatType;
import com.LanSongSDK.box.LSOScaleType;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class z2 implements Runnable {
    public /* synthetic */ int a;
    public /* synthetic */ int b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ int f620c;

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ e0 f621d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ r f622e;

    public z2(r rVar, int i, int i2, int i3, e0 e0Var) {
        this.f622e = rVar;
        this.a = i;
        this.b = i2;
        this.f620c = i3;
        this.f621d = e0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        int i;
        int i2;
        int i3;
        int i4;
        p4 p4Var;
        context = this.f622e.h;
        k2 k2Var = new k2(context, this.a, this.b, this.f620c, LSODataFormatType.NV12);
        i = this.f622e.f545f;
        i2 = this.f622e.g;
        i3 = this.f622e.f545f;
        i4 = this.f622e.g;
        k2Var.c(i, i2, i3, i4);
        k2Var.V(LSOScaleType.ORIGINAL);
        k2Var.a();
        p4Var = this.f622e.j;
        p4Var.e(k2Var);
        e0 e0Var = this.f621d;
        if (e0Var != null) {
            e0Var.a(k2Var);
        }
    }
}
