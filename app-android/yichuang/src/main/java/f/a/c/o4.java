package f.a.c;

import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class o4 extends f.a.c.f6.b {
    public long a;
    public q4 b;

    /* renamed from: c, reason: collision with root package name */
    public long f514c = -1;

    /* renamed from: d, reason: collision with root package name */
    public AtomicBoolean f515d = new AtomicBoolean(false);

    /* renamed from: e, reason: collision with root package name */
    public boolean f516e = false;

    public o4(l4 l4Var) {
        if (l4Var != null) {
            this.b = new q4(l4Var);
            this.a = l4Var.b;
        }
    }

    @Override // f.a.c.f6.b
    public final void c() {
        super.c();
        this.b = null;
        this.a = 0L;
    }
}
