package f.a.c;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.view.Surface;
import com.LanSongSDK.box.Y;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class f2 extends o implements SurfaceTexture.OnFrameAvailableListener {
    public final j1 h0;
    public int[] i0;
    public float[] j0;
    public int k0;
    public int l0;
    public p6 m0;
    public a5 n0;
    public MediaPlayer o0;
    public long p0;
    public k4 q0;
    public i2 r0;
    public SurfaceTexture s0;
    public o0 t0;
    public boolean u0;
    public int v0;
    public long w0;
    public long x0;
    public boolean y0;
    public AtomicBoolean z0;

    public f2(Context context, String str, MediaPlayer mediaPlayer, float f2) {
        super(15, context);
        j1 j1Var = new j1(Y.a);
        this.h0 = j1Var;
        this.i0 = new int[1];
        this.m0 = null;
        this.n0 = null;
        this.q0 = null;
        this.u0 = false;
        this.v0 = -1;
        this.x0 = 0L;
        this.y0 = false;
        this.z0 = new AtomicBoolean(false);
        this.o0 = mediaPlayer;
        Y(f2);
        this.k0 = mediaPlayer.getVideoWidth();
        this.l0 = mediaPlayer.getVideoHeight();
        long duration = mediaPlayer.getDuration() * 1000;
        this.p0 = duration;
        super.e(str, this.k0, this.l0, duration);
        this.q0 = new k4(j1Var);
    }

    @Override // f.a.c.o
    public final void H() {
        super.H();
        MediaPlayer mediaPlayer = this.o0;
        if (mediaPlayer != null) {
            mediaPlayer.pause();
        }
    }

    @Override // f.a.c.o
    public final void N(boolean z) {
        super.N(z);
        MediaPlayer mediaPlayer = this.o0;
        if (mediaPlayer != null) {
            mediaPlayer.setLooping(z);
        }
    }

    public final void Y(float f2) {
        MediaPlayer mediaPlayer = this.o0;
        if (mediaPlayer != null) {
            mediaPlayer.setVolume(f2, f2);
        }
    }

    @Override // f.a.c.o
    public final int a() {
        super.a();
        this.n0 = new a5();
        this.j0 = new float[16];
        this.i0[0] = f.a.a.d.d();
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.i0[0]);
        this.s0 = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(this);
        this.o0.setSurface(new Surface(this.s0));
        this.o0.setOnCompletionListener(new g2(this));
        this.m0 = new p6(this.j, this.k);
        this.q0.a.b();
        this.q0.a(this.j, this.k);
        this.q0.c(this.j / 2.0f, this.k / 2.0f);
        this.w0 = System.currentTimeMillis();
        this.o0.start();
        return 0;
    }

    @Override // f.a.c.o
    public final void k() {
        super.k();
        MediaPlayer mediaPlayer = this.o0;
        if (mediaPlayer != null) {
            mediaPlayer.start();
        }
    }

    @Override // f.a.c.o
    public final void l() {
        try {
            SurfaceTexture surfaceTexture = this.s0;
            if (surfaceTexture != null) {
                surfaceTexture.updateTexImage();
                this.s0.getTransformMatrix(this.j0);
            }
        } catch (Exception e2) {
            s.e(" video CamLayer update tex image error. ", e2);
        }
    }

    @Override // f.a.c.o
    public final void m() {
        if (this.H || !this.u0) {
            return;
        }
        try {
            this.H = true;
            l();
            if (this.o0 != null) {
                this.x0 = r0.getCurrentPosition() * 1000;
            }
            if (this.v0 == -1 || this.z0.get()) {
                this.m0.b();
                this.q0.b(this.n0, this.i0[0], this.j0);
                i1.w(0);
                this.v0 = this.m0.b[0];
            }
            b(this.v0);
        } catch (Exception e2) {
            s.e(" video CamLayer drawWithFbo fbo  error. ", e2);
        }
        super.m();
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.u0 = true;
        this.z0.set(true);
        i2 i2Var = this.r0;
        if (i2Var != null) {
            i2Var.b();
        }
        if (!this.y0) {
            this.y0 = true;
            s.f("MediaPlayer got first onFrameAvailable time: " + (System.currentTimeMillis() - this.w0));
        }
        o0 o0Var = this.t0;
        if (o0Var == null || this.o0 == null) {
            return;
        }
        try {
            long j = this.x0;
            int i = (int) ((((float) j) * 100.0f) / ((float) this.p0));
            if (i > 100) {
                i = 100;
            }
            o0Var.a(this, j, i);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // f.a.c.o
    public final void y() {
        super.y();
        this.s0.setOnFrameAvailableListener(null);
        SurfaceTexture surfaceTexture = this.s0;
        if (surfaceTexture != null) {
            surfaceTexture.release();
            this.s0 = null;
        }
        int[] iArr = this.i0;
        if (iArr[0] != -1) {
            a7.g(1, iArr);
            this.i0[0] = -1;
        }
        MediaPlayer mediaPlayer = this.o0;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            this.o0.release();
            this.o0 = null;
        }
        if (this.q0 != null) {
            this.q0 = null;
        }
        p6 p6Var = this.m0;
        if (p6Var != null) {
            p6Var.a();
            this.m0 = null;
        }
    }

    @Override // f.a.c.o
    public final void z() {
        if (this.u0) {
            super.z();
        }
    }
}
