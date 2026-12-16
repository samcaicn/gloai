package o.l0.i;

import java.util.List;
import javax.annotation.Nullable;
import o.a0;
import o.g0;
import o.i0;

/* compiled from: RealInterceptorChain.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class g implements a0.a {
    public final List<a0> a;
    public final o.l0.h.j b;

    @Nullable
    public final o.l0.h.d c;
    public final int d;
    public final g0 e;

    /* renamed from: f, reason: collision with root package name */
    public final o.j f357f;

    /* renamed from: g, reason: collision with root package name */
    public final int f358g;

    /* renamed from: h, reason: collision with root package name */
    public final int f359h;

    /* renamed from: i, reason: collision with root package name */
    public final int f360i;

    /* renamed from: j, reason: collision with root package name */
    public int f361j;

    public g(List<a0> list, o.l0.h.j jVar, @Nullable o.l0.h.d dVar, int i2, g0 g0Var, o.j jVar2, int i3, int i4, int i5) {
        this.a = list;
        this.b = jVar;
        this.c = dVar;
        this.d = i2;
        this.e = g0Var;
        this.f357f = jVar2;
        this.f358g = i3;
        this.f359h = i4;
        this.f360i = i5;
    }

    @Override // o.a0.a
    public g0 S() {
        return this.e;
    }

    @Override // o.a0.a
    public int a() {
        return this.f359h;
    }

    @Override // o.a0.a
    public int b() {
        return this.f360i;
    }

    @Override // o.a0.a
    public i0 c(g0 g0Var) {
        return f(g0Var, this.b, this.c);
    }

    @Override // o.a0.a
    public int d() {
        return this.f358g;
    }

    public o.l0.h.d e() {
        o.l0.h.d dVar = this.c;
        if (dVar != null) {
            return dVar;
        }
        throw new IllegalStateException();
    }

    public i0 f(g0 g0Var, o.l0.h.j jVar, @Nullable o.l0.h.d dVar) {
        if (this.d < this.a.size()) {
            this.f361j++;
            o.l0.h.d dVar2 = this.c;
            if (dVar2 != null && !dVar2.c().u(g0Var.j())) {
                throw new IllegalStateException("network interceptor " + this.a.get(this.d - 1) + " must retain the same host and port");
            }
            if (this.c != null && this.f361j > 1) {
                throw new IllegalStateException("network interceptor " + this.a.get(this.d - 1) + " must call proceed() exactly once");
            }
            List<a0> list = this.a;
            int i2 = this.d;
            g gVar = new g(list, jVar, dVar, i2 + 1, g0Var, this.f357f, this.f358g, this.f359h, this.f360i);
            a0 a0Var = list.get(i2);
            i0 a = a0Var.a(gVar);
            if (dVar != null && this.d + 1 < this.a.size() && gVar.f361j != 1) {
                throw new IllegalStateException("network interceptor " + a0Var + " must call proceed() exactly once");
            }
            if (a != null) {
                if (a.a() != null) {
                    return a;
                }
                throw new IllegalStateException("interceptor " + a0Var + " returned a response with no body");
            }
            throw new NullPointerException("interceptor " + a0Var + " returned null");
        }
        throw new AssertionError();
    }

    public o.l0.h.j g() {
        return this.b;
    }
}
