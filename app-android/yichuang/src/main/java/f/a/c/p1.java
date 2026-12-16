package f.a.c;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import android.view.Surface;
import com.LanSongSDK.box.LSOScaleType;
import com.LanSongSDK.box.Y;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class p1 extends o {
    public Object h0;
    public final j1 i0;
    public int[] j0;
    public float[] k0;
    public int l0;
    public int m0;
    public p6 n0;
    public a5 o0;
    public t4 p0;
    public long q0;
    public k4 r0;
    public boolean s0;
    public int t0;

    public p1(Context context, r4 r4Var, AudioAttributes audioAttributes, i2 i2Var, float f2) {
        super(10, context);
        this.h0 = new Object();
        j1 j1Var = new j1(Y.a);
        this.i0 = j1Var;
        this.j0 = new int[1];
        this.n0 = null;
        this.o0 = null;
        this.p0 = null;
        this.r0 = null;
        this.s0 = false;
        this.t0 = -1;
        this.p0 = new t4(this, r4Var.a, audioAttributes, i2Var, f2);
        int i = r4Var.f552e;
        int i2 = (i == 90 || i == 270) ? r4Var.f550c : r4Var.b;
        this.l0 = i2;
        int i3 = (i == 90 || i == 270) ? r4Var.b : r4Var.f550c;
        this.m0 = i3;
        long j = r4Var.f551d;
        this.q0 = j;
        super.e(r4Var.a, i2, i3, j);
        this.r0 = new k4(j1Var);
    }

    @Override // f.a.c.o
    public final void H() {
        super.H();
        t4 t4Var = this.p0;
        if (t4Var != null) {
            t4Var.pause();
        }
    }

    @Override // f.a.c.o
    public final void N(boolean z) {
        super.N(z);
        t4 t4Var = this.p0;
        if (t4Var != null) {
            t4Var.setLooping(z);
        }
    }

    public final MediaPlayer X() {
        t4 t4Var = this.p0;
        if (t4Var != null) {
            return t4Var.a;
        }
        return null;
    }

    public final boolean Y() {
        t4 t4Var = this.p0;
        return t4Var != null && t4Var.o;
    }

    public final boolean Z() {
        t4 t4Var = this.p0;
        return t4Var != null && t4Var.f570c.get();
    }

    @Override // f.a.c.o
    public final int a() {
        super.a();
        int i = 0;
        if (this.s0) {
            return 0;
        }
        if (this.p0.g()) {
            this.s0 = true;
            if (this.b == LSOScaleType.NONE) {
                V(LSOScaleType.CROP_FILL_COMPOSITION);
            }
            this.o0 = new a5();
            this.k0 = new float[16];
            this.j0[0] = f.a.a.d.d();
            t4 t4Var = this.p0;
            SurfaceTexture surfaceTexture = new SurfaceTexture(this.j0[0]);
            t4Var.f571d = surfaceTexture;
            surfaceTexture.setOnFrameAvailableListener(t4Var);
            synchronized (t4Var.b) {
                MediaPlayer mediaPlayer = t4Var.a;
                if (mediaPlayer != null) {
                    mediaPlayer.setSurface(new Surface(t4Var.f571d));
                }
            }
            t4Var.f573f.set(false);
            this.n0 = new p6(this.j, this.k);
            this.r0.a.b();
            this.r0.a(this.j, this.k);
            this.r0.c(this.j / 2.0f, this.k / 2.0f);
        } else {
            i = -1;
        }
        synchronized (this.h0) {
            this.h0.notify();
        }
        return i;
    }

    @Override // f.a.c.o
    public final void k() {
        super.k();
        t4 t4Var = this.p0;
        if (t4Var != null) {
            t4Var.start();
        }
    }

    @Override // f.a.c.o
    public final void l() {
        t4 t4Var = this.p0;
        if (t4Var != null) {
            t4Var.f(this.k0);
        }
    }

    @Override // f.a.c.o
    public final void m() {
        if (this.H) {
            return;
        }
        this.H = true;
        try {
            t4 t4Var = this.p0;
            if (t4Var != null) {
                t4Var.i();
                if (this.t0 == -1 || this.p0.s.get()) {
                    this.p0.s.set(false);
                    this.p0.f(this.k0);
                    this.n0.b();
                    this.r0.b(this.o0, this.j0[0], this.k0);
                    i1.w(0);
                    this.t0 = this.n0.b[0];
                }
            }
        } catch (Exception e2) {
            s.e("BgVideoCamLayer drawFBO error. ", e2);
        }
        b(this.t0);
        super.m();
    }

    @Override // f.a.c.o
    public final void y() {
        super.y();
        synchronized (this) {
            int[] iArr = this.j0;
            if (iArr[0] > 0) {
                a7.g(1, iArr);
                this.j0[0] = 0;
            }
            t4 t4Var = this.p0;
            if (t4Var != null) {
                t4Var.c();
                this.p0 = null;
            }
            if (this.r0 != null) {
                this.r0 = null;
            }
            p6 p6Var = this.n0;
            if (p6Var != null) {
                p6Var.a();
                this.n0 = null;
            }
        }
    }
}
