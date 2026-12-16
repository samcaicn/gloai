package f.a.c;

import android.graphics.SurfaceTexture;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class d2 implements SurfaceTexture.OnFrameAvailableListener {
    public /* synthetic */ c2 a;

    public d2(c2 c2Var) {
        this.a = c2Var;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        boolean z;
        boolean z2;
        i2 i2Var;
        i2 i2Var2;
        f0 f0Var;
        f0 f0Var2;
        f0 f0Var3;
        f0 f0Var4;
        z = this.a.y0;
        if (z) {
            return;
        }
        z2 = this.a.w0;
        if (!z2) {
            c2.a0(this.a);
            try {
                f0Var3 = this.a.r0;
                if (f0Var3 != null) {
                    f0Var4 = this.a.r0;
                    f0Var4.e(this.a);
                }
            } catch (Exception e2) {
                s.d("外部代码错误,信息是:" + e2.toString());
            }
        }
        s.c("get OnFrameAvailableListener. name:" + this.a.q());
        try {
            f0Var = this.a.r0;
            if (f0Var != null) {
                f0Var2 = this.a.r0;
                f0Var2.a();
            }
        } catch (Exception e3) {
            s.d("外部代码错误,信息是:" + e3.toString());
        }
        i2Var = this.a.s0;
        if (i2Var != null) {
            i2Var2 = this.a.s0;
            i2Var2.b();
        }
        c2.d0(this.a);
    }
}
