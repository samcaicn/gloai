package f.a.c;

import android.content.Context;
import android.media.AudioAttributes;
import com.LanSongSDK.box.LSOScaleType;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class u5 implements Runnable {
    public /* synthetic */ e0 a;
    public /* synthetic */ r4 b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ AudioAttributes f576c;

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ float f577d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ boolean f578e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ String f579f;
    public /* synthetic */ n1 g;

    public u5(n1 n1Var, e0 e0Var, r4 r4Var, AudioAttributes audioAttributes, float f2, boolean z, String str) {
        this.g = n1Var;
        this.a = e0Var;
        this.b = r4Var;
        this.f576c = audioAttributes;
        this.f577d = f2;
        this.f578e = z;
        this.f579f = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        x5 x5Var;
        int i;
        int i2;
        int i3;
        int i4;
        long unused;
        this.g.Q = this.a;
        context = this.g.s;
        r4 r4Var = this.b;
        AudioAttributes audioAttributes = this.f576c;
        x5Var = this.g.i;
        p1 p1Var = new p1(context, r4Var, audioAttributes, x5Var, this.f577d);
        this.g.J0 = c5.r();
        i = this.g.q;
        i2 = this.g.r;
        i3 = this.g.l;
        i4 = this.g.m;
        p1Var.c(i, i2, i3, i4);
        p1Var.N(this.f578e);
        p1Var.V(LSOScaleType.CROP_FILL_COMPOSITION);
        unused = this.g.X;
        p1Var.a();
        if (!p1Var.Y()) {
            this.g.I0 = p1Var;
            return;
        }
        p1Var.y();
        this.g.Z();
        s.d("not support current video.input is:" + this.f579f);
        e0 e0Var = this.a;
        if (e0Var != null) {
            e0Var.onError("not support current video.input is:" + this.f579f);
        }
    }
}
