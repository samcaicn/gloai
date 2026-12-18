package glide;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import glide.ac;
import glide.p;
import glide.s_;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.Socket;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

/* compiled from: OkHttpClient.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class x implements Cloneable {
    static final List<y> a = glide.a_.c_.a(y.HTTP_2, y.HTTP_1_1);
    static final List<k> b = glide.a_.c_.a(k.a, k.c);
    final int A;
    final int B;
    final int C;
    final n c;

    /* renamed from: d, reason: collision with root package name */
    @Nullable
    final Proxy f1602d;

    /* renamed from: e, reason: collision with root package name */
    final List<y> f1603e;

    /* renamed from: f, reason: collision with root package name */
    final List<k> f1604f;

    /* renamed from: g, reason: collision with root package name */
    final List<u> f1605g;
    final List<u> h;
    final p.a i;
    final ProxySelector j;
    final m k;

    @Nullable
    final c l;

    @Nullable
    final glide.a_.a_.f m;
    final SocketFactory n;

    @Nullable
    final SSLSocketFactory o;

    @Nullable
    final glide.a_.i.c p;
    final HostnameVerifier q;
    final g r;
    final b s;
    final b t;
    final j u;
    final o v;
    final boolean w;
    final boolean x;
    final boolean y;
    final int z;

    static {
        glide.a_.a_.a = new glide.a_.a() { // from class: glide.x_.1
            @Override // glide.a_.a
            public void a(s.a aVar, String str) {
                aVar.a(str);
            }

            @Override // glide.a_.a
            public void a(s.a aVar, String str, String str2) {
                aVar.b(str, str2);
            }

            @Override // glide.a_.a
            public boolean a(j jVar, glide.a_.b_.c cVar) {
                return jVar.b(cVar);
            }

            @Override // glide.a_.a
            public glide.a_.b_.c a(j jVar, glide.a aVar, glide.a_.b_.g gVar, ae aeVar) {
                return jVar.a(aVar, gVar, aeVar);
            }

            @Override // glide.a_.a
            public boolean a(glide.a aVar, glide.a aVar2) {
                return aVar.a(aVar2);
            }

            @Override // glide.a_.a
            public Socket a(j jVar, glide.a aVar, glide.a_.b_.g gVar) {
                return jVar.a(aVar, gVar);
            }

            @Override // glide.a_.a
            public void b(j jVar, glide.a_.b_.c cVar) {
                jVar.a(cVar);
            }

            @Override // glide.a_.a
            public glide.a_.b_.d a(j jVar) {
                return jVar.a;
            }

            @Override // glide.a_.a
            public int a(ac.a aVar) {
                return aVar.c;
            }

            @Override // glide.a_.a
            public void a(k kVar, SSLSocket sSLSocket, boolean z) {
                kVar.a(sSLSocket, z);
            }

            @Override // glide.a_.a
            public glide.a_.b_.g a(e eVar) {
                return ((z) ZeusTransformUtils.preCheckCast((e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, "com.byted.broadcast.lite"), z.class, "com.byted.broadcast.lite")).g();
            }

            @Override // glide.a_.a
            public e a(x xVar, aa aaVar) {
                return z.a(xVar, aaVar, true);
            }
        };
    }

    public x() {
        this(new a());
    }

    x(a aVar) {
        boolean z;
        this.c = aVar.a;
        this.f1602d = aVar.b;
        this.f1603e = aVar.c;
        List<k> list = aVar.f1606d;
        this.f1604f = list;
        this.f1605g = glide.a_.c_.a(aVar.f1607e);
        this.h = glide.a_.c_.a(aVar.f1608f);
        this.i = aVar.f1609g;
        this.j = aVar.h;
        this.k = aVar.i;
        this.l = aVar.j;
        this.m = aVar.k;
        this.n = aVar.l;
        Iterator<k> it = list.iterator();
        loop0: while (true) {
            while (it.hasNext()) {
                z = z || ((k) ZeusTransformUtils.preCheckCast(it.next(), k.class, "com.byted.broadcast.lite")).a();
            }
        }
        if (aVar.m != null || !z) {
            this.o = aVar.m;
            this.p = aVar.n;
        } else {
            X509TrustManager A = A();
            this.o = a(A);
            this.p = glide.a_.i.c.a(A);
        }
        this.q = aVar.o;
        this.r = aVar.p.a(this.p);
        this.s = aVar.q;
        this.t = aVar.r;
        this.u = aVar.s;
        this.v = aVar.t;
        this.w = aVar.u;
        this.x = aVar.v;
        this.y = aVar.w;
        this.z = aVar.x;
        this.A = aVar.y;
        this.B = aVar.z;
        this.C = aVar.A;
        if (this.f1605g.contains(null)) {
            throw new IllegalStateException("Null interceptor: " + this.f1605g);
        }
        if (this.h.contains(null)) {
            throw new IllegalStateException("Null network interceptor: " + this.h);
        }
    }

    private X509TrustManager A() {
        try {
            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            trustManagerFactory.init((KeyStore) ZeusTransformUtils.preCheckCast(null, KeyStore.class, "com.byted.broadcast.lite"));
            TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
            if (trustManagers.length != 1 || !ZeusTransformUtils.instanceOf(trustManagers[0], X509TrustManager.class)) {
                throw new IllegalStateException("Unexpected default trust managers:" + Arrays.toString(trustManagers));
            }
            return (X509TrustManager) ZeusTransformUtils.preCheckCast(trustManagers[0], X509TrustManager.class, "com.byted.broadcast.lite");
        } catch (GeneralSecurityException e2) {
            throw glide.a_.c_.a("No System TLS", (Exception) e2);
        }
    }

    private SSLSocketFactory a(X509TrustManager x509TrustManager) {
        X509TrustManager x509TrustManager2 = (X509TrustManager) ZeusTransformUtils.wrapperContextForParams(x509TrustManager, X509TrustManager.class, "com.byted.broadcast.lite");
        try {
            SSLContext ac_ = glide.a_.g.f.c().ac_();
            ac_.init(null, new TrustManager[]{x509TrustManager2}, null);
            return ac_.getSocketFactory();
        } catch (GeneralSecurityException e2) {
            throw glide.a_.c_.a("No System TLS", (Exception) e2);
        }
    }

    public int a() {
        return this.z;
    }

    public int b() {
        return this.A;
    }

    public int c() {
        return this.B;
    }

    public int d() {
        return this.C;
    }

    public Proxy e() {
        return this.f1602d;
    }

    public ProxySelector f() {
        return this.j;
    }

    public m g() {
        return this.k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public glide.a_.a_.f h() {
        c cVar = this.l;
        return cVar != null ? cVar.a : this.m;
    }

    public o i() {
        return this.v;
    }

    public SocketFactory j() {
        return this.n;
    }

    public SSLSocketFactory k() {
        return this.o;
    }

    public HostnameVerifier l() {
        return this.q;
    }

    public g m() {
        return this.r;
    }

    public b n() {
        return this.t;
    }

    public b o() {
        return this.s;
    }

    public j p() {
        return this.u;
    }

    public boolean q() {
        return this.w;
    }

    public boolean r() {
        return this.x;
    }

    public boolean s() {
        return this.y;
    }

    public n t() {
        return this.c;
    }

    public List<y> u() {
        return this.f1603e;
    }

    public List<k> v() {
        return this.f1604f;
    }

    public List<u> w() {
        return this.f1605g;
    }

    public List<u> x() {
        return this.h;
    }

    public p.a y() {
        return this.i;
    }

    public e a(aa aaVar) {
        return z.a(this, aaVar, false);
    }

    public ag a(aa aaVar, ah ahVar) {
        glide.a_.j.a aVar = new glide.a_.j.a(aaVar, ahVar, new Random(), this.C);
        aVar.a(this);
        return aVar;
    }

    public a z() {
        return new a(this);
    }

    /* compiled from: OkHttpClient.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class a {
        int A;
        n a;

        @Nullable
        Proxy b;
        List<y> c;

        /* renamed from: d, reason: collision with root package name */
        List<k> f1606d;

        /* renamed from: e, reason: collision with root package name */
        final List<u> f1607e;

        /* renamed from: f, reason: collision with root package name */
        final List<u> f1608f;

        /* renamed from: g, reason: collision with root package name */
        p.a f1609g;
        ProxySelector h;
        m i;

        @Nullable
        c j;

        @Nullable
        glide.a_.a_.f k;
        SocketFactory l;

        @Nullable
        SSLSocketFactory m;

        @Nullable
        glide.a_.i.c n;
        HostnameVerifier o;
        g p;
        b q;
        b r;
        j s;
        o t;
        boolean u;
        boolean v;
        boolean w;
        int x;
        int y;
        int z;

        public a() {
            this.f1607e = new ArrayList();
            this.f1608f = new ArrayList();
            this.a = new n();
            this.c = x.a;
            this.f1606d = x.b;
            this.f1609g = p.factory(p.NONE);
            this.h = ProxySelector.getDefault();
            this.i = m.a;
            this.l = SocketFactory.getDefault();
            this.o = glide.a_.i.d.a_;
            this.p = g.a;
            this.q = b.a;
            this.r = b.a;
            this.s = new j();
            this.t = o.a;
            this.u = true;
            this.v = true;
            this.w = true;
            this.x = 10000;
            this.y = 10000;
            this.z = 10000;
            this.A = 0;
        }

        a(x xVar) {
            ArrayList arrayList = new ArrayList();
            this.f1607e = arrayList;
            ArrayList arrayList2 = new ArrayList();
            this.f1608f = arrayList2;
            this.a = xVar.c;
            this.b = xVar.f1602d;
            this.c = xVar.f1603e;
            this.f1606d = xVar.f1604f;
            arrayList.addAll(xVar.f1605g);
            arrayList2.addAll(xVar.h);
            this.f1609g = xVar.i;
            this.h = xVar.j;
            this.i = xVar.k;
            this.k = xVar.m;
            this.j = xVar.l;
            this.l = xVar.n;
            this.m = xVar.o;
            this.n = xVar.p;
            this.o = xVar.q;
            this.p = xVar.r;
            this.q = xVar.s;
            this.r = xVar.t;
            this.s = xVar.u;
            this.t = xVar.v;
            this.u = xVar.w;
            this.v = xVar.x;
            this.w = xVar.y;
            this.x = xVar.z;
            this.y = xVar.A;
            this.z = xVar.B;
            this.A = xVar.C;
        }

        public a a(long j, TimeUnit timeUnit) {
            this.x = glide.a_.c_.a("timeout", j, timeUnit);
            return this;
        }

        public a b(long j, TimeUnit timeUnit) {
            this.y = glide.a_.c_.a("timeout", j, timeUnit);
            return this;
        }

        public a c(long j, TimeUnit timeUnit) {
            this.z = glide.a_.c_.a("timeout", j, timeUnit);
            return this;
        }

        public a d(long j, TimeUnit timeUnit) {
            this.A = glide.a_.c_.a("interval", j, timeUnit);
            return this;
        }

        public a a(m mVar) {
            m mVar2 = (m) ZeusTransformUtils.wrapperContextForParams(mVar, m.class, "com.byted.broadcast.lite");
            Objects.requireNonNull(mVar2, "cookieJar == null");
            this.i = mVar2;
            return this;
        }

        public a a(o oVar) {
            o oVar2 = (o) ZeusTransformUtils.wrapperContextForParams(oVar, o.class, "com.byted.broadcast.lite");
            Objects.requireNonNull(oVar2, "dns == null");
            this.t = oVar2;
            return this;
        }

        public a a(SSLSocketFactory sSLSocketFactory) {
            Objects.requireNonNull(sSLSocketFactory, "sslSocketFactory == null");
            this.m = sSLSocketFactory;
            this.n = glide.a_.g.f.c().b(sSLSocketFactory);
            return this;
        }

        public a a(j jVar) {
            Objects.requireNonNull(jVar, "connectionPool == null");
            this.s = jVar;
            return this;
        }

        public a a(boolean z) {
            this.v = z;
            return this;
        }

        public a b(boolean z) {
            this.w = z;
            return this;
        }

        public a a(n nVar) {
            if (nVar == null) {
                throw new IllegalArgumentException("dispatcher == null");
            }
            this.a = nVar;
            return this;
        }

        public a a(List<y> list) {
            ArrayList arrayList = new ArrayList((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
            if (!arrayList.contains(y.HTTP_1_1)) {
                throw new IllegalArgumentException("protocols doesn't contain http/1.1: " + arrayList);
            }
            if (arrayList.contains(y.HTTP_1_0)) {
                throw new IllegalArgumentException("protocols must not contain http/1.0: " + arrayList);
            }
            if (arrayList.contains(null)) {
                throw new IllegalArgumentException("protocols must not contain null");
            }
            arrayList.remove(y.SPDY_3);
            this.c = Collections.unmodifiableList(arrayList);
            return this;
        }

        public a b(List<k> list) {
            this.f1606d = glide.a_.c_.a((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
            return this;
        }

        public a a(u uVar) {
            u uVar2 = (u) ZeusTransformUtils.wrapperContextForParams(uVar, u.class, "com.byted.broadcast.lite");
            if (uVar2 == null) {
                throw new IllegalArgumentException("interceptor == null");
            }
            this.f1607e.add(uVar2);
            return this;
        }

        public a b(u uVar) {
            u uVar2 = (u) ZeusTransformUtils.wrapperContextForParams(uVar, u.class, "com.byted.broadcast.lite");
            if (uVar2 == null) {
                throw new IllegalArgumentException("interceptor == null");
            }
            this.f1608f.add(uVar2);
            return this;
        }

        public a a(p pVar) {
            Objects.requireNonNull(pVar, "eventListener == null");
            this.f1609g = p.factory(pVar);
            return this;
        }

        public x a() {
            return new x(this);
        }
    }
}
