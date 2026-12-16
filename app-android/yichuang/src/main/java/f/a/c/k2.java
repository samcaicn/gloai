package f.a.c;

import android.content.Context;
import com.LanSongSDK.box.LSODataFormatType;
import com.LanSongSDK.box.LSOScaleType;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class k2 extends o {
    public final int h0;
    public final int i0;
    public final int j0;
    public final LSODataFormatType k0;
    public y5 l0;
    public f.a.c.f6.c m0;
    public n6 n0;
    public byte[] o0;
    public byte[] p0;
    public byte[] q0;
    public byte[] r0;
    public final Object s0;
    public boolean t0;

    public k2(Context context, int i, int i2, int i3, LSODataFormatType lSODataFormatType) {
        super(6, context);
        long j;
        k2 k2Var;
        int i4;
        int i5;
        this.n0 = null;
        this.s0 = new Object();
        this.t0 = false;
        String str = "YuvLayer_" + i + "x" + i2;
        if (i3 == 90 || i3 == 270) {
            j = Long.MAX_VALUE;
            k2Var = this;
            i4 = i2;
            i5 = i;
        } else {
            j = Long.MAX_VALUE;
            k2Var = this;
            i4 = i;
            i5 = i2;
        }
        super.e(str, i4, i5, j);
        this.k0 = lSODataFormatType;
        this.j0 = i3;
        this.h0 = i;
        this.i0 = i2;
        int i6 = i * i2;
        int i7 = (i6 * 3) / 2;
        this.o0 = new byte[i6];
        if (lSODataFormatType != LSODataFormatType.YUV420P) {
            this.p0 = new byte[i6 / 2];
            return;
        }
        int i8 = i6 / 4;
        this.q0 = new byte[i8];
        this.r0 = new byte[i8];
    }

    @Override // f.a.c.o
    public final int a() {
        super.a();
        if (this.b == LSOScaleType.NONE) {
            V(LSOScaleType.FILL_COMPOSITION);
        }
        synchronized (this.s0) {
            this.s0.notify();
        }
        return 0;
    }

    @Override // f.a.c.o
    public final void m() {
        if (this.H) {
            return;
        }
        boolean z = true;
        this.H = true;
        synchronized (this) {
            if (this.t0) {
                LSODataFormatType lSODataFormatType = this.k0;
                if (lSODataFormatType != LSODataFormatType.NV12 && lSODataFormatType != LSODataFormatType.NV21) {
                    if (lSODataFormatType == LSODataFormatType.YUV420P) {
                        if (this.m0 == null) {
                            this.m0 = new f.a.c.f6.c(this.h0, this.i0, this.j0);
                            this.n0 = new n6(this.h0, this.i0);
                        }
                        this.m0.c(this.o0, this.q0, this.r0);
                        this.n0.a();
                        this.m0.a();
                        a7.q(0);
                    }
                }
                if (this.l0 == null) {
                    int i = this.h0;
                    int i2 = this.i0;
                    int i3 = this.j0;
                    if (this.k0 != LSODataFormatType.NV21) {
                        z = false;
                    }
                    this.l0 = new y5(i, i2, i3, z);
                    this.n0 = new n6(this.h0, this.i0);
                }
                this.l0.c(this.o0, this.p0);
                this.n0.a();
                this.l0.b();
                a7.q(0);
            }
            this.t0 = false;
        }
        n6 n6Var = this.n0;
        b(n6Var != null ? n6Var.b[0] : -1);
        super.m();
    }

    @Override // f.a.c.o
    public final void y() {
        super.y();
        n6 n6Var = this.n0;
        if (n6Var != null) {
            n6Var.b();
            this.n0 = null;
        }
        y5 y5Var = this.l0;
        if (y5Var != null) {
            y5Var.e();
            this.l0 = null;
        }
        f.a.c.f6.c cVar = this.m0;
        if (cVar != null) {
            cVar.d();
            this.m0 = null;
        }
    }
}
