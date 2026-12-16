package f.a.c;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import com.LanSongSDK.box.Y;
import com.LanSongSDK.box.decoder.LSONativeShaderLib;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class z5 extends i4 {

    /* renamed from: d, reason: collision with root package name */
    public final j1 f628d;

    /* renamed from: e, reason: collision with root package name */
    public int[] f629e;

    /* renamed from: f, reason: collision with root package name */
    public float[] f630f;
    public int g;
    public int h;
    public p6 i;
    public a5 j;
    public k4 k;
    public z0 l;
    public u6 m;
    public SurfaceTexture n;
    public Surface o;
    public boolean p;
    public b6 q;
    public AtomicBoolean r;

    public z5(int i, int i2, z0 z0Var, u6 u6Var) {
        super("Surface_input_size_" + i + i2);
        j1 j1Var = new j1(Y.a);
        this.f628d = j1Var;
        this.f629e = new int[1];
        this.i = null;
        this.j = null;
        this.k = null;
        this.p = false;
        this.r = new AtomicBoolean(false);
        this.g = i;
        this.h = i2;
        this.l = z0Var;
        this.m = u6Var;
        this.k = new k4(j1Var);
    }

    @Override // f.a.c.i4
    public final b6 a() {
        int i;
        SurfaceTexture surfaceTexture = this.n;
        if (surfaceTexture == null || this.i == null) {
            i = -1;
        } else {
            surfaceTexture.updateTexImage();
            this.n.getTransformMatrix(this.f630f);
            LSONativeShaderLib.gxo2(this.g, this.h);
            p6 p6Var = this.i;
            p6Var.f525e = 1.0f;
            p6Var.b();
            this.k.b(this.j, this.f629e[0], this.f630f);
            i1.w(0);
            i = this.i.b[0];
        }
        if (this.q == null) {
            this.q = new b6(i, this.g, this.h);
        }
        b6 b6Var = this.q;
        b6Var.a = i;
        b6Var.f414e = this.b;
        return b6Var;
    }

    @Override // f.a.c.i4
    public final boolean b() {
        return this.r.get();
    }

    @Override // f.a.c.i4
    public final void c() {
        this.r.set(true);
        SurfaceTexture surfaceTexture = this.n;
        if (surfaceTexture != null) {
            surfaceTexture.setOnFrameAvailableListener(null);
            this.n.release();
            this.n = null;
        }
        try {
            z0 z0Var = this.l;
            if (z0Var != null) {
                z0Var.c();
            }
        } catch (Exception e2) {
            s.d("外部代码错误,信息是:" + e2.toString());
        }
        int[] iArr = this.f629e;
        if (iArr[0] > 0) {
            i1.j(1, iArr);
            this.f629e[0] = 0;
        }
        if (this.k != null) {
            this.k = null;
        }
        p6 p6Var = this.i;
        if (p6Var != null) {
            p6Var.a();
            this.i = null;
        }
    }

    public final void d() {
        this.j = new a5();
        this.f630f = new float[16];
        this.f629e[0] = f.a.a.d.d();
        this.n = new SurfaceTexture(this.f629e[0]);
        this.o = new Surface(this.n);
        this.i = new p6(this.g, this.h);
        this.k.a.b();
        this.k.c(this.g / 2.0f, this.h / 2.0f);
        this.k.a(this.g, this.h);
        this.n.setOnFrameAvailableListener(new a6(this));
    }
}
