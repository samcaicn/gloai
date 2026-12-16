package f.a.c;

import android.content.Context;
import com.LanSongSDK.box.LSOScaleType;
import com.LanSongSDK.box.R;
import com.LanSongSDK.box.decoder.LSONativeGifDecoder;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class h1 extends o {
    public long h0;
    public R i0;
    public long j0;
    public int k0;
    public int l0;
    public long m0;
    public int n0;

    public h1(Context context, R r, long j) {
        super(3, context);
        this.h0 = 0L;
        this.j0 = 0L;
        this.l0 = -1;
        this.m0 = -1L;
        this.n0 = -1;
        this.i0 = r;
        this.h0 = j;
        this.j0 = r.g;
        this.k0 = r.f221f;
        e(r.a, r.f218c, r.f219d, r.f220e * 1000);
        N(true);
        s.f("new gif decoder .using LSOGifShowLayer");
    }

    @Override // f.a.c.o
    public final int a() {
        super.a();
        V(LSOScaleType.ORIGINAL);
        return 0;
    }

    @Override // f.a.c.o
    public final void m() {
        if (this.H) {
            return;
        }
        this.H = true;
        if (this.m0 == -1) {
            this.m0 = this.o;
        }
        int i = ((int) ((this.o - this.m0) / this.j0)) % this.k0;
        int i2 = this.l0;
        if (i2 == -1) {
            int[] iArr = new int[1];
            i1.r(iArr, 0);
            i1.p(3553, iArr[0]);
            i1.e(10240, 9729.0f);
            i1.e(10241, 9729.0f);
            i1.e(10242, 33071.0f);
            i1.e(10243, 33071.0f);
            LSONativeGifDecoder.glReadFrame(this.h0, i, true, this.i0.b);
            this.l0 = iArr[0];
        } else if (this.n0 != i) {
            this.n0 = i;
            i1.p(3553, i2);
            LSONativeGifDecoder.glReadFrame(this.h0, i, false, this.i0.b);
        }
        b(this.l0);
        super.m();
    }

    @Override // f.a.c.o
    public final void y() {
        super.y();
        int i = this.l0;
        if (i != -1) {
            d1.f(i);
            this.l0 = -1;
        }
        R r = this.i0;
        if (r != null) {
            r.a();
            this.i0 = null;
        }
        long j = this.h0;
        if (j != 0) {
            LSONativeGifDecoder.free(j);
            this.h0 = 0L;
        }
    }
}
