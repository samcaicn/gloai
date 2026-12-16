package com.bytedance.sdk.component.a.b.a.c;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.frameworks.baselib.network.http.util.HttpStatus;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.bytedance.sdk.component.a.b.aa;
import com.bytedance.sdk.component.a.b.ab;
import com.bytedance.sdk.component.a.b.ac;
import com.bytedance.sdk.component.a.b.p;
import com.bytedance.sdk.component.a.b.s;
import com.bytedance.sdk.component.a.b.t;
import com.bytedance.sdk.component.a.b.v;
import com.bytedance.sdk.component.a.b.y;
import com.bytedance.sdk.component.a.b.z;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.HttpRetryException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocketFactory;

/* compiled from: RetryAndFollowUpInterceptor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class j implements t {
    private final v a;
    private final boolean b;
    private com.bytedance.sdk.component.a.b.a.b.g c;
    private Object d;
    private volatile boolean e;

    public j(v vVar, boolean z) {
        this.a = vVar;
        this.b = z;
    }

    public boolean a() {
        return this.e;
    }

    public void a(Object obj) {
        this.d = obj;
    }

    @Override // com.bytedance.sdk.component.a.b.t
    public aa a(t.a aVar) throws IOException {
        aa a;
        y a2;
        t.a aVar2 = (t.a) ZeusTransformUtils.wrapperContextForParams(aVar, t.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        y a3 = aVar2.a();
        g gVar = (g) ZeusTransformUtils.preCheckCast(aVar2, g.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.bytedance.sdk.component.a.b.e call = gVar.call();
        p h = gVar.h();
        this.c = new com.bytedance.sdk.component.a.b.a.b.g(this.a.o(), a(a3.a()), call, h, this.d);
        aa aaVar = null;
        int i = 0;
        while (!this.e) {
            try {
                try {
                    try {
                        a = gVar.a(a3, this.c, null, null);
                        if (aaVar != null) {
                            a = a.i().c(aaVar.i().a((ab) null).a()).a();
                        }
                        a2 = a(a);
                    } catch (com.bytedance.sdk.component.a.b.a.b.e e) {
                        if (!a(e.a(), false, a3)) {
                            throw e.a();
                        }
                    }
                } catch (IOException e2) {
                    if (!a(e2, !ZeusTransformUtils.instanceOf(e2, com.bytedance.sdk.component.a.b.a.e.a.class), a3)) {
                        throw e2;
                    }
                }
                if (a2 == null) {
                    if (!this.b) {
                        this.c.c();
                    }
                    return a;
                }
                com.bytedance.sdk.component.a.b.a.c.a(a.h());
                int i2 = i + 1;
                if (i2 > 20) {
                    this.c.c();
                    throw new ProtocolException("Too many follow-up requests: " + i2);
                }
                if (ZeusTransformUtils.instanceOf(a2.d(), l.class)) {
                    this.c.c();
                    throw new HttpRetryException("Cannot retry streamed HTTP body", a.c());
                }
                if (!a(a, a2.a())) {
                    this.c.c();
                    this.c = new com.bytedance.sdk.component.a.b.a.b.g(this.a.o(), a(a2.a()), call, h, this.d);
                } else if (this.c.a() != null) {
                    throw new IllegalStateException("Closing the body of " + a + " didn't close its backing stream. Bad interceptor?");
                }
                aaVar = a;
                a3 = a2;
                i = i2;
            } catch (Throwable th) {
                this.c.a((IOException) null);
                this.c.c();
                throw th;
            }
        }
        this.c.c();
        throw new IOException("Canceled");
    }

    private com.bytedance.sdk.component.a.b.a a(s sVar) {
        SSLSocketFactory sSLSocketFactory;
        HostnameVerifier hostnameVerifier;
        com.bytedance.sdk.component.a.b.g gVar;
        if (sVar.d()) {
            SSLSocketFactory j = this.a.j();
            hostnameVerifier = this.a.k();
            sSLSocketFactory = j;
            gVar = this.a.l();
        } else {
            sSLSocketFactory = null;
            hostnameVerifier = null;
            gVar = null;
        }
        return new com.bytedance.sdk.component.a.b.a(sVar.g(), sVar.h(), this.a.h(), this.a.i(), sSLSocketFactory, hostnameVerifier, gVar, this.a.n(), this.a.d(), this.a.t(), this.a.u(), this.a.e());
    }

    private boolean a(IOException iOException, boolean z, y yVar) {
        this.c.a(iOException);
        if (this.a.r()) {
            return !(z && ZeusTransformUtils.instanceOf(yVar.d(), l.class)) && a(iOException, z) && this.c.e();
        }
        return false;
    }

    private boolean a(IOException iOException, boolean z) {
        if (ZeusTransformUtils.instanceOf(iOException, ProtocolException.class)) {
            return false;
        }
        return ZeusTransformUtils.instanceOf(iOException, InterruptedIOException.class) ? ZeusTransformUtils.instanceOf(iOException, SocketTimeoutException.class) && !z : ((ZeusTransformUtils.instanceOf(iOException, SSLHandshakeException.class) && ZeusTransformUtils.instanceOf(iOException.getCause(), CertificateException.class)) || ZeusTransformUtils.instanceOf(iOException, SSLPeerUnverifiedException.class)) ? false : true;
    }

    private y a(aa aaVar) throws IOException {
        String a;
        s c;
        Proxy d;
        if (aaVar == null) {
            throw new IllegalStateException();
        }
        com.bytedance.sdk.component.a.b.a.b.c b = this.c.b();
        ac a2 = b != null ? b.a() : null;
        int c2 = aaVar.c();
        String b2 = aaVar.a().b();
        if (c2 == 307 || c2 == 308) {
            if (!b2.equals("GET") && !b2.equals("HEAD")) {
                return null;
            }
        } else {
            if (c2 == 401) {
                return this.a.m().a(a2, aaVar);
            }
            if (c2 == 407) {
                if (a2 != null) {
                    d = a2.b();
                } else {
                    d = this.a.d();
                }
                if (d.type() != Proxy.Type.HTTP) {
                    throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                }
                return this.a.n().a(a2, aaVar);
            }
            if (c2 == 408) {
                if (!this.a.r() || ZeusTransformUtils.instanceOf(aaVar.a().d(), l.class)) {
                    return null;
                }
                if (aaVar.k() == null || aaVar.k().c() != 408) {
                    return aaVar.a();
                }
                return null;
            }
            switch (c2) {
                case 300:
                case HttpStatus.SC_MOVED_PERMANENTLY /* 301 */:
                case HttpStatus.SC_MOVED_TEMPORARILY /* 302 */:
                case HttpStatus.SC_SEE_OTHER /* 303 */:
                    break;
                default:
                    return null;
            }
        }
        if (!this.a.q() || (a = aaVar.a("Location")) == null || (c = aaVar.a().a().c(a)) == null) {
            return null;
        }
        if (!c.c().equals(aaVar.a().a().c()) && !this.a.p()) {
            return null;
        }
        y.a e = aaVar.a().e();
        if (f.c(b2)) {
            boolean d2 = f.d(b2);
            if (f.e(b2)) {
                e.a("GET", (z) null);
            } else {
                e.a(b2, d2 ? aaVar.a().d() : null);
            }
            if (!d2) {
                e.b("Transfer-Encoding");
                e.b("Content-Length");
                e.b(UrlUtils.CONTENT_TYPE);
            }
        }
        if (!a(aaVar, c)) {
            e.b("Authorization");
        }
        return e.a(c).b();
    }

    private boolean a(aa aaVar, s sVar) {
        s a = aaVar.a().a();
        return a.g().equals(sVar.g()) && a.h() == sVar.h() && a.c().equals(sVar.c());
    }
}
