package f.a.c;

import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class p3 extends i4 {

    /* renamed from: d, reason: collision with root package name */
    public int[] f520d;

    /* renamed from: e, reason: collision with root package name */
    public int f521e;

    /* renamed from: f, reason: collision with root package name */
    public int f522f;
    public j g;
    public b6 h;
    public byte[] i;
    public int j;
    public long k;
    public AtomicBoolean l;

    public p3(j jVar) {
        super("Surface_input_size_" + jVar.getWidth() + jVar.getHeight());
        this.f520d = new int[1];
        this.i = null;
        this.j = -1;
        this.k = -1L;
        this.l = new AtomicBoolean(false);
        this.g = jVar;
        this.f521e = jVar.getWidth();
        this.f522f = jVar.getHeight();
    }

    @Override // f.a.c.i4
    public final b6 a() {
        if (this.g.getWidth() != this.f521e || this.g.getHeight() != this.f522f) {
            this.i = null;
            this.i = new byte[(this.g.getWidth() * this.g.getHeight()) << 2];
            d1.g(this.j);
            this.j = -1;
            this.f521e = this.g.getWidth();
            this.f522f = this.g.getHeight();
            s.f("update  frame pool original size...");
        }
        if (this.k == -1) {
            this.k = c5.r() * 1000;
        }
        if (this.i == null) {
            this.i = new byte[(this.g.getWidth() * this.g.getHeight()) << 2];
        }
        if (this.g.a(this.i, (c5.r() * 1000) - this.k)) {
            this.j = d1.d(ByteBuffer.wrap(this.i), this.g.getWidth(), this.g.getHeight(), this.j);
        }
        if (this.h == null) {
            this.h = new b6(this.j, this.f521e, this.f522f);
        }
        b6 b6Var = this.h;
        b6Var.a = this.j;
        b6Var.f414e = this.b;
        return b6Var;
    }

    @Override // f.a.c.i4
    public final boolean b() {
        return this.l.get();
    }

    @Override // f.a.c.i4
    public final void c() {
        this.l.set(true);
        int[] iArr = this.f520d;
        if (iArr[0] > 0) {
            i1.j(1, iArr);
            this.f520d[0] = 0;
        }
        j jVar = this.g;
        if (jVar != null) {
            jVar.release();
            this.g = null;
        }
    }
}
