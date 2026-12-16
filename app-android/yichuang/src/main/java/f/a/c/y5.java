package f.a.c;

import android.opengl.GLES20;
import com.LanSongSDK.box.decoder.LSONativeShaderLib;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class y5 {
    public static float[] p = {0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f};
    public static float[] q = {1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f};
    public static float[] r = {1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 1.0f};
    public FloatBuffer a;
    public FloatBuffer b;

    /* renamed from: c, reason: collision with root package name */
    public float[] f616c;

    /* renamed from: e, reason: collision with root package name */
    public int f618e;

    /* renamed from: f, reason: collision with root package name */
    public int f619f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public boolean o;

    /* renamed from: d, reason: collision with root package name */
    public float[] f617d = {-1.0f, 1.0f, 0.0f, -1.0f, -1.0f, 0.0f, 1.0f, 1.0f, 0.0f, 1.0f, -1.0f, 0.0f};
    public boolean n = false;

    public y5(int i, int i2, int i3, boolean z) {
        this.l = i;
        this.m = i2;
        this.o = z;
        if (i3 == 270) {
            this.f616c = p;
        } else if (i3 == 90) {
            float[] fArr = r;
            this.f616c = fArr;
            this.f616c = d(fArr, false, true);
        } else {
            float[] fArr2 = q;
            this.f616c = fArr2;
            this.f616c = d(fArr2, true, false);
        }
        FloatBuffer asFloatBuffer = ByteBuffer.allocateDirect(this.f617d.length << 2).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.a = asFloatBuffer;
        asFloatBuffer.put(this.f617d).position(0);
        FloatBuffer asFloatBuffer2 = ByteBuffer.allocateDirect(this.f616c.length << 2).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.b = asFloatBuffer2;
        asFloatBuffer2.put(this.f616c).position(0);
    }

    public static float a(float f2) {
        return f2 == 0.0f ? 1.0f : 0.0f;
    }

    public static float[] d(float[] fArr, boolean z, boolean z2) {
        if (z) {
            fArr = new float[]{a(fArr[0]), fArr[1], a(fArr[2]), fArr[3], a(fArr[4]), fArr[5], a(fArr[6]), fArr[7]};
        }
        return z2 ? new float[]{fArr[0], a(fArr[1]), fArr[2], a(fArr[3]), fArr[4], a(fArr[5]), fArr[6], a(fArr[7])} : fArr;
    }

    public final void b() {
        if (this.n) {
            a7.c(this.i);
            a7.j(33986);
            a7.e(3553, this.j);
            a7.p(this.g, 2);
            a7.j(33987);
            a7.e(3553, this.k);
            a7.p(this.h, 3);
            a7.s(this.f618e);
            GLES20.glVertexAttribPointer(this.f618e, 3, 5126, false, 0, (Buffer) this.a);
            a7.s(this.f619f);
            GLES20.glVertexAttribPointer(this.f619f, 2, 5126, false, 0, (Buffer) this.b);
            LSONativeShaderLib.h(0, 4);
            a7.o(this.f618e);
            a7.o(this.f619f);
            a7.e(3553, 0);
            a7.c(0);
        }
    }

    public final void c(byte[] bArr, byte[] bArr2) {
        if (!this.n) {
            f();
            g();
            this.n = true;
        }
        a7.e(3553, this.j);
        a7.f(6409, this.l, this.m, 6409, ByteBuffer.wrap(bArr));
        a7.e(3553, this.k);
        a7.f(6410, this.l / 2, this.m / 2, 6410, ByteBuffer.wrap(bArr2));
    }

    public final void e() {
        int i = this.j;
        if (i != -1) {
            d1.f(i);
            this.j = -1;
        }
        int i2 = this.k;
        if (i2 != -1) {
            d1.f(i2);
            this.k = -1;
        }
    }

    public final void f() {
        int[] iArr = new int[2];
        a7.m(2, iArr);
        a7.e(3553, iArr[0]);
        a7.d(10240, 9729.0f);
        a7.d(10241, 9729.0f);
        a7.d(10242, 33071.0f);
        a7.d(10243, 33071.0f);
        this.j = iArr[0];
        int i = iArr[1];
        this.k = i;
        a7.e(3553, i);
        a7.d(10240, 9729.0f);
        a7.d(10241, 9729.0f);
        a7.d(10242, 33071.0f);
        a7.d(10243, 33071.0f);
    }

    public final void g() {
        int load232So = LSONativeShaderLib.load232So(this.o);
        this.f618e = a7.b(load232So, "position");
        this.f619f = a7.b(load232So, "inputTextureCoordinate");
        this.g = GLES20.glGetUniformLocation(load232So, "inputImageTexture");
        this.h = GLES20.glGetUniformLocation(load232So, "uvTexture");
        this.i = load232So;
    }
}
