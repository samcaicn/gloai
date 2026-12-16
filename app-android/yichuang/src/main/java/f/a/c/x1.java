package f.a.c;

import android.opengl.Matrix;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class x1 extends f.a.c.f6.b {
    public j1 a;
    public float[] b;

    /* renamed from: c, reason: collision with root package name */
    public float f593c;
    public float[] i;
    public boolean j;

    /* renamed from: d, reason: collision with root package name */
    public float f594d = 1.0f;

    /* renamed from: e, reason: collision with root package name */
    public float f595e = 0.0f;

    /* renamed from: f, reason: collision with root package name */
    public float f596f = 0.0f;
    public float g = -1.0f;
    public float h = -1.0f;
    public float[] k = new float[16];

    public x1(j1 j1Var) {
        this.a = j1Var;
        float[] fArr = new float[4];
        this.b = fArr;
        fArr[3] = 1.0f;
        this.i = new float[16];
        this.j = false;
    }

    @Override // f.a.c.f6.b
    public final void c() {
        super.c();
        this.b = null;
        this.i = null;
        j1 j1Var = this.a;
        if (j1Var != null) {
            j1Var.d();
            this.a = null;
        }
    }

    public final void d() {
        this.a.d();
    }

    public final void e(float f2, float f3) {
        synchronized (this) {
            this.f595e = f2;
            this.f596f = f3;
            this.j = false;
        }
    }

    public final void f(boolean z, boolean z2) {
        j1 j1Var = this.a;
        j1Var.b = d1.e(j1.c(j1Var.g, z, z2));
    }

    public final void g(float f2, float f3) {
        synchronized (this) {
            this.g = f2;
            this.h = f3;
            this.j = false;
        }
    }

    public final float[] h() {
        float[] fArr;
        synchronized (this) {
            if (!this.j) {
                float[] fArr2 = this.i;
                Matrix.setIdentityM(fArr2, 0);
                float f2 = this.g;
                if (f2 == -1.0f) {
                    f2 = 0.0f;
                }
                this.g = f2;
                float f3 = this.h;
                if (f3 == -1.0f) {
                    f3 = 0.0f;
                }
                this.h = f3;
                Matrix.translateM(fArr2, 0, f2, f3, 0.0f);
                float f4 = this.f593c;
                if (f4 != 0.0f) {
                    Matrix.rotateM(fArr2, 0, f4, 0.0f, 0.0f, this.f594d);
                }
                Matrix.scaleM(fArr2, 0, this.f595e, this.f596f, 1.0f);
                this.j = true;
            }
            fArr = this.i;
        }
        return fArr;
    }
}
