package f.a.c;

import android.opengl.GLES20;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class p6 {
    public int[] a;

    /* renamed from: c, reason: collision with root package name */
    public int f523c;

    /* renamed from: d, reason: collision with root package name */
    public int f524d;

    /* renamed from: e, reason: collision with root package name */
    public float f525e = 0.0f;
    public int[] b = new int[1];

    public p6(int i, int i2) {
        this.f523c = i;
        this.f524d = i2;
        int[] iArr = new int[1];
        this.a = iArr;
        i1.l(iArr, 0);
        i1.n(33984);
        i1.r(this.b, 0);
        i1.p(3553, this.b[0]);
        i1.g(6408, this.f523c, this.f524d, 6408, 5121, null);
        i1.u(10242, 33071);
        i1.u(10243, 33071);
        i1.u(10240, 9729);
        i1.u(10241, 9729);
        i1.w(this.a[0]);
        i1.E(this.b[0]);
        int a = i1.a();
        if (a != 36053) {
            s.d(": Failed to set up render buffer with status ".concat(String.valueOf(a)));
        }
        i1.p(3553, 0);
        i1.w(0);
    }

    public final void a() {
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

    public final void b() {
        i1.w(this.a[0]);
        i1.c(this.f525e);
        i1.m();
    }
}
