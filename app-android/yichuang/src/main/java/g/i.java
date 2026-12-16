package g;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* compiled from: ForwardingTimeout.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class i extends t {
    private t a;

    public i(t tVar) {
        if (tVar == null) {
            throw new IllegalArgumentException("delegate == null");
        }
        this.a = tVar;
    }

    public final t a() {
        return this.a;
    }

    public final i a(t tVar) {
        if (tVar == null) {
            throw new IllegalArgumentException("delegate == null");
        }
        this.a = tVar;
        return this;
    }

    @Override // g.t
    public t a(long j, TimeUnit timeUnit) {
        return this.a.a(j, timeUnit);
    }

    @Override // g.t
    public long Z_() {
        return this.a.Z_();
    }

    @Override // g.t
    public boolean aa_() {
        return this.a.aa_();
    }

    @Override // g.t
    public long d() {
        return this.a.d();
    }

    @Override // g.t
    public t a(long j) {
        return this.a.a(j);
    }

    @Override // g.t
    public t ab_() {
        return this.a.ab_();
    }

    @Override // g.t
    public t f() {
        return this.a.f();
    }

    @Override // g.t
    public void g() throws IOException {
        this.a.g();
    }
}
