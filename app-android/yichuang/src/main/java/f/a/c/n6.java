package f.a.c;

import android.opengl.GLES20;
import com.LanSongSDK.box.decoder.LSONativeShaderLib;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class n6 {
    public int[] a;

    /* renamed from: c, reason: collision with root package name */
    public int f504c;

    /* renamed from: d, reason: collision with root package name */
    public int f505d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f506e = false;
    public int[] b = new int[1];

    public n6(int i, int i2) {
        this.f504c = i;
        this.f505d = i2;
        int[] iArr = new int[1];
        this.a = iArr;
        a7.h(iArr);
        a7.j(33984);
        a7.m(1, this.b);
        a7.e(3553, this.b[0]);
        a7.f(6408, this.f504c, this.f505d, 6408, null);
        a7.l(10242, 33071);
        a7.l(10243, 33071);
        a7.l(10240, 9729);
        a7.l(10241, 9729);
        a7.q(this.a[0]);
        a7.t(this.b[0]);
        int a = a7.a();
        if (a != 36053) {
            s.d(": Failed to set up render buffer with status ".concat(String.valueOf(a)));
        }
        a7.e(3553, 0);
        a7.q(0);
    }

    public final void a() {
        a7.q(this.a[0]);
        a7.i();
        a7.r(16640);
        LSONativeShaderLib.gxo2(this.f504c, this.f505d);
    }

    public final void b() {
        this.f506e = true;
        int[] iArr = this.a;
        if (iArr != null) {
            GLES20.glDeleteFramebuffers(1, iArr, 0);
            this.a = null;
        }
        int[] iArr2 = this.b;
        if (iArr2 != null) {
            a7.g(1, iArr2);
            this.b = null;
        }
    }
}
