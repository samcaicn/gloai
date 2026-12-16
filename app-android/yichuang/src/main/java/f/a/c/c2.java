package f.a.c;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.util.Log;
import android.view.Surface;
import com.LanSongSDK.box.LSOAIMattingType;
import com.LanSongSDK.box.Y;
import com.LanSongSDK.box.decoder.LSONativeShaderLib;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class c2 extends o {
    public Object h0;
    public volatile boolean i0;
    public final j1 j0;
    public int[] k0;
    public float[] l0;
    public int m0;
    public int n0;
    public p6 o0;
    public a5 p0;
    public k4 q0;
    public f0 r0;
    public i2 s0;
    public SurfaceTexture t0;
    public Surface u0;
    public boolean v0;
    public boolean w0;
    public boolean x0;
    public boolean y0;

    public c2(Context context, int i, int i2, f0 f0Var, i2 i2Var) {
        super(9, context);
        this.h0 = new Object();
        this.i0 = false;
        j1 j1Var = new j1(Y.a);
        this.j0 = j1Var;
        this.k0 = new int[1];
        this.o0 = null;
        this.p0 = null;
        this.q0 = null;
        this.v0 = false;
        this.w0 = false;
        this.x0 = false;
        this.y0 = false;
        LSOAIMattingType lSOAIMattingType = LSOAIMattingType.NONE;
        this.m0 = i;
        this.n0 = i2;
        this.r0 = f0Var;
        this.s0 = i2Var;
        super.e(null, i, i2, Long.MAX_VALUE);
        this.q0 = new k4(j1Var);
    }

    public static /* synthetic */ boolean a0(c2 c2Var) {
        c2Var.w0 = true;
        return true;
    }

    public static /* synthetic */ boolean d0(c2 c2Var) {
        c2Var.x0 = true;
        return true;
    }

    @Override // f.a.c.o
    public final boolean A() {
        return this.w0;
    }

    public final boolean Y() {
        synchronized (this.h0) {
            this.i0 = false;
            while (!this.i0) {
                try {
                    this.h0.wait(300L);
                } catch (InterruptedException unused) {
                }
            }
        }
        return this.i0;
    }

    @Override // f.a.c.o
    public final int a() {
        if (this.v0) {
            return 0;
        }
        this.v0 = true;
        super.a();
        this.p0 = new a5();
        this.l0 = new float[16];
        this.k0[0] = f.a.a.d.d();
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.k0[0]);
        this.t0 = surfaceTexture;
        surfaceTexture.setDefaultBufferSize(this.m0, this.n0);
        this.u0 = new Surface(this.t0);
        this.o0 = new p6(this.m0, this.n0);
        this.q0.a.b();
        this.q0.c(this.m0 / 2.0f, this.n0 / 2.0f);
        this.q0.a(this.m0, this.n0);
        try {
            f0 f0Var = this.r0;
            if (f0Var != null) {
                f0Var.b(this.t0, this.u0);
            }
        } catch (Exception e2) {
            s.d("outside code error. :" + Log.getStackTraceString(e2));
        }
        this.t0.setOnFrameAvailableListener(new d2(this));
        synchronized (this.h0) {
            this.i0 = true;
            this.h0.notify();
        }
        return 0;
    }

    @Override // f.a.c.o
    public final void l() {
        super.l();
        SurfaceTexture surfaceTexture = this.t0;
        if (surfaceTexture == null || !this.x0) {
            return;
        }
        this.x0 = false;
        surfaceTexture.updateTexImage();
        this.t0.getTransformMatrix(this.l0);
    }

    @Override // f.a.c.o
    public final void m() {
        if (this.H || !A()) {
            return;
        }
        this.H = true;
        SurfaceTexture surfaceTexture = this.t0;
        if (surfaceTexture != null && this.o0 != null) {
            surfaceTexture.updateTexImage();
            this.t0.getTransformMatrix(this.l0);
            LSONativeShaderLib.gxo2(this.m0, this.n0);
            p6 p6Var = this.o0;
            p6Var.f525e = 1.0f;
            p6Var.b();
            this.q0.b(this.p0, this.k0[0], this.l0);
            i1.w(0);
            b(this.o0.b[0]);
            s.c("draw one frame. name:" + q());
        }
        super.m();
    }

    @Override // f.a.c.o
    public final void y() {
        this.y0 = true;
        SurfaceTexture surfaceTexture = this.t0;
        if (surfaceTexture != null) {
            surfaceTexture.setOnFrameAvailableListener(null);
            this.t0.release();
            this.t0 = null;
        }
        super.y();
        try {
            f0 f0Var = this.r0;
            if (f0Var != null) {
                f0Var.c();
            }
        } catch (Exception e2) {
            s.d("extern code error." + e2.toString());
        }
        int[] iArr = this.k0;
        if (iArr[0] > 0) {
            i1.j(1, iArr);
            this.k0[0] = 0;
        }
        if (this.q0 != null) {
            this.q0 = null;
        }
        p6 p6Var = this.o0;
        if (p6Var != null) {
            p6Var.a();
            this.o0 = null;
        }
    }

    @Override // f.a.c.o
    public final void z() {
        if (A()) {
            super.z();
        } else {
            s.k("surfaceLayer surface not available....");
        }
    }
}
