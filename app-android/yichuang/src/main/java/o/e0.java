package o;

import io.netty.handler.codec.rtsp.RtspHeaders;
import java.net.Proxy;
import java.net.ProxySelector;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import o.i0;
import o.j;
import o.v;
import o.y;
import okhttp3.Protocol;

/* compiled from: OkHttpClient.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class e0 implements Cloneable, j.a {
    public static final List<Protocol> C = o.l0.e.t(Protocol.HTTP_2, Protocol.HTTP_1_1);
    public static final List<p> D = o.l0.e.t(p.f432g, p.f433h);
    public final int A;
    public final int B;
    public final s a;

    @Nullable
    public final Proxy b;
    public final List<Protocol> c;
    public final List<p> d;
    public final List<a0> e;

    /* renamed from: f, reason: collision with root package name */
    public final List<a0> f222f;

    /* renamed from: g, reason: collision with root package name */
    public final v.b f223g;

    /* renamed from: h, reason: collision with root package name */
    public final ProxySelector f224h;

    /* renamed from: i, reason: collision with root package name */
    public final r f225i;

    /* renamed from: j, reason: collision with root package name */
    @Nullable
    public final h f226j;

    /* renamed from: k, reason: collision with root package name */
    @Nullable
    public final o.l0.g.f f227k;

    /* renamed from: l, reason: collision with root package name */
    public final SocketFactory f228l;

    /* renamed from: m, reason: collision with root package name */
    public final SSLSocketFactory f229m;

    /* renamed from: n, reason: collision with root package name */
    public final o.l0.o.c f230n;

    /* renamed from: o, reason: collision with root package name */
    public final HostnameVerifier f231o;

    /* renamed from: p, reason: collision with root package name */
    public final l f232p;

    /* renamed from: q, reason: collision with root package name */
    public final g f233q;

    /* renamed from: r, reason: collision with root package name */
    public final g f234r;

    /* renamed from: s, reason: collision with root package name */
    public final o f235s;

    /* renamed from: t, reason: collision with root package name */
    public final u f236t;
    public final boolean u;
    public final boolean v;
    public final boolean w;
    public final int x;
    public final int y;
    public final int z;

    /* compiled from: OkHttpClient.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class a extends o.l0.c {
        @Override // o.l0.c
        public void a(y.a aVar, String str) {
            aVar.c(str);
        }

        @Override // o.l0.c
        public void b(y.a aVar, String str, String str2) {
            aVar.d(str, str2);
        }

        @Override // o.l0.c
        public void c(p pVar, SSLSocket sSLSocket, boolean z) {
            pVar.a(sSLSocket, z);
        }

        @Override // o.l0.c
        public int d(i0.a aVar) {
            return aVar.c;
        }

        @Override // o.l0.c
        public boolean e(e eVar, e eVar2) {
            return eVar.d(eVar2);
        }

        @Override // o.l0.c
        @Nullable
        public o.l0.h.d f(i0 i0Var) {
            return i0Var.f280m;
        }

        @Override // o.l0.c
        public void g(i0.a aVar, o.l0.h.d dVar) {
            aVar.k(dVar);
        }

        @Override // o.l0.c
        public o.l0.h.g h(o oVar) {
            return oVar.a;
        }
    }

    /* compiled from: OkHttpClient.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class b {
        public int A;
        public int B;

        @Nullable
        public Proxy b;

        /* renamed from: h, reason: collision with root package name */
        public ProxySelector f239h;

        /* renamed from: i, reason: collision with root package name */
        public r f240i;

        /* renamed from: j, reason: collision with root package name */
        @Nullable
        public h f241j;

        /* renamed from: k, reason: collision with root package name */
        @Nullable
        public o.l0.g.f f242k;

        /* renamed from: l, reason: collision with root package name */
        public SocketFactory f243l;

        /* renamed from: m, reason: collision with root package name */
        @Nullable
        public SSLSocketFactory f244m;

        /* renamed from: n, reason: collision with root package name */
        @Nullable
        public o.l0.o.c f245n;

        /* renamed from: o, reason: collision with root package name */
        public HostnameVerifier f246o;

        /* renamed from: p, reason: collision with root package name */
        public l f247p;

        /* renamed from: q, reason: collision with root package name */
        public g f248q;

        /* renamed from: r, reason: collision with root package name */
        public g f249r;

        /* renamed from: s, reason: collision with root package name */
        public o f250s;

        /* renamed from: t, reason: collision with root package name */
        public u f251t;
        public boolean u;
        public boolean v;
        public boolean w;
        public int x;
        public int y;
        public int z;
        public final List<a0> e = new ArrayList();

        /* renamed from: f, reason: collision with root package name */
        public final List<a0> f237f = new ArrayList();
        public s a = new s();
        public List<Protocol> c = e0.C;
        public List<p> d = e0.D;

        /* renamed from: g, reason: collision with root package name */
        public v.b f238g = v.k(v.a);

        public b() {
            ProxySelector proxySelector = ProxySelector.getDefault();
            this.f239h = proxySelector;
            if (proxySelector == null) {
                this.f239h = new o.l0.n.a();
            }
            this.f240i = r.a;
            this.f243l = SocketFactory.getDefault();
            this.f246o = o.l0.o.d.a_;
            this.f247p = l.c;
            g gVar = g.a;
            this.f248q = gVar;
            this.f249r = gVar;
            this.f250s = new o();
            this.f251t = u.a;
            this.u = true;
            this.v = true;
            this.w = true;
            this.x = 0;
            this.y = 10000;
            this.z = 10000;
            this.A = 10000;
            this.B = 0;
        }

        public b a(a0 a0Var) {
            if (a0Var != null) {
                this.e.add(a0Var);
                return this;
            }
            throw new IllegalArgumentException("interceptor == null");
        }

        public b b(a0 a0Var) {
            if (a0Var != null) {
                this.f237f.add(a0Var);
                return this;
            }
            throw new IllegalArgumentException("interceptor == null");
        }

        public e0 c() {
            return new e0(this);
        }

        public b d(@Nullable h hVar) {
            this.f241j = hVar;
            this.f242k = null;
            return this;
        }

        public b e(long j2, TimeUnit timeUnit) {
            this.y = o.l0.e.d(RtspHeaders.Values.TIMEOUT, j2, timeUnit);
            return this;
        }

        public b f(r rVar) {
            Objects.requireNonNull(rVar, "cookieJar == null");
            this.f240i = rVar;
            return this;
        }

        public b g(s sVar) {
            if (sVar != null) {
                this.a = sVar;
                return this;
            }
            throw new IllegalArgumentException("dispatcher == null");
        }

        public b h(u uVar) {
            Objects.requireNonNull(uVar, "dns == null");
            this.f251t = uVar;
            return this;
        }

        public b i(boolean z) {
            this.v = z;
            return this;
        }

        public b j(List<Protocol> list) {
            ArrayList arrayList = new ArrayList(list);
            Protocol protocol = Protocol.H2_PRIOR_KNOWLEDGE;
            if (!arrayList.contains(protocol) && !arrayList.contains(Protocol.HTTP_1_1)) {
                throw new IllegalArgumentException("protocols must contain h2_prior_knowledge or http/1.1: " + arrayList);
            }
            if (arrayList.contains(protocol) && arrayList.size() > 1) {
                throw new IllegalArgumentException("protocols containing h2_prior_knowledge cannot use other protocols: " + arrayList);
            }
            if (!arrayList.contains(Protocol.HTTP_1_0)) {
                if (!arrayList.contains(null)) {
                    arrayList.remove(Protocol.SPDY_3);
                    this.c = Collections.unmodifiableList(arrayList);
                    return this;
                }
                throw new IllegalArgumentException("protocols must not contain null");
            }
            throw new IllegalArgumentException("protocols must not contain http/1.0: " + arrayList);
        }

        public b k(@Nullable Proxy proxy) {
            this.b = proxy;
            return this;
        }

        public b l(long j2, TimeUnit timeUnit) {
            this.z = o.l0.e.d(RtspHeaders.Values.TIMEOUT, j2, timeUnit);
            return this;
        }

        public b m(boolean z) {
            this.w = z;
            return this;
        }

        public b n(long j2, TimeUnit timeUnit) {
            this.A = o.l0.e.d(RtspHeaders.Values.TIMEOUT, j2, timeUnit);
            return this;
        }
    }

    static {
        o.l0.c.a = new a();
    }

    public e0() {
        this(new b());
    }

    public static SSLSocketFactory s(X509TrustManager x509TrustManager) {
        try {
            SSLContext n2 = o.l0.m.f.l().n();
            n2.init(null, new TrustManager[]{x509TrustManager}, null);
            return n2.getSocketFactory();
        } catch (GeneralSecurityException e) {
            throw new AssertionError("No System TLS", e);
        }
    }

    public SocketFactory A() {
        return this.f228l;
    }

    public SSLSocketFactory B() {
        return this.f229m;
    }

    public int C() {
        return this.A;
    }

    @Override // o.j.a
    public j b(g0 g0Var) {
        return f0.e(this, g0Var, false);
    }

    public g c() {
        return this.f234r;
    }

    public int d() {
        return this.x;
    }

    public l e() {
        return this.f232p;
    }

    public int f() {
        return this.y;
    }

    public o g() {
        return this.f235s;
    }

    public List<p> h() {
        return this.d;
    }

    public r i() {
        return this.f225i;
    }

    public s j() {
        return this.a;
    }

    public u k() {
        return this.f236t;
    }

    public v.b l() {
        return this.f223g;
    }

    public boolean m() {
        return this.v;
    }

    public boolean n() {
        return this.u;
    }

    public HostnameVerifier o() {
        return this.f231o;
    }

    public List<a0> p() {
        return this.e;
    }

    @Nullable
    public o.l0.g.f q() {
        h hVar = this.f226j;
        return hVar != null ? hVar.a : this.f227k;
    }

    public List<a0> r() {
        return this.f222f;
    }

    public int t() {
        return this.B;
    }

    public List<Protocol> u() {
        return this.c;
    }

    @Nullable
    public Proxy v() {
        return this.b;
    }

    public g w() {
        return this.f233q;
    }

    public ProxySelector x() {
        return this.f224h;
    }

    public int y() {
        return this.z;
    }

    public boolean z() {
        return this.w;
    }

    public e0(b bVar) {
        boolean z;
        this.a = bVar.a;
        this.b = bVar.b;
        this.c = bVar.c;
        List<p> list = bVar.d;
        this.d = list;
        this.e = o.l0.e.s(bVar.e);
        this.f222f = o.l0.e.s(bVar.f237f);
        this.f223g = bVar.f238g;
        this.f224h = bVar.f239h;
        this.f225i = bVar.f240i;
        this.f226j = bVar.f241j;
        this.f227k = bVar.f242k;
        this.f228l = bVar.f243l;
        Iterator<p> it = list.iterator();
        loop0: while (true) {
            while (it.hasNext()) {
                z = z || it.next().d();
            }
        }
        SSLSocketFactory sSLSocketFactory = bVar.f244m;
        if (sSLSocketFactory == null && z) {
            X509TrustManager C2 = o.l0.e.C();
            this.f229m = s(C2);
            this.f230n = o.l0.o.c.b(C2);
        } else {
            this.f229m = sSLSocketFactory;
            this.f230n = bVar.f245n;
        }
        if (this.f229m != null) {
            o.l0.m.f.l().f(this.f229m);
        }
        this.f231o = bVar.f246o;
        this.f232p = bVar.f247p.f(this.f230n);
        this.f233q = bVar.f248q;
        this.f234r = bVar.f249r;
        this.f235s = bVar.f250s;
        this.f236t = bVar.f251t;
        this.u = bVar.u;
        this.v = bVar.v;
        this.w = bVar.w;
        this.x = bVar.x;
        this.y = bVar.y;
        this.z = bVar.z;
        this.A = bVar.A;
        this.B = bVar.B;
        if (!this.e.contains(null)) {
            if (this.f222f.contains(null)) {
                throw new IllegalStateException("Null network interceptor: " + this.f222f);
            }
            return;
        }
        throw new IllegalStateException("Null interceptor: " + this.e);
    }
}
