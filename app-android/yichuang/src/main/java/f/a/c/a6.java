package f.a.c;

import android.graphics.SurfaceTexture;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class a6 implements SurfaceTexture.OnFrameAvailableListener {
    public /* synthetic */ z5 a;

    public a6(z5 z5Var) {
        this.a = z5Var;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        if (this.a.r.get()) {
            return;
        }
        z5 z5Var = this.a;
        if (!z5Var.p) {
            z5Var.p = true;
            u6 u6Var = z5Var.m;
            if (u6Var != null) {
                u6Var.a(z5Var);
            }
        }
        z5 z5Var2 = this.a;
        if (z5Var2.g * z5Var2.h > 8294400) {
            s.k("SurfaceTexture.OnFrameAvailableListener. surface size bigger than 3840x2160; original is :" + this.a.g + "x" + this.a.h);
        }
        try {
            z0 z0Var = this.a.l;
            if (z0Var != null) {
                z0Var.a();
            }
        } catch (Exception e2) {
            s.d("outside error, info:" + e2.toString());
        }
        u6 u6Var2 = this.a.m;
        if (u6Var2 != null) {
            u6Var2.a();
        }
    }
}
