package f.a.c;

import android.content.Context;
import com.LanSongSDK.box.LSODataFormatType;
import com.LanSongSDK.box.LSOScaleType;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class b3 implements Runnable {
    public /* synthetic */ int a;
    public /* synthetic */ int b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ int f406c;

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ e0 f407d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ r f408e;

    public b3(r rVar, int i, int i2, int i3, e0 e0Var) {
        this.f408e = rVar;
        this.a = i;
        this.b = i2;
        this.f406c = i3;
        this.f407d = e0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        int i;
        int i2;
        int i3;
        int i4;
        p4 p4Var;
        context = this.f408e.h;
        k2 k2Var = new k2(context, this.a, this.b, this.f406c, LSODataFormatType.YUV420P);
        i = this.f408e.f545f;
        i2 = this.f408e.g;
        i3 = this.f408e.f545f;
        i4 = this.f408e.g;
        k2Var.c(i, i2, i3, i4);
        k2Var.V(LSOScaleType.ORIGINAL);
        k2Var.a();
        p4Var = this.f408e.j;
        p4Var.e(k2Var);
        e0 e0Var = this.f407d;
        if (e0Var != null) {
            e0Var.a(k2Var);
        }
    }
}
