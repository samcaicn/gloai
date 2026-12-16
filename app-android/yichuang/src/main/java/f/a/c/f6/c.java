package f.a.c.f6;

import android.opengl.GLES20;
import com.LanSongSDK.box.decoder.LSONativeShaderLib;
import f.a.c.d1;
import f.a.c.i1;
import f.a.c.s;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class c {
    public static float[] t = {0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f};
    public static float[] u = {0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f};
    public static float[] v = {1.0f, 1.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, 0.0f};
    public static float[] w = {1.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f};
    public float[] a;
    public float[] b;

    /* renamed from: c, reason: collision with root package name */
    public float[] f441c;

    /* renamed from: d, reason: collision with root package name */
    public FloatBuffer f442d;

    /* renamed from: e, reason: collision with root package name */
    public FloatBuffer f443e;

    /* renamed from: f, reason: collision with root package name */
    public FloatBuffer f444f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public boolean s;

    public c(int i, int i2, int i3) {
        float[] fArr = t;
        this.a = fArr;
        float[] fArr2 = {-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f};
        this.b = fArr2;
        this.f441c = new float[]{1.164f, 1.164f, 1.164f, 0.0f, -0.213f, 2.112f, 1.793f, -0.533f, 0.0f};
        this.s = false;
        this.j = i;
        this.k = i2;
        if (i3 == 90) {
            this.a = u;
        } else if (i3 == 270) {
            this.a = w;
        } else if (i3 == 180) {
            this.a = v;
        } else {
            this.a = fArr;
        }
        FloatBuffer asFloatBuffer = ByteBuffer.allocateDirect(fArr2.length << 2).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.f442d = asFloatBuffer;
        asFloatBuffer.put(this.b).position(0);
        FloatBuffer asFloatBuffer2 = ByteBuffer.allocateDirect(this.f441c.length << 2).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.f443e = asFloatBuffer2;
        asFloatBuffer2.put(this.f441c).position(0);
        FloatBuffer asFloatBuffer3 = ByteBuffer.allocateDirect(this.a.length << 2).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.f444f = asFloatBuffer3;
        asFloatBuffer3.clear();
        this.f444f.put(this.a).position(0);
    }

    public static void b(int i, int i2, int i3) {
        GLES20.glBindTexture(3553, i);
        GLES20.glTexParameterf(3553, 10240, 9729.0f);
        GLES20.glTexParameterf(3553, 10241, 9729.0f);
        GLES20.glTexParameterf(3553, 10242, 33071.0f);
        GLES20.glTexParameterf(3553, 10243, 33071.0f);
        GLES20.glTexImage2D(3553, 0, 6409, i2, i3, 0, 6409, 5121, null);
    }

    public final void a() {
        GLES20.glUseProgram(this.r);
        GLES20.glActiveTexture(33986);
        GLES20.glBindTexture(3553, this.g);
        GLES20.glUniform1i(this.n, 2);
        GLES20.glActiveTexture(33987);
        GLES20.glBindTexture(3553, this.h);
        GLES20.glUniform1i(this.o, 3);
        GLES20.glActiveTexture(33988);
        GLES20.glBindTexture(3553, this.i);
        GLES20.glUniform1i(this.p, 4);
        GLES20.glUniformMatrix3fv(this.q, 1, false, this.f443e);
        GLES20.glEnableVertexAttribArray(this.l);
        GLES20.glVertexAttribPointer(this.l, 2, 5126, false, 0, (Buffer) this.f442d);
        GLES20.glEnableVertexAttribArray(this.m);
        GLES20.glVertexAttribPointer(this.m, 2, 5126, false, 0, (Buffer) this.f444f);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisableVertexAttribArray(this.l);
        GLES20.glDisableVertexAttribArray(this.m);
        GLES20.glBindTexture(3553, 0);
        GLES20.glUseProgram(0);
    }

    public final void c(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        if (!this.s) {
            this.s = true;
            e();
            f();
        }
        i1.p(3553, this.g);
        i1.g(6409, this.j, this.k, 6409, 5121, ByteBuffer.wrap(bArr));
        i1.p(3553, this.h);
        i1.g(6409, this.j / 2, this.k / 2, 6409, 5121, ByteBuffer.wrap(bArr2));
        i1.p(3553, this.i);
        i1.g(6409, this.j / 2, this.k / 2, 6409, 5121, ByteBuffer.wrap(bArr3));
    }

    public final void d() {
        int i = this.r;
        if (i != -1) {
            GLES20.glDeleteProgram(i);
            this.r = -1;
        }
        d1.f(this.g);
        this.g = -1;
        d1.f(this.h);
        this.h = -1;
        d1.f(this.i);
        this.i = -1;
        s.f("LSO yuv 420 drawOnGPU release...");
    }

    public final void e() {
        int[] iArr = new int[3];
        GLES20.glGenTextures(3, iArr, 0);
        b(iArr[0], this.j, this.k);
        b(iArr[1], this.j / 2, this.k / 2);
        b(iArr[2], this.j / 2, this.k / 2);
        this.g = iArr[0];
        this.h = iArr[1];
        this.i = iArr[2];
    }

    public final void f() {
        int load430So = LSONativeShaderLib.load430So();
        this.r = load430So;
        this.l = GLES20.glGetAttribLocation(load430So, "position");
        this.m = GLES20.glGetAttribLocation(this.r, "inputTextureCoordinate");
        this.n = GLES20.glGetUniformLocation(this.r, "lso_SamplerX");
        this.o = GLES20.glGetUniformLocation(this.r, "lso_SamplerY");
        this.p = GLES20.glGetUniformLocation(this.r, "lso_SamplerZ");
        this.q = GLES20.glGetUniformLocation(this.r, "lso_ColorConversion");
    }
}
