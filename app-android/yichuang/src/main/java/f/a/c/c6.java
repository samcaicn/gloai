package f.a.c;

import android.graphics.SurfaceTexture;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import android.view.Surface;
import com.LanSongSDK.box.Y;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class c6 extends i4 {

    /* renamed from: d, reason: collision with root package name */
    public final j1 f425d;

    /* renamed from: e, reason: collision with root package name */
    public int[] f426e;

    /* renamed from: f, reason: collision with root package name */
    public float[] f427f;
    public p6 g;
    public a5 h;
    public v6 i;
    public k4 j;
    public boolean k;
    public int l;
    public int m;
    public boolean n;
    public b6 o;
    public int p;
    public AtomicBoolean q;

    public c6(m1 m1Var, String str, int i, int i2, float f2, AudioAttributes audioAttributes) {
        super(str);
        j1 j1Var = new j1(Y.a);
        this.f425d = j1Var;
        this.f426e = new int[1];
        this.g = null;
        this.h = null;
        this.i = null;
        this.j = null;
        this.k = false;
        this.n = false;
        this.o = null;
        this.p = -1;
        this.q = new AtomicBoolean(false);
        v6 v6Var = new v6(m1Var, str, audioAttributes);
        this.i = v6Var;
        v6Var.b(0.0f);
        this.l = i;
        this.m = i2;
        v6 v6Var2 = this.i;
        if (v6Var2 != null) {
            v6Var2.setLooping(true);
        }
        this.j = new k4(j1Var);
    }

    @Override // f.a.c.i4
    public final b6 a() {
        int i;
        v6 v6Var = this.i;
        if (v6Var == null || (i = v6Var.l) == 0) {
            return null;
        }
        if (this.o == null) {
            b6 b6Var = new b6(this.p, i, v6Var.m);
            this.o = b6Var;
            b6Var.f414e = this.b;
            b6Var.f413d = 0L;
        }
        synchronized (this) {
            if (!this.k) {
                this.i.start();
                this.k = true;
            }
            v6 v6Var2 = this.i;
            if (v6Var2 != null && this.g != null && this.j != null && v6Var2.b.get()) {
                if (this.p == -1 || this.i.s.get()) {
                    this.i.s.set(false);
                    v6 v6Var3 = this.i;
                    float[] fArr = this.f427f;
                    SurfaceTexture surfaceTexture = v6Var3.f587c;
                    if (surfaceTexture != null) {
                        surfaceTexture.updateTexImage();
                        v6Var3.f587c.getTransformMatrix(fArr);
                    }
                    synchronized (v6Var3.r) {
                        try {
                            if (v6Var3.a != null) {
                                v6Var3.f589e = r3.getCurrentPosition() * 1000;
                                if (!v6Var3.f588d) {
                                    v6Var3.a.pause();
                                }
                            }
                        } catch (Exception e2) {
                            s.e("onFrame Available error. ", e2);
                        }
                    }
                    this.g.b();
                    this.j.b(this.h, this.f426e[0], this.f427f);
                    i1.w(0);
                    this.p = this.g.b[0];
                }
                b6 b6Var2 = this.o;
                b6Var2.a = this.p;
                return b6Var2;
            }
            return this.o;
        }
    }

    @Override // f.a.c.i4
    public final boolean b() {
        return this.q.get();
    }

    @Override // f.a.c.i4
    public final void c() {
        this.q.set(true);
        synchronized (this) {
            int[] iArr = this.f426e;
            if (iArr[0] > 0) {
                a7.g(1, iArr);
                this.f426e[0] = 0;
            }
            v6 v6Var = this.i;
            if (v6Var != null) {
                v6Var.c();
                this.i = null;
            }
            if (this.j != null) {
                this.j = null;
            }
            p6 p6Var = this.g;
            if (p6Var != null) {
                p6Var.a();
                this.g = null;
            }
        }
    }

    public final int d() {
        if (this.n) {
            return 0;
        }
        this.n = true;
        this.h = new a5();
        this.f427f = new float[16];
        this.f426e[0] = f.a.a.d.d();
        v6 v6Var = this.i;
        int i = this.f426e[0];
        if (v6Var.f587c == null) {
            SurfaceTexture surfaceTexture = new SurfaceTexture(i);
            v6Var.f587c = surfaceTexture;
            surfaceTexture.setOnFrameAvailableListener(v6Var);
        }
        v6Var.k = System.currentTimeMillis();
        MediaPlayer mediaPlayer = v6Var.a;
        if (mediaPlayer != null) {
            mediaPlayer.setSurface(new Surface(v6Var.f587c));
            v6Var.a.setVolume(0.0f, 0.0f);
            v6Var.a.setOnPreparedListener(new w6(v6Var));
            v6Var.a.setOnCompletionListener(new x6(v6Var));
            v6Var.a.setOnErrorListener(new y6(v6Var));
            v6Var.a.prepareAsync();
        }
        this.g = new p6(this.l, this.m);
        this.j.a.b();
        this.j.a(this.l, this.m);
        this.j.c(this.l / 2.0f, this.m / 2.0f);
        return 0;
    }
}
