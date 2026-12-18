package o.l0.h;

import java.io.IOException;
import java.lang.ref.Reference;
import java.net.ConnectException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import o.a0;
import o.e0;
import o.g0;
import o.i0;
import o.k0;
import o.l;
import o.l0.k.d;
import o.n;
import o.p;
import o.v;
import o.x;
import o.z;
import okhttp3.Protocol;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.StreamResetException;
import p.k;
import p.s;

/* compiled from: RealConnection.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class f extends d.j implements n {
    public final g b;
    public final k0 c;
    public Socket d;
    public Socket e;

    /* renamed from: f, reason: collision with root package name */
    public x f329f;

    /* renamed from: g, reason: collision with root package name */
    public Protocol f330g;

    /* renamed from: h, reason: collision with root package name */
    public o.l0.k.d f331h;

    /* renamed from: i, reason: collision with root package name */
    public p.e f332i;

    /* renamed from: j, reason: collision with root package name */
    public p.d f333j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f334k;

    /* renamed from: l, reason: collision with root package name */
    public int f335l;

    /* renamed from: m, reason: collision with root package name */
    public int f336m;

    /* renamed from: n, reason: collision with root package name */
    public int f337n;

    /* renamed from: o, reason: collision with root package name */
    public int f338o = 1;

    /* renamed from: p, reason: collision with root package name */
    public final List<Reference<j>> f339p = new ArrayList();

    /* renamed from: q, reason: collision with root package name */
    public long f340q = Long.MAX_VALUE;

    public f(g gVar, k0 k0Var) {
        this.b = gVar;
        this.c = k0Var;
    }

    @Override // o.l0.k.d.j
    public void a(o.l0.k.d dVar) {
        synchronized (this.b) {
            this.f338o = dVar.W();
        }
    }

    @Override // o.l0.k.d.j
    public void b(o.l0.k.g gVar) {
        gVar.d(ErrorCode.REFUSED_STREAM, null);
    }

    public void c() {
        o.l0.e.g(this.d);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00f4 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0142 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0135  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void d(int r17, int r18, int r19, int r20, boolean r21, o.j r22, o.v r23) {
        /*
            Method dump skipped, instructions count: 344
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o.l0.h.f.d(int, int, int, int, boolean, o.j, o.v):void");
    }

    public final void e(int i2, int i3, o.j jVar, v vVar) {
        Socket createSocket;
        Proxy b = this.c.b();
        o.e a = this.c.a();
        if (b.type() != Proxy.Type.DIRECT && b.type() != Proxy.Type.HTTP) {
            createSocket = new Socket(b);
        } else {
            createSocket = a.j().createSocket();
        }
        this.d = createSocket;
        vVar.f(jVar, this.c.d(), b);
        this.d.setSoTimeout(i3);
        try {
            o.l0.m.f.l().h(this.d, this.c.d(), i2);
            try {
                this.f332i = k.d(k.m(this.d));
                this.f333j = k.c(k.i(this.d));
            } catch (NullPointerException e) {
                if ("throw with null exception".equals(e.getMessage())) {
                    throw new IOException(e);
                }
            }
        } catch (ConnectException e2) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.c.d());
            connectException.initCause(e2);
            throw connectException;
        }
    }

    public final void f(c cVar) {
        SSLSocket sSLSocket;
        Protocol protocol;
        o.e a = this.c.a();
        SSLSocket sSLSocket2 = null;
        try {
            try {
                sSLSocket = (SSLSocket) a.k().createSocket(this.d, a.l().m(), a.l().y(), true);
            } catch (AssertionError e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            p a2 = cVar.a(sSLSocket);
            if (a2.f()) {
                o.l0.m.f.l().g(sSLSocket, a.l().m(), a.f());
            }
            sSLSocket.startHandshake();
            SSLSession session = sSLSocket.getSession();
            x b = x.b(session);
            if (!a.e().verify(a.l().m(), session)) {
                List<Certificate> f2 = b.f();
                if (!f2.isEmpty()) {
                    X509Certificate x509Certificate = (X509Certificate) f2.get(0);
                    throw new SSLPeerUnverifiedException("Hostname " + a.l().m() + " not verified:\n    certificate: " + l.c(x509Certificate) + "\n    DN: " + x509Certificate.getSubjectDN().getName() + "\n    subjectAltNames: " + o.l0.o.d.a(x509Certificate));
                }
                throw new SSLPeerUnverifiedException("Hostname " + a.l().m() + " not verified (no certificates)");
            }
            a.a().a(a.l().m(), b.f());
            String o2 = a2.f() ? o.l0.m.f.l().o(sSLSocket) : null;
            this.e = sSLSocket;
            this.f332i = k.d(k.m(sSLSocket));
            this.f333j = k.c(k.i(this.e));
            this.f329f = b;
            if (o2 != null) {
                protocol = Protocol.get(o2);
            } else {
                protocol = Protocol.HTTP_1_1;
            }
            this.f330g = protocol;
            if (sSLSocket != null) {
                o.l0.m.f.l().a(sSLSocket);
            }
        } catch (AssertionError e2) {
            e = e2;
            if (!o.l0.e.z(e)) {
                throw e;
            }
            throw new IOException(e);
        } catch (Throwable th2) {
            th = th2;
            sSLSocket2 = sSLSocket;
            if (sSLSocket2 != null) {
                o.l0.m.f.l().a(sSLSocket2);
            }
            o.l0.e.g(sSLSocket2);
            throw th;
        }
    }

    public final void g(int i2, int i3, int i4, o.j jVar, v vVar) {
        g0 i5 = i();
        z j2 = i5.j();
        for (int i6 = 0; i6 < 21; i6++) {
            e(i2, i3, jVar, vVar);
            i5 = h(i3, i4, i5, j2);
            if (i5 == null) {
                return;
            }
            o.l0.e.g(this.d);
            this.d = null;
            this.f333j = null;
            this.f332i = null;
            vVar.d(jVar, this.c.d(), this.c.b(), null);
        }
    }

    public final g0 h(int i2, int i3, g0 g0Var, z zVar) {
        String str = "CONNECT " + o.l0.e.r(zVar, true) + " HTTP/1.1";
        while (true) {
            p.e eVar = this.f332i;
            o.l0.j.a aVar = new o.l0.j.a(null, null, eVar, this.f333j);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            eVar.e().g(i2, timeUnit);
            this.f333j.e().g(i3, timeUnit);
            aVar.A(g0Var.e(), str);
            aVar.a();
            i0.a d = aVar.d(false);
            d.r(g0Var);
            i0 c = d.c();
            aVar.z(c);
            int d2 = c.d();
            if (d2 == 200) {
                if (this.f332i.getBuffer().m() && this.f333j.buffer().m()) {
                    return null;
                }
                throw new IOException("TLS tunnel buffered too many bytes!");
            }
            if (d2 == 407) {
                g0 a = this.c.a().h().a(this.c, c);
                if (a != null) {
                    if ("close".equalsIgnoreCase(c.L("Connection"))) {
                        return a;
                    }
                    g0Var = a;
                } else {
                    throw new IOException("Failed to authenticate with proxy");
                }
            } else {
                throw new IOException("Unexpected response code for CONNECT: " + c.d());
            }
        }
    }

    public final g0 i() {
        g0.a aVar = new g0.a();
        aVar.l(this.c.a().l());
        aVar.g("CONNECT", null);
        aVar.e("Host", o.l0.e.r(this.c.a().l(), true));
        aVar.e("Proxy-Connection", "Keep-Alive");
        aVar.e("User-Agent", o.l0.f.a());
        g0 b = aVar.b();
        i0.a aVar2 = new i0.a();
        aVar2.r(b);
        aVar2.o(Protocol.HTTP_1_1);
        aVar2.g(407);
        aVar2.l("Preemptive Authenticate");
        aVar2.b(o.l0.e.d);
        aVar2.s(-1L);
        aVar2.p(-1L);
        aVar2.i("Proxy-Authenticate", "OkHttp-Preemptive");
        g0 a = this.c.a().h().a(this.c, aVar2.c());
        return a != null ? a : b;
    }

    public final void j(c cVar, int i2, o.j jVar, v vVar) {
        if (this.c.a().k() == null) {
            List<Protocol> f2 = this.c.a().f();
            Protocol protocol = Protocol.H2_PRIOR_KNOWLEDGE;
            if (f2.contains(protocol)) {
                this.e = this.d;
                this.f330g = protocol;
                t(i2);
                return;
            } else {
                this.e = this.d;
                this.f330g = Protocol.HTTP_1_1;
                return;
            }
        }
        vVar.x(jVar);
        f(cVar);
        vVar.w(jVar, this.f329f);
        if (this.f330g == Protocol.HTTP_2) {
            t(i2);
        }
    }

    public x k() {
        return this.f329f;
    }

    public boolean l(o.e eVar, @Nullable List<k0> list) {
        if (this.f339p.size() >= this.f338o || this.f334k || !o.l0.c.a.e(this.c.a(), eVar)) {
            return false;
        }
        if (eVar.l().m().equals(q().a().l().m())) {
            return true;
        }
        if (this.f331h == null || list == null || !r(list) || eVar.e() != o.l0.o.d.a || !u(eVar.l())) {
            return false;
        }
        try {
            eVar.a().a(eVar.l().m(), k().f());
            return true;
        } catch (SSLPeerUnverifiedException unused) {
            return false;
        }
    }

    public boolean m(boolean z) {
        if (this.e.isClosed() || this.e.isInputShutdown() || this.e.isOutputShutdown()) {
            return false;
        }
        o.l0.k.d dVar = this.f331h;
        if (dVar != null) {
            return dVar.V(System.nanoTime());
        }
        if (z) {
            try {
                int soTimeout = this.e.getSoTimeout();
                try {
                    this.e.setSoTimeout(1);
                    return !this.f332i.m();
                } finally {
                    this.e.setSoTimeout(soTimeout);
                }
            } catch (SocketTimeoutException unused) {
            } catch (IOException unused2) {
                return false;
            }
        }
        return true;
    }

    public boolean n() {
        return this.f331h != null;
    }

    public o.l0.i.c o(e0 e0Var, a0.a aVar) {
        if (this.f331h != null) {
            return new o.l0.k.e(e0Var, this, aVar, this.f331h);
        }
        this.e.setSoTimeout(aVar.a());
        s e = this.f332i.e();
        long a = aVar.a();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        e.g(a, timeUnit);
        this.f333j.e().g(aVar.b(), timeUnit);
        return new o.l0.j.a(e0Var, this, this.f332i, this.f333j);
    }

    public void p() {
        synchronized (this.b) {
            this.f334k = true;
        }
    }

    public k0 q() {
        return this.c;
    }

    public final boolean r(List<k0> list) {
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            k0 k0Var = list.get(i2);
            if (k0Var.b().type() == Proxy.Type.DIRECT && this.c.b().type() == Proxy.Type.DIRECT && this.c.d().equals(k0Var.d())) {
                return true;
            }
        }
        return false;
    }

    public Socket s() {
        return this.e;
    }

    public final void t(int i2) {
        this.e.setSoTimeout(0);
        d.h hVar = new d.h(true);
        hVar.d(this.e, this.c.a().l().m(), this.f332i, this.f333j);
        hVar.b(this);
        hVar.c(i2);
        o.l0.k.d a = hVar.a();
        this.f331h = a;
        a.i0();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Connection{");
        sb.append(this.c.a().l().m());
        sb.append(":");
        sb.append(this.c.a().l().y());
        sb.append(", proxy=");
        sb.append(this.c.b());
        sb.append(" hostAddress=");
        sb.append(this.c.d());
        sb.append(" cipherSuite=");
        x xVar = this.f329f;
        sb.append(xVar != null ? xVar.a() : "none");
        sb.append(" protocol=");
        sb.append(this.f330g);
        sb.append('}');
        return sb.toString();
    }

    public boolean u(z zVar) {
        if (zVar.y() != this.c.a().l().y()) {
            return false;
        }
        if (zVar.m().equals(this.c.a().l().m())) {
            return true;
        }
        return this.f329f != null && o.l0.o.d.a_.c(zVar.m(), (X509Certificate) this.f329f.f().get(0));
    }

    public void v(@Nullable IOException iOException) {
        synchronized (this.b) {
            if (iOException instanceof StreamResetException) {
                ErrorCode errorCode = ((StreamResetException) iOException).errorCode;
                if (errorCode == ErrorCode.REFUSED_STREAM) {
                    int i2 = this.f337n + 1;
                    this.f337n = i2;
                    if (i2 > 1) {
                        this.f334k = true;
                        this.f335l++;
                    }
                } else if (errorCode != ErrorCode.CANCEL) {
                    this.f334k = true;
                    this.f335l++;
                }
            } else if (!n() || (iOException instanceof ConnectionShutdownException)) {
                this.f334k = true;
                if (this.f336m == 0) {
                    if (iOException != null) {
                        this.b.b(this.c, iOException);
                    }
                    this.f335l++;
                }
            }
        }
    }
}
