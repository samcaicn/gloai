package f.a.c;

import android.graphics.PointF;
import android.opengl.GLES20;
import android.opengl.Matrix;
import com.LanSongSDK.box.Y;
import com.LanSongSDK.box.decoder.LSONativeShaderLib;
import java.nio.Buffer;
import java.nio.FloatBuffer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class w {
    public final j1 a;
    public x1 b;

    /* renamed from: c, reason: collision with root package name */
    public z4 f591c;

    /* renamed from: d, reason: collision with root package name */
    public float[] f592d;

    public w() {
        j1 j1Var = new j1(Y.a);
        this.a = j1Var;
        this.f592d = new float[16];
        this.b = new x1(j1Var);
    }

    public final void a(boolean z, boolean z2) {
        this.b.f(z, z2);
    }

    public void b(int i) {
        z4 z4Var = this.f591c;
        if (z4Var != null) {
            x1 x1Var = this.b;
            float[] fArr = this.f592d;
            if (i == -1) {
                s.d(" layer end fill drawOnGPU GPU is error texture id -1;");
                return;
            }
            Matrix.multiplyMM(x1Var.k, 0, fArr, 0, x1Var.h(), 0);
            float[] fArr2 = x1Var.k;
            j1 j1Var = x1Var.a;
            FloatBuffer floatBuffer = j1Var.a;
            int i2 = j1Var.f472c;
            int i3 = j1Var.f473d;
            int i4 = j1Var.f474e;
            float[] fArr3 = d1.a;
            FloatBuffer floatBuffer2 = j1Var.b;
            int i5 = j1Var.f475f;
            i1.d(z4Var.a);
            if (z4Var.h != -1) {
                synchronized (z4Var) {
                    i1.o(z4Var.h, z4Var.i);
                }
            }
            if (z4Var.j != -1) {
                synchronized (z4Var) {
                    i1.o(z4Var.j, z4Var.k);
                }
            }
            if (z4Var.l != -1) {
                synchronized (z4Var) {
                    i1.o(z4Var.l, z4Var.m);
                }
            }
            if (z4Var.n != -1) {
                synchronized (z4Var) {
                    i1.o(z4Var.n, z4Var.o);
                }
            }
            if (z4Var.p != -1 && z4Var.q != -1) {
                synchronized (z4Var) {
                    PointF pointF = z4Var.z;
                    i1.i(z4Var.p, new float[]{pointF.x, pointF.y});
                    i1.o(z4Var.q, z4Var.A);
                    i1.o(z4Var.r, z4Var.B);
                    i1.o(z4Var.s, z4Var.C);
                    i1.o(z4Var.t, z4Var.D);
                    i1.o(z4Var.u, z4Var.E);
                    i1.o(z4Var.v, z4Var.F);
                    i1.o(z4Var.w, 0.0f);
                    i1.o(z4Var.x, 0.0f);
                }
            }
            i1.n(33984);
            i1.p(3553, i);
            i1.y(z4Var.b, fArr2);
            i1.y(z4Var.f624c, fArr3);
            i1.D(z4Var.f625d);
            GLES20.glVertexAttribPointer(z4Var.f625d, i3, 5126, false, i4, (Buffer) floatBuffer);
            i1.D(z4Var.f626e);
            GLES20.glVertexAttribPointer(z4Var.f626e, 2, 5126, false, i5, (Buffer) floatBuffer2);
            LSONativeShaderLib.h(0, i2);
            i1.t(z4Var.f625d);
            i1.t(z4Var.f626e);
            i1.p(3553, 0);
            i1.d(0);
        }
    }

    public void c(int i, int i2) {
        if (i > 0 && i2 > 0) {
            float f2 = i;
            float f3 = i2;
            j4.a(this.f592d, f2, f3);
            this.b.g(f2 / 2.0f, f3 / 2.0f);
            this.b.e(f2, f3);
        }
        if (this.f591c == null) {
            z4 z4Var = new z4();
            this.f591c = z4Var;
            z4Var.a(i, i2);
        }
    }

    public void d() {
        z4 z4Var = this.f591c;
        if (z4Var != null) {
            int i = z4Var.a;
            if (i != -1) {
                LSONativeShaderLib.releaseProgramHandler(i);
                z4Var.a = -1;
            }
            this.f591c = null;
        }
        x1 x1Var = this.b;
        if (x1Var != null) {
            x1Var.c();
            this.b = null;
        }
    }

    public void e() {
        this.b.d();
    }

    public void f() {
        j1 j1Var = this.b.a;
        j1Var.b = d1.e(j1.c(j1Var.g, false, true));
    }

    public void g(int i, int i2) {
        x1 x1Var = this.b;
        if (x1Var != null) {
            x1Var.e(i, i2);
        }
    }
}
