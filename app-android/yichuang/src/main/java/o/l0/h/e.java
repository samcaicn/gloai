package o.l0.h;

import java.io.IOException;
import java.net.Socket;
import java.util.List;
import o.a0;
import o.e0;
import o.k0;
import o.l0.h.i;
import o.v;
import okhttp3.internal.connection.RouteException;

/* compiled from: ExchangeFinder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class e {
    public final j a;
    public final o.e b;
    public final g c;
    public final o.j d;
    public final v e;

    /* renamed from: f, reason: collision with root package name */
    public i.a f324f;

    /* renamed from: g, reason: collision with root package name */
    public final i f325g;

    /* renamed from: h, reason: collision with root package name */
    public f f326h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f327i;

    /* renamed from: j, reason: collision with root package name */
    public k0 f328j;

    public e(j jVar, g gVar, o.e eVar, o.j jVar2, v vVar) {
        this.a = jVar;
        this.c = gVar;
        this.b = eVar;
        this.d = jVar2;
        this.e = vVar;
        this.f325g = new i(eVar, gVar.e, jVar2, vVar);
    }

    public f a() {
        return this.f326h;
    }

    public o.l0.i.c b(e0 e0Var, a0.a aVar, boolean z) {
        try {
            return d(aVar.d(), aVar.a(), aVar.b(), e0Var.t(), e0Var.z(), z).o(e0Var, aVar);
        } catch (RouteException e) {
            h();
            throw e;
        } catch (IOException e2) {
            h();
            throw new RouteException(e2);
        }
    }

    public final f c(int i2, int i3, int i4, int i5, boolean z) {
        f fVar;
        Socket socket;
        Socket n2;
        f fVar2;
        k0 k0Var;
        boolean z2;
        boolean z3;
        List<k0> list;
        i.a aVar;
        synchronized (this.c) {
            if (!this.a.i()) {
                this.f327i = false;
                j jVar = this.a;
                fVar = jVar.f349i;
                socket = null;
                n2 = (fVar == null || !fVar.f334k) ? null : jVar.n();
                j jVar2 = this.a;
                fVar2 = jVar2.f349i;
                if (fVar2 != null) {
                    fVar = null;
                } else {
                    fVar2 = null;
                }
                if (fVar2 == null) {
                    if (this.c.h(this.b, jVar2, null, false)) {
                        fVar2 = this.a.f349i;
                        k0Var = null;
                        z2 = true;
                    } else {
                        k0Var = this.f328j;
                        if (k0Var != null) {
                            this.f328j = null;
                        } else if (g()) {
                            k0Var = this.a.f349i.q();
                        }
                        z2 = false;
                    }
                }
                k0Var = null;
                z2 = false;
            } else {
                throw new IOException("Canceled");
            }
        }
        o.l0.e.g(n2);
        if (fVar != null) {
            this.e.h(this.d, fVar);
        }
        if (z2) {
            this.e.g(this.d, fVar2);
        }
        if (fVar2 != null) {
            return fVar2;
        }
        if (k0Var != null || ((aVar = this.f324f) != null && aVar.b())) {
            z3 = false;
        } else {
            this.f324f = this.f325g.d();
            z3 = true;
        }
        synchronized (this.c) {
            if (this.a.i()) {
                throw new IOException("Canceled");
            }
            if (z3) {
                list = this.f324f.a();
                if (this.c.h(this.b, this.a, list, false)) {
                    fVar2 = this.a.f349i;
                    z2 = true;
                }
            } else {
                list = null;
            }
            if (!z2) {
                if (k0Var == null) {
                    k0Var = this.f324f.c();
                }
                fVar2 = new f(this.c, k0Var);
                this.f326h = fVar2;
            }
        }
        if (z2) {
            this.e.g(this.d, fVar2);
            return fVar2;
        }
        fVar2.d(i2, i3, i4, i5, z, this.d, this.e);
        this.c.e.a(fVar2.q());
        synchronized (this.c) {
            this.f326h = null;
            if (this.c.h(this.b, this.a, list, true)) {
                fVar2.f334k = true;
                socket = fVar2.s();
                fVar2 = this.a.f349i;
                this.f328j = k0Var;
            } else {
                this.c.g(fVar2);
                this.a.a(fVar2);
            }
        }
        o.l0.e.g(socket);
        this.e.g(this.d, fVar2);
        return fVar2;
    }

    public final f d(int i2, int i3, int i4, int i5, boolean z, boolean z2) {
        while (true) {
            f c = c(i2, i3, i4, i5, z);
            synchronized (this.c) {
                if (c.f336m == 0 && !c.n()) {
                    return c;
                }
                if (c.m(z2)) {
                    return c;
                }
                c.p();
            }
        }
    }

    public boolean e() {
        synchronized (this.c) {
            boolean z = true;
            if (this.f328j != null) {
                return true;
            }
            if (g()) {
                this.f328j = this.a.f349i.q();
                return true;
            }
            i.a aVar = this.f324f;
            if ((aVar == null || !aVar.b()) && !this.f325g.b()) {
                z = false;
            }
            return z;
        }
    }

    public boolean f() {
        boolean z;
        synchronized (this.c) {
            z = this.f327i;
        }
        return z;
    }

    public final boolean g() {
        f fVar = this.a.f349i;
        return fVar != null && fVar.f335l == 0 && o.l0.e.D(fVar.q().a().l(), this.b.l());
    }

    public void h() {
        synchronized (this.c) {
            this.f327i = true;
        }
    }
}
