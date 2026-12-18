package o.l0.i;

import io.netty.handler.codec.http.HttpHeaders;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import javax.annotation.Nullable;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import o.a0;
import o.e0;
import o.g0;
import o.h0;
import o.i0;
import o.k0;
import o.z;
import okhttp3.internal.connection.RouteException;
import okhttp3.internal.http2.ConnectionShutdownException;

/* compiled from: RetryAndFollowUpInterceptor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class j implements a0 {
    public final e0 a;

    public j(e0 e0Var) {
        this.a = e0Var;
    }

    @Override // o.a0
    public i0 a(a0.a aVar) {
        o.l0.h.d f2;
        g0 b;
        g0 S = aVar.S();
        g gVar = (g) aVar;
        o.l0.h.j g2 = gVar.g();
        i0 i0Var = null;
        int i2 = 0;
        while (true) {
            g2.m(S);
            if (!g2.i()) {
                try {
                    try {
                        try {
                            i0 f3 = gVar.f(S, g2, null);
                            if (i0Var != null) {
                                i0.a R = f3.R();
                                i0.a R2 = i0Var.R();
                                R2.b(null);
                                R.n(R2.c());
                                f3 = R.c();
                            }
                            i0Var = f3;
                            f2 = o.l0.c.a.f(i0Var);
                            b = b(i0Var, f2 != null ? f2.c().q() : null);
                        } catch (IOException e) {
                            if (!d(e, g2, !(e instanceof ConnectionShutdownException), S)) {
                                throw e;
                            }
                        }
                    } catch (RouteException e2) {
                        if (!d(e2.getLastConnectException(), g2, false, S)) {
                            throw e2.getFirstConnectException();
                        }
                    }
                    if (b == null) {
                        if (f2 != null && f2.h()) {
                            g2.o();
                        }
                        return i0Var;
                    }
                    h0 a = b.a();
                    if (a != null && a.i()) {
                        return i0Var;
                    }
                    o.l0.e.f(i0Var.a());
                    if (g2.h()) {
                        f2.e();
                    }
                    i2++;
                    if (i2 > 20) {
                        throw new ProtocolException("Too many follow-up requests: " + i2);
                    }
                    S = b;
                } finally {
                    g2.f();
                }
            } else {
                throw new IOException("Canceled");
            }
        }
    }

    public final g0 b(i0 i0Var, @Nullable k0 k0Var) {
        String L;
        z C;
        Proxy v;
        if (i0Var != null) {
            int d = i0Var.d();
            String g2 = i0Var.V().g();
            if (d == 307 || d == 308) {
                if (!g2.equals("GET") && !g2.equals("HEAD")) {
                    return null;
                }
            } else {
                if (d == 401) {
                    return this.a.c().a(k0Var, i0Var);
                }
                if (d == 503) {
                    if ((i0Var.S() == null || i0Var.S().d() != 503) && f(i0Var, Integer.MAX_VALUE) == 0) {
                        return i0Var.V();
                    }
                    return null;
                }
                if (d == 407) {
                    if (k0Var != null) {
                        v = k0Var.b();
                    } else {
                        v = this.a.v();
                    }
                    if (v.type() == Proxy.Type.HTTP) {
                        return this.a.w().a(k0Var, i0Var);
                    }
                    throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                }
                if (d == 408) {
                    if (!this.a.z()) {
                        return null;
                    }
                    h0 a = i0Var.V().a();
                    if (a != null && a.i()) {
                        return null;
                    }
                    if ((i0Var.S() == null || i0Var.S().d() != 408) && f(i0Var, 0) <= 0) {
                        return i0Var.V();
                    }
                    return null;
                }
                switch (d) {
                    case 300:
                    case 301:
                    case 302:
                    case 303:
                        break;
                    default:
                        return null;
                }
            }
            if (!this.a.m() || (L = i0Var.L(HttpHeaders.Names.LOCATION)) == null || (C = i0Var.V().j().C(L)) == null) {
                return null;
            }
            if (!C.D().equals(i0Var.V().j().D()) && !this.a.n()) {
                return null;
            }
            g0.a h2 = i0Var.V().h();
            if (glide.b(g2)) {
                boolean d2 = glide.d(g2);
                if (glide.c(g2)) {
                    h2.g("GET", null);
                } else {
                    h2.g(g2, d2 ? i0Var.V().a() : null);
                }
                if (!d2) {
                    h2.i(HttpHeaders.Names.TRANSFER_ENCODING);
                    h2.i("Content-Length");
                    h2.i("Content-Type");
                }
            }
            if (!o.l0.e.D(i0Var.V().j(), C)) {
                h2.i("Authorization");
            }
            h2.l(C);
            return h2.b();
        }
        throw new IllegalStateException();
    }

    public final boolean c(IOException iOException, boolean z) {
        if (iOException instanceof ProtocolException) {
            return false;
        }
        return iOException instanceof InterruptedIOException ? (iOException instanceof SocketTimeoutException) && !z : (((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) ? false : true;
    }

    public final boolean d(IOException iOException, o.l0.h.j jVar, boolean z, g0 g0Var) {
        if (this.a.z()) {
            return !(z && e(iOException, g0Var)) && c(iOException, z) && jVar.c();
        }
        return false;
    }

    public final boolean e(IOException iOException, g0 g0Var) {
        h0 a = g0Var.a();
        return (a != null && a.i()) || (iOException instanceof FileNotFoundException);
    }

    public final int f(i0 i0Var, int i2) {
        String L = i0Var.L("Retry-After");
        if (L == null) {
            return i2;
        }
        if (L.matches("\\d+")) {
            return Integer.valueOf(L).intValue();
        }
        return Integer.MAX_VALUE;
    }
}
