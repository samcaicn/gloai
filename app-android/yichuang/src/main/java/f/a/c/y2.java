package f.a.c;

import android.content.Context;
import com.LanSongSDK.box.LSODataFormatType;
import com.LanSongSDK.box.LSOScaleType;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class y2 implements Runnable {
    public /* synthetic */ int a;
    public /* synthetic */ int b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ int f605c;

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ e0 f606d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ r f607e;

    public y2(r rVar, int i, int i2, int i3, e0 e0Var) {
        this.f607e = rVar;
        this.a = i;
        this.b = i2;
        this.f605c = i3;
        this.f606d = e0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        int i;
        int i2;
        int i3;
        int i4;
        p4 p4Var;
        context = this.f607e.h;
        k2 k2Var = new k2(context, this.a, this.b, this.f605c, LSODataFormatType.NV21);
        i = this.f607e.f545f;
        i2 = this.f607e.g;
        i3 = this.f607e.f545f;
        i4 = this.f607e.g;
        k2Var.c(i, i2, i3, i4);
        k2Var.V(LSOScaleType.ORIGINAL);
        k2Var.a();
        p4Var = this.f607e.j;
        p4Var.e(k2Var);
        e0 e0Var = this.f606d;
        if (e0Var != null) {
            e0Var.a(k2Var);
        }
    }
}
