package f.a.c;

import android.graphics.PointF;
import android.opengl.GLES20;
import com.LanSongSDK.box.decoder.LSONativeShaderLib;
import java.nio.Buffer;
import java.nio.FloatBuffer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class a5 {
    public int a;
    public int b;

    /* renamed from: c, reason: collision with root package name */
    public int f402c;

    /* renamed from: d, reason: collision with root package name */
    public int f403d;

    /* renamed from: e, reason: collision with root package name */
    public int f404e;

    /* renamed from: f, reason: collision with root package name */
    public int f405f;
    public int h;
    public int j;
    public int l;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public int t;
    public int u;
    public int v;
    public float g = 1.0f;
    public float i = 1.0f;
    public float k = 1.0f;
    public float m = 1.0f;
    public PointF w = new PointF(0.5f, 0.5f);
    public float x = 0.2f;
    public float y = 1.0f;
    public float z = 0.25f;
    public float A = 0.75f;
    public float B = 0.25f;
    public float C = 0.75f;

    public a5() {
        this.f405f = -1;
        this.h = -1;
        this.j = -1;
        this.l = -1;
        this.n = -1;
        this.o = -1;
        this.p = -1;
        this.q = -1;
        this.r = -1;
        this.s = -1;
        this.t = -1;
        this.u = -1;
        this.v = -1;
        int b = LSONativeShaderLib.b(1);
        this.a = b;
        if (b == 0) {
            s.d(" OpenGLES Unable to create program");
            return;
        }
        this.f403d = LSONativeShaderLib.getPosition(b);
        this.f404e = LSONativeShaderLib.getTexCoord(this.a);
        this.b = LSONativeShaderLib.getPMatrix(this.a);
        this.f402c = LSONativeShaderLib.getTMatrix(this.a);
        GLES20.glGetUniformLocation(this.a, "uTexMatrix2");
        int alphaHandler = LSONativeShaderLib.getAlphaHandler(this.a);
        this.f405f = alphaHandler;
        if (alphaHandler < 0) {
            this.f405f = -1;
        }
        int redHandler = LSONativeShaderLib.getRedHandler(this.a);
        this.h = redHandler;
        if (redHandler < 0) {
            this.h = -1;
        }
        int greenHandler = LSONativeShaderLib.getGreenHandler(this.a);
        this.j = greenHandler;
        if (greenHandler < 0) {
            this.j = -1;
        }
        int blueHandler = LSONativeShaderLib.getBlueHandler(this.a);
        this.l = blueHandler;
        if (blueHandler < 0) {
            this.l = -1;
        }
        this.n = LSONativeShaderLib.cen1(this.a);
        this.o = LSONativeShaderLib.cen2(this.a);
        this.p = LSONativeShaderLib.cen3(this.a);
        this.q = LSONativeShaderLib.cen4(this.a);
        this.r = LSONativeShaderLib.cen5(this.a);
        this.s = LSONativeShaderLib.cen6(this.a);
        this.t = LSONativeShaderLib.cen7(this.a);
        this.u = LSONativeShaderLib.cen8(this.a);
        this.v = LSONativeShaderLib.cen9(this.a);
        LSONativeShaderLib.cen10(this.a);
        LSONativeShaderLib.cen11(this.a);
        LSONativeShaderLib.cen12(this.a);
        LSONativeShaderLib.cen13(this.a);
        LSONativeShaderLib.cen14(this.a);
        LSONativeShaderLib.cen15(this.a);
        LSONativeShaderLib.cen16(this.a);
    }

    public final void a(float[] fArr, FloatBuffer floatBuffer, int i, int i2, int i3, float[] fArr2, FloatBuffer floatBuffer2, int i4, int i5) {
        i1.d(this.a);
        if (this.f405f != -1) {
            synchronized (this) {
                i1.o(this.f405f, this.g);
            }
        }
        if (this.h != -1) {
            synchronized (this) {
                i1.o(this.h, this.i);
            }
        }
        if (this.j != -1) {
            synchronized (this) {
                i1.o(this.j, this.k);
            }
        }
        if (this.l != -1) {
            synchronized (this) {
                i1.o(this.l, this.m);
            }
        }
        if (this.n != -1 && this.o != -1) {
            synchronized (this) {
                PointF pointF = this.w;
                i1.i(this.n, new float[]{pointF.x, pointF.y});
                i1.o(this.o, this.x);
                i1.o(this.p, this.y);
                i1.o(this.q, this.z);
                i1.o(this.r, this.A);
                i1.o(this.s, this.B);
                i1.o(this.t, this.C);
                i1.o(this.u, 0.0f);
                i1.o(this.v, 0.0f);
            }
        }
        i1.n(33984);
        i1.p(36197, i4);
        i1.y(this.b, fArr);
        i1.y(this.f402c, fArr2);
        i1.D(this.f403d);
        GLES20.glVertexAttribPointer(this.f403d, i2, 5126, false, i3, (Buffer) floatBuffer);
        i1.D(this.f404e);
        GLES20.glVertexAttribPointer(this.f404e, 2, 5126, false, i5, (Buffer) floatBuffer2);
        LSONativeShaderLib.h(0, i);
        i1.t(this.f403d);
        i1.t(this.f404e);
        i1.p(3553, 0);
        i1.d(0);
    }
}
