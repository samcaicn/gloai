package f.a.c;

import android.content.Context;
import com.LanSongSDK.box.LSOCopyNodeType;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class f4 implements Runnable {
    public /* synthetic */ m1 a;
    public /* synthetic */ LSOCopyNodeType b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ d0 f439c;

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ n1 f440d;

    public f4(n1 n1Var, m1 m1Var, LSOCopyNodeType lSOCopyNodeType, d0 d0Var) {
        this.f440d = n1Var;
        this.a = m1Var;
        this.b = lSOCopyNodeType;
        this.f439c = d0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        int i;
        int i2;
        int i3;
        int i4;
        d4 d4Var;
        context = this.f440d.s;
        m1 m1Var = this.a;
        LSOCopyNodeType lSOCopyNodeType = this.b;
        i = this.f440d.q;
        i2 = this.f440d.r;
        i3 = this.f440d.l;
        i4 = this.f440d.m;
        n3 n3Var = new n3(context, m1Var, lSOCopyNodeType, i, i2, i3, i4);
        n3Var.w0(n1.D0(this.f440d));
        d4Var = this.f440d.u;
        d4Var.c(n3Var);
        d0 d0Var = this.f439c;
        if (d0Var != null) {
            d0Var.a(n3Var);
        }
    }
}
