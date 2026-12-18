package o.l0.i;

import io.netty.handler.codec.http.HttpHeaders;
import java.net.ProtocolException;
import o.a0;
import o.g0;
import o.i0;

/* compiled from: CallServerInterceptor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class b implements a0 {
    public final boolean a;

    public b(boolean z) {
        this.a = z;
    }

    @Override // o.a0
    public i0 a(a0.a aVar) {
        boolean z;
        i0 c;
        g gVar = (g) aVar;
        o.l0.h.d e = gVar.e();
        g0 S = gVar.S();
        long currentTimeMillis = System.currentTimeMillis();
        e.p(S);
        i0.a aVar2 = null;
        if (glide.b(S.g()) && S.a() != null) {
            if ("100-continue".equalsIgnoreCase(S.c(HttpHeaders.Names.EXPECT))) {
                e.g();
                e.n();
                aVar2 = e.l(true);
                z = true;
            } else {
                z = false;
            }
            if (aVar2 == null) {
                if (S.a().h()) {
                    e.g();
                    S.a().j(p.k.c(e.d(S, true)));
                } else {
                    p.d c2 = p.k.c(e.d(S, false));
                    S.a().j(c2);
                    c2.close();
                }
            } else {
                e.j();
                if (!e.c().n()) {
                    e.i();
                }
            }
        } else {
            e.j();
            z = false;
        }
        if (S.a() == null || !S.a().h()) {
            e.f();
        }
        if (!z) {
            e.n();
        }
        if (aVar2 == null) {
            aVar2 = e.l(false);
        }
        aVar2.r(S);
        aVar2.h(e.c().k());
        aVar2.s(currentTimeMillis);
        aVar2.p(System.currentTimeMillis());
        i0 c3 = aVar2.c();
        int d = c3.d();
        if (d == 100) {
            i0.a l2 = e.l(false);
            l2.r(S);
            l2.h(e.c().k());
            l2.s(currentTimeMillis);
            l2.p(System.currentTimeMillis());
            c3 = l2.c();
            d = c3.d();
        }
        e.m(c3);
        if (this.a && d == 101) {
            i0.a R = c3.R();
            R.b(o.l0.e.d);
            c = R.c();
        } else {
            i0.a R2 = c3.R();
            R2.b(e.k(c3));
            c = R2.c();
        }
        if ("close".equalsIgnoreCase(c.V().c("Connection")) || "close".equalsIgnoreCase(c.L("Connection"))) {
            e.i();
        }
        if ((d != 204 && d != 205) || c.a().L() <= 0) {
            return c;
        }
        throw new ProtocolException("HTTP " + d + " had non-zero Content-Length: " + c.a().L());
    }
}
