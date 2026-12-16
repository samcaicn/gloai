package f.a.c;

import android.media.AudioAttributes;
import android.util.Log;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class s3 implements Runnable {
    public final /* synthetic */ String a;
    public /* synthetic */ AudioAttributes b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y0 f565c;

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ boolean f566d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m1 f567e;

    public s3(m1 m1Var, String str, AudioAttributes audioAttributes, y0 y0Var, boolean z) {
        this.f567e = m1Var;
        this.a = str;
        this.b = audioAttributes;
        this.f565c = y0Var;
        this.f566d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            m1 m1Var = this.f567e;
            c6 c6Var = new c6(m1Var, this.a, m1Var.h, m1Var.i, 0.0f, this.b);
            c6Var.b = this.f566d;
            c6Var.f470c = this.f565c;
            t3 t3Var = new t3(this);
            v6 v6Var = c6Var.i;
            if (v6Var != null) {
                v6Var.n = t3Var;
            }
            c6Var.d();
            v6 v6Var2 = c6Var.i;
            if (!(v6Var2 != null && v6Var2.o)) {
                this.f567e.Y = c6Var;
                return;
            }
            c6Var.c();
            y0 y0Var = this.f565c;
            if (y0Var != null) {
                y0Var.onError("not support current video.input is:" + this.a);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            y0 y0Var2 = this.f565c;
            if (y0Var2 != null) {
                y0Var2.onError("video Input catch error:" + Log.getStackTraceString(e2));
            }
        }
    }
}
