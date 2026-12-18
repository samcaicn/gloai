package com.bytedance.sdk.component.a.b.a_.b_;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.throttle.CongestionController;
import com.bytedance.sdk.component.a.a.l;
import com.bytedance.sdk.component.a.b.a_.e.g;
import com.bytedance.sdk.component.a.b.aa;
import com.bytedance.sdk.component.a.b.ac;
import com.bytedance.sdk.component.a.b.i;
import com.bytedance.sdk.component.a.b.j;
import com.bytedance.sdk.component.a.b.k;
import com.bytedance.sdk.component.a.b.p;
import com.bytedance.sdk.component.a.b.q;
import com.bytedance.sdk.component.a.b.s;
import com.bytedance.sdk.component.a.b.t;
import com.bytedance.sdk.component.a.b.v;
import com.bytedance.sdk.component.a.b.w;
import com.bytedance.sdk.component.a.b.y;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;
import java.lang.ref.Reference;
import java.net.ConnectException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocket;

/* compiled from: RealConnection.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class c extends g.b implements i {
    public boolean a;
    public int b;
    public int c = 1;
    public final List<Reference<g>> d = new ArrayList();
    public long e = Long.MAX_VALUE;
    private final j g;
    private final ac h;
    private Socket i;
    private Socket j;
    private q k;
    private w l;
    private com.bytedance.sdk.component.a.b.a_.e.g m;
    private com.bytedance.sdk.component.a.a.e n;
    private com.bytedance.sdk.component.a.a.d o;

    public c(j jVar, ac acVar) {
        this.g = jVar;
        this.h = acVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00e8 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(int r16, int r17, int r18, boolean r19, com.bytedance.sdk.component.a.b.e r20, com.bytedance.sdk.component.a.b.p r21) {
        /*
            Method dump skipped, instructions count: 314
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.a.b.a_.b_.c.a(int, int, int, boolean, com.bytedance.sdk.component.a.b.e, com.bytedance.sdk.component.a.b.p):void");
    }

    private void a(int i, int i2, int i3, com.bytedance.sdk.component.a.b.e eVar, p pVar) throws IOException {
        com.bytedance.sdk.component.a.b.e eVar2 = (com.bytedance.sdk.component.a.b.e) ZeusTransformUtils.wrapperContextForParams(eVar, com.bytedance.sdk.component.a.b.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        y f = f();
        s a = glide.a();
        for (int i4 = 0; i4 < 21; i4++) {
            a(i, i2, eVar2, pVar);
            f = a(i2, i3, f, a);
            if (f == null) {
                return;
            }
            com.bytedance.sdk.component.a.b.a_.c_.a(this.i);
            this.i = null;
            this.o = null;
            this.n = null;
            pVar.a(eVar2, this.h.c(), this.h.b(), null);
        }
    }

    private void a(int i, int i2, com.bytedance.sdk.component.a.b.e eVar, p pVar) throws IOException {
        com.bytedance.sdk.component.a.b.e eVar2 = (com.bytedance.sdk.component.a.b.e) ZeusTransformUtils.wrapperContextForParams(eVar, com.bytedance.sdk.component.a.b.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Proxy b = this.h.b();
        this.i = (b.type() == Proxy.Type.DIRECT || b.type() == Proxy.Type.HTTP) ? this.h.a().c().createSocket() : new Socket(b);
        pVar.a(eVar2, this.h.c(), b);
        this.i.setSoTimeout(i2);
        try {
            com.bytedance.sdk.component.a.b.a_.g.e.b().a(this.i, this.h.c(), i);
            try {
                this.n = l.a(l.b(this.i));
                this.o = l.a(l.a(this.i));
            } catch (NullPointerException e) {
                if ("throw with null exception".equals(e.getMessage())) {
                    throw new IOException(e);
                }
            }
        } catch (ConnectException e2) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.h.c());
            connectException.initCause(e2);
            throw connectException;
        }
    }

    private void a(b bVar, com.bytedance.sdk.component.a.b.e eVar, p pVar) throws IOException {
        com.bytedance.sdk.component.a.b.e eVar2 = (com.bytedance.sdk.component.a.b.e) ZeusTransformUtils.wrapperContextForParams(eVar, com.bytedance.sdk.component.a.b.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.h.a().i() == null) {
            this.l = w.HTTP_1_1;
            this.j = this.i;
            return;
        }
        pVar.b(eVar2);
        a(bVar);
        pVar.a(eVar2, this.k);
        if (this.l == w.HTTP_2) {
            this.j.setSoTimeout(0);
            com.bytedance.sdk.component.a.b.a_.e.g a = new g.a(true).a(this.j, this.h.a().a().g(), this.n, this.o).a(this).a();
            this.m = a;
            a.c();
        }
    }

    private void a(b bVar) throws IOException {
        SSLSocket sSLSocket;
        com.bytedance.sdk.component.a.b.a a = this.h.a();
        SSLSocket sSLSocket2 = null;
        try {
            try {
                sSLSocket = (SSLSocket) ZeusTransformUtils.preCheckCast(a.i().createSocket(this.i, a.a().g(), a.a().h(), true), SSLSocket.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            } catch (AssertionError e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            k a2 = bVar.a(sSLSocket);
            if (a2.d()) {
                com.bytedance.sdk.component.a.b.a_.g.e.b().a(sSLSocket, a.a().g(), a.e());
            }
            sSLSocket.startHandshake();
            q a3 = q.a(sSLSocket.getSession());
            if (!a.j().verify(a.a().g(), sSLSocket.getSession())) {
                X509Certificate x509Certificate = (X509Certificate) ZeusTransformUtils.preCheckCast(a3.c().get(0), X509Certificate.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                throw new SSLPeerUnverifiedException("Hostname " + a.a().g() + " not verified:\n    certificate: " + com.bytedance.sdk.component.a.b.g.a((Certificate) x509Certificate) + "\n    DN: " + x509Certificate.getSubjectDN().getName() + "\n    subjectAltNames: " + com.bytedance.sdk.component.a.b.a_.i.e.a(x509Certificate));
            }
            a.k().a(a.a().g(), a3.c());
            String a4 = a2.d() ? com.bytedance.sdk.component.a.b.a_.g.e.b().a(sSLSocket) : null;
            this.j = sSLSocket;
            this.n = l.a(l.b(sSLSocket));
            this.o = l.a(l.a(this.j));
            this.k = a3;
            this.l = a4 != null ? w.a(a4) : w.HTTP_1_1;
            if (sSLSocket != null) {
                com.bytedance.sdk.component.a.b.a_.g.e.b().b(sSLSocket);
            }
        } catch (AssertionError e2) {
            e = e2;
            if (!com.bytedance.sdk.component.a.b.a_.c_.a(e)) {
                throw e;
            }
            throw new IOException(e);
        } catch (Throwable th2) {
            th = th2;
            sSLSocket2 = sSLSocket;
            if (sSLSocket2 != null) {
                com.bytedance.sdk.component.a.b.a_.g.e.b().b(sSLSocket2);
            }
            com.bytedance.sdk.component.a.b.a_.c_.a((Socket) sSLSocket2);
            throw th;
        }
    }

    private y a(int i, int i2, y yVar, s sVar) throws IOException {
        String str = "CONNECT " + com.bytedance.sdk.component.a.b.a_.c_.a(sVar, true) + " HTTP/1.1";
        while (true) {
            com.bytedance.sdk.component.a.b.a_.d_.a aVar = new com.bytedance.sdk.component.a.b.a_.d_.a(null, null, this.n, this.o);
            this.n.a().a(i, TimeUnit.MILLISECONDS);
            this.o.a().a(i2, TimeUnit.MILLISECONDS);
            aVar.a(yVar.c(), str);
            aVar.b();
            aa a = aVar.a(false).a(yVar).a();
            long a2 = com.bytedance.sdk.component.a.b.a_.c_.e.a(a);
            if (a2 == -1) {
                a2 = 0;
            }
            com.bytedance.sdk.component.a.a.s b = aVar.b(a2);
            com.bytedance.sdk.component.a.b.a_.c_.b(b, CongestionController.MAX_REQUEST_FREQUENCY_REALTIME, TimeUnit.MILLISECONDS);
            b.close();
            int c = a.c();
            if (c == 200) {
                if (this.n.c().e() && this.o.c().e()) {
                    return null;
                }
                throw new IOException("TLS tunnel buffered too many bytes!");
            }
            if (c == 407) {
                y a3 = this.h.a().d().a(this.h, a);
                if (a3 == null) {
                    throw new IOException("Failed to authenticate with proxy");
                }
                if ("close".equalsIgnoreCase(a.a("Connection"))) {
                    return a3;
                }
                yVar = a3;
            } else {
                throw new IOException("Unexpected response code for CONNECT: " + a.c());
            }
        }
    }

    private y f() {
        return new y.a().a(this.h.a().a()).a("Host", com.bytedance.sdk.component.a.b.a_.c_.a(this.h.a().a(), true)).a("Proxy-Connection", "Keep-Alive").a("User-Agent", com.bytedance.sdk.component.a.b.a_.d_.a()).b();
    }

    public boolean a(com.bytedance.sdk.component.a.b.a aVar, ac acVar) {
        if (this.d.size() >= this.c || this.a || !com.bytedance.sdk.component.a.b.a_.a_.a.a(this.h.a(), aVar)) {
            return false;
        }
        if (aVar.a().g().equals(a().a().a().g())) {
            return true;
        }
        if (this.m == null || acVar == null || acVar.b().type() != Proxy.Type.DIRECT || this.h.b().type() != Proxy.Type.DIRECT || !this.h.c().equals(acVar.c()) || acVar.a().j() != com.bytedance.sdk.component.a.b.a_.i.e.a || !a(aVar.a())) {
            return false;
        }
        try {
            aVar.k().a(aVar.a().g(), c().c());
            return true;
        } catch (SSLPeerUnverifiedException unused) {
            return false;
        }
    }

    public boolean a(s sVar) {
        if (sVar.h() != this.h.a().a().h()) {
            return false;
        }
        if (sVar.g().equals(this.h.a().a().g())) {
            return true;
        }
        return this.k != null && com.bytedance.sdk.component.a.b.a_.i.e.a.a(sVar.g(), (X509Certificate) ZeusTransformUtils.preCheckCast(this.k.c().get(0), X509Certificate.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public com.bytedance.sdk.component.a.b.a_.c_.c a(v vVar, t.a aVar, g gVar) throws SocketException {
        t.a aVar2 = (t.a) ZeusTransformUtils.wrapperContextForParams(aVar, t.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.bytedance.sdk.component.a.b.a_.e.g gVar2 = this.m;
        if (gVar2 != null) {
            return new com.bytedance.sdk.component.a.b.a_.e.f(vVar, aVar2, gVar, gVar2);
        }
        this.j.setSoTimeout(aVar2.c());
        this.n.a().a(aVar2.c(), TimeUnit.MILLISECONDS);
        this.o.a().a(aVar2.d(), TimeUnit.MILLISECONDS);
        return new com.bytedance.sdk.component.a.b.a_.d_.a(vVar, gVar, this.n, this.o);
    }

    @Override // com.bytedance.sdk.component.a.b.i
    public ac a() {
        return this.h;
    }

    public Socket b() {
        return this.j;
    }

    public boolean a(boolean z) {
        if (this.j.isClosed() || this.j.isInputShutdown() || this.j.isOutputShutdown()) {
            return false;
        }
        if (this.m != null) {
            return !r0.d();
        }
        if (z) {
            try {
                int soTimeout = this.j.getSoTimeout();
                try {
                    this.j.setSoTimeout(1);
                    return !this.n.e();
                } finally {
                    this.j.setSoTimeout(soTimeout);
                }
            } catch (SocketTimeoutException unused) {
            } catch (IOException unused2) {
                return false;
            }
        }
        return true;
    }

    @Override // com.bytedance.sdk.component.a.b.a_.e.g.b
    public void a(com.bytedance.sdk.component.a.b.a_.e.i iVar) throws IOException {
        iVar.a(com.bytedance.sdk.component.a.b.a_.e.b.REFUSED_STREAM);
    }

    @Override // com.bytedance.sdk.component.a.b.a_.e.g.b
    public void a(com.bytedance.sdk.component.a.b.a_.e.g gVar) {
        synchronized (this.g) {
            this.c = gVar.a();
        }
    }

    public q c() {
        return this.k;
    }

    public boolean d() {
        return this.m != null;
    }

    public w e() {
        return this.l;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Connection{");
        sb.append(this.h.a().a().g());
        sb.append(":");
        sb.append(this.h.a().a().h());
        sb.append(", proxy=");
        sb.append(this.h.b());
        sb.append(" hostAddress=");
        sb.append(this.h.c());
        sb.append(" cipherSuite=");
        q qVar = this.k;
        sb.append(qVar != null ? qVar.b() : "none");
        sb.append(" protocol=");
        sb.append(this.l);
        sb.append('}');
        return sb.toString();
    }
}
