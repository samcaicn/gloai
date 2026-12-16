package f.a.c;

import android.opengl.GLES20;
import com.LanSongSDK.box.decoder.LSONativeShaderLib;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class q6 {
    public int[] a;
    public int[] b;

    /* renamed from: c, reason: collision with root package name */
    public int f538c;

    /* renamed from: d, reason: collision with root package name */
    public int f539d;

    /* renamed from: e, reason: collision with root package name */
    public int f540e;

    /* renamed from: f, reason: collision with root package name */
    public int f541f;

    public q6(int i, int i2, int i3, int i4) {
        this.f538c = i;
        this.f539d = i2;
        this.f540e = i3;
        this.f541f = i4;
        int[] iArr = this.a;
        if (iArr != null) {
            GLES20.glDeleteFramebuffers(1, iArr, 0);
            this.a = null;
        }
        int[] iArr2 = this.b;
        if (iArr2 != null) {
            i1.j(1, iArr2);
            this.b = null;
        }
        int[] iArr3 = new int[1];
        this.a = iArr3;
        this.b = new int[1];
        i1.l(iArr3, 0);
        i1.n(33987);
        i1.r(this.b, 0);
        i1.p(3553, this.b[0]);
        i1.g(6408, this.f538c, this.f539d, 6408, 5121, null);
        i1.u(10242, 33071);
        i1.u(10243, 33071);
        i1.u(10240, 9729);
        i1.u(10241, 9729);
        i1.w(this.a[0]);
        i1.E(this.b[0]);
        int a = i1.a();
        if (a != 36053) {
            s.d(": Failed to set up render buffer with status " + a + " and OpenGLES error " + i1.z());
        }
        i1.p(3553, 0);
        i1.w(0);
    }

    public final void a() {
        i1.w(this.a[0]);
        i1.c(0.0f);
        i1.m();
        LSONativeShaderLib.gxo2(this.f538c, this.f539d);
    }

    public final void b() {
        i1.w(0);
        LSONativeShaderLib.gxo2(this.f540e, this.f541f);
    }

    public final void c() {
        b();
        int[] iArr = this.a;
        if (iArr != null) {
            GLES20.glDeleteFramebuffers(1, iArr, 0);
            this.a = null;
        }
        int[] iArr2 = this.b;
        if (iArr2 != null) {
            i1.j(1, iArr2);
            this.b = null;
        }
    }
}
