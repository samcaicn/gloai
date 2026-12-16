package p;

import java.util.concurrent.TimeUnit;

/* compiled from: ForwardingTimeout.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class h extends s {
    public s e;

    public h(s sVar) {
        if (sVar != null) {
            this.e = sVar;
            return;
        }
        throw new IllegalArgumentException("delegate == null");
    }

    @Override // p.s
    public s a() {
        return this.e.a();
    }

    @Override // p.s
    public s b() {
        return this.e.b();
    }

    @Override // p.s
    public long c() {
        return this.e.c();
    }

    @Override // p.s
    public s d(long j2) {
        return this.e.d(j2);
    }

    @Override // p.s
    public boolean e() {
        return this.e.e();
    }

    @Override // p.s
    public void f() {
        this.e.f();
    }

    @Override // p.s
    public s g(long j2, TimeUnit timeUnit) {
        return this.e.g(j2, timeUnit);
    }

    public final s i() {
        return this.e;
    }

    public final h j(s sVar) {
        if (sVar != null) {
            this.e = sVar;
            return this;
        }
        throw new IllegalArgumentException("delegate == null");
    }
}
