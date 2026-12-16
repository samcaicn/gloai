package f.a.c;

import android.content.Context;
import com.LanSongSDK.box.LSOScaleType;
import java.nio.ByteBuffer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class b2 extends o {
    public Object h0;
    public byte[] i0;
    public int j0;
    public boolean k0;

    public b2(Context context, int i, int i2) {
        super(11, context);
        this.h0 = new Object();
        this.j0 = -1;
        this.k0 = false;
        super.e("RGBALayer_" + i + "x" + i2, i, i2, Long.MAX_VALUE);
        this.i0 = new byte[(i * i2) << 2];
    }

    @Override // f.a.c.o
    public final int a() {
        super.a();
        if (this.b == LSOScaleType.NONE) {
            V(LSOScaleType.ORIGINAL);
        }
        synchronized (this.h0) {
            this.h0.notify();
        }
        return 0;
    }

    @Override // f.a.c.o
    public final void m() {
        if (this.H) {
            return;
        }
        this.H = true;
        synchronized (this) {
            if (this.k0) {
                this.j0 = d1.d(ByteBuffer.wrap(this.i0), this.h, this.i, this.j0);
                this.k0 = false;
            }
        }
        b(this.j0);
        super.m();
    }

    @Override // f.a.c.o
    public final void y() {
        super.y();
        synchronized (this) {
            int i = this.j0;
            if (i != -1) {
                d1.f(i);
                this.j0 = -1;
            }
        }
    }
}
