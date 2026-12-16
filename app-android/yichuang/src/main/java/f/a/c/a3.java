package f.a.c;

import android.content.Context;
import com.LanSongSDK.box.LSOScaleType;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class a3 implements Runnable {
    public /* synthetic */ e0 a;
    public /* synthetic */ r4 b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ float f398c;

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ boolean f399d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ String f400e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ r f401f;

    public a3(r rVar, e0 e0Var, r4 r4Var, float f2, boolean z, String str) {
        this.f401f = rVar;
        this.a = e0Var;
        this.b = r4Var;
        this.f398c = f2;
        this.f399d = z;
        this.f400e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        w1 w1Var;
        int i;
        int i2;
        int i3;
        int i4;
        long unused;
        this.f401f.n = this.a;
        context = this.f401f.h;
        r4 r4Var = this.b;
        w1Var = this.f401f.f542c;
        p1 p1Var = new p1(context, r4Var, null, w1Var, this.f398c);
        this.f401f.p = c5.r();
        i = this.f401f.f545f;
        i2 = this.f401f.g;
        i3 = this.f401f.f545f;
        i4 = this.f401f.g;
        p1Var.c(i, i2, i3, i4);
        p1Var.V(LSOScaleType.CROP_FILL_COMPOSITION);
        unused = this.f401f.v;
        p1Var.a();
        p1Var.N(this.f399d);
        if (!p1Var.Y()) {
            this.f401f.o = p1Var;
            return;
        }
        p1Var.y();
        this.f401f.L();
        s.d("not support current video.input is:" + this.f400e);
        e0 e0Var = this.a;
        if (e0Var != null) {
            e0Var.onError("not support current video.input is:" + this.f400e);
        }
    }
}
