package f.a.c;

import com.LanSongSDK.box.R;
import com.LanSongSDK.box.decoder.LSONativeGifDecoder;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class q3 extends i4 {

    /* renamed from: d, reason: collision with root package name */
    public long f531d;

    /* renamed from: e, reason: collision with root package name */
    public R f532e;

    /* renamed from: f, reason: collision with root package name */
    public long f533f;
    public int g;
    public int h;
    public int i;
    public long j;
    public int k;
    public long l;
    public int m;
    public b6 n;
    public AtomicBoolean o;

    public q3(R r, long j) {
        super(r.a);
        this.f531d = 0L;
        this.f533f = 0L;
        this.k = -1;
        this.l = -1L;
        this.m = -1;
        this.n = null;
        this.o = new AtomicBoolean(false);
        this.f532e = r;
        this.f531d = j;
        this.f533f = r.g;
        this.g = r.f221f;
        this.h = r.f218c;
        this.i = r.f219d;
        this.j = r.f220e * 1000;
        s.f("new gif decoder .using ZSGifShowInput, info is :" + this.h + " x " + this.i + " duration:" + this.j);
    }

    @Override // f.a.c.i4
    public final b6 a() {
        if (this.l == -1) {
            this.l = System.currentTimeMillis();
        }
        int currentTimeMillis = ((int) (((System.currentTimeMillis() - this.l) * 1000) / this.f533f)) % this.g;
        int i = this.k;
        if (i == -1) {
            int[] iArr = new int[1];
            i1.r(iArr, 0);
            i1.p(3553, iArr[0]);
            i1.e(10240, 9729.0f);
            i1.e(10241, 9729.0f);
            i1.e(10242, 33071.0f);
            i1.e(10243, 33071.0f);
            LSONativeGifDecoder.glReadFrame(this.f531d, currentTimeMillis, true, this.f532e.b);
            this.k = iArr[0];
        } else if (this.m != currentTimeMillis) {
            this.m = currentTimeMillis;
            i1.p(3553, i);
            LSONativeGifDecoder.glReadFrame(this.f531d, currentTimeMillis, false, this.f532e.b);
        }
        if (this.n == null) {
            b6 b6Var = new b6(this.k, this.h, this.i);
            this.n = b6Var;
            b6Var.f413d = this.j;
        }
        b6 b6Var2 = this.n;
        b6Var2.a = this.k;
        b6Var2.f414e = this.b;
        return b6Var2;
    }

    @Override // f.a.c.i4
    public final boolean b() {
        return this.o.get();
    }

    @Override // f.a.c.i4
    public final void c() {
        this.o.set(true);
        int i = this.k;
        if (i != -1) {
            d1.f(i);
            this.k = -1;
        }
        R r = this.f532e;
        if (r != null) {
            r.a();
            this.f532e = null;
        }
        long j = this.f531d;
        if (j != 0) {
            LSONativeGifDecoder.free(j);
            this.f531d = 0L;
        }
    }
}
