package o;

import java.io.Closeable;
import java.io.File;
import java.io.Flushable;
import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import o.g0;
import o.i0;
import o.l0.g.d;
import o.y;
import okhttp3.Protocol;
import okhttp3.TlsVersion;
import okio.ByteString;

/* compiled from: Cache.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class h implements Closeable, Flushable {
    public final o.l0.g.f a;
    public final o.l0.g.d b;
    public int c;
    public int d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public int f253f;

    /* renamed from: g, reason: collision with root package name */
    public int f254g;

    /* compiled from: Cache.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class a implements o.l0.g.f {
        public a() {
        }

        @Override // o.l0.g.f
        public void a() {
            h.this.N();
        }

        @Override // o.l0.g.f
        public void b(o.l0.g.c cVar) {
            h.this.O(cVar);
        }

        @Override // o.l0.g.f
        public void c(g0 g0Var) {
            h.this.M(g0Var);
        }

        @Override // o.l0.g.f
        @Nullable
        public o.l0.g.b d(i0 i0Var) {
            return h.this.K(i0Var);
        }

        @Override // o.l0.g.f
        @Nullable
        public i0 e(g0 g0Var) {
            return h.this.c(g0Var);
        }

        @Override // o.l0.g.f
        public void f(i0 i0Var, i0 i0Var2) {
            h.this.P(i0Var, i0Var2);
        }
    }

    /* compiled from: Cache.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public final class b implements o.l0.g.b {
        public final d.c a;
        public p.q b;
        public p.q c;
        public boolean d;

        /* compiled from: Cache.java */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
        public class a extends p.f {
            public final /* synthetic */ d.c b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(p.q qVar, h hVar, d.c cVar) {
                super(qVar);
                this.b = cVar;
            }

            @Override // p.f, p.q, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                synchronized (h.this) {
                    b bVar = b.this;
                    if (bVar.d) {
                        return;
                    }
                    bVar.d = true;
                    h.this.c++;
                    super.close();
                    this.b.b();
                }
            }
        }

        public b(d.c cVar) {
            this.a = cVar;
            p.q d = cVar.d(1);
            this.b = d;
            this.c = new a(d, h.this, cVar);
        }

        @Override // o.l0.g.b
        public void a() {
            synchronized (h.this) {
                if (this.d) {
                    return;
                }
                this.d = true;
                h.this.d++;
                o.l0.e.f(this.b);
                try {
                    this.a.a();
                } catch (IOException unused) {
                }
            }
        }

        @Override // o.l0.g.b
        public p.q b() {
            return this.c;
        }
    }

    /* compiled from: Cache.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static class c extends j0 {
        public final d.e b;
        public final p.e c;

        @Nullable
        public final String d;

        @Nullable
        public final String e;

        /* compiled from: Cache.java */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
        public class a extends p.g {
            public final /* synthetic */ d.e b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(c cVar, p.r rVar, d.e eVar) {
                super(rVar);
                this.b = eVar;
            }

            @Override // p.g, p.r, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                this.b.close();
                super.close();
            }
        }

        public c(d.e eVar, String str, String str2) {
            this.b = eVar;
            this.d = str;
            this.e = str2;
            this.c = p.k.d(new a(this, eVar.c(1), eVar));
        }

        @Override // o.j0
        public long L() {
            try {
                String str = this.e;
                if (str != null) {
                    return Long.parseLong(str);
                }
                return -1L;
            } catch (NumberFormatException unused) {
                return -1L;
            }
        }

        @Override // o.j0
        public c0 M() {
            String str = this.d;
            if (str != null) {
                return c0.d(str);
            }
            return null;
        }

        @Override // o.j0
        public p.e Q() {
            return this.c;
        }
    }

    public h(File file, long j2) {
        this(file, j2, o.l0.l.a.a);
    }

    public static int L(p.e eVar) {
        try {
            long p2 = eVar.p();
            String y = eVar.y();
            if (p2 >= 0 && p2 <= 2147483647L && y.isEmpty()) {
                return (int) p2;
            }
            throw new IOException("expected an int but was \"" + p2 + y + "\"");
        } catch (NumberFormatException e) {
            throw new IOException(e.getMessage());
        }
    }

    public static String d(z zVar) {
        return ByteString.encodeUtf8(zVar.toString()).md5().hex();
    }

    @Nullable
    public o.l0.g.b K(i0 i0Var) {
        d.c cVar;
        String g2 = i0Var.V().g();
        if (o.l0.i.f.a(i0Var.V().g())) {
            try {
                M(i0Var.V());
            } catch (IOException unused) {
            }
            return null;
        }
        if (!g2.equals("GET") || o.l0.i.e.e(i0Var)) {
            return null;
        }
        d dVar = new d(i0Var);
        try {
            cVar = this.b.M(d(i0Var.V().j()));
            if (cVar == null) {
                return null;
            }
            try {
                dVar.f(cVar);
                return new b(cVar);
            } catch (IOException unused2) {
                a(cVar);
                return null;
            }
        } catch (IOException unused3) {
            cVar = null;
        }
    }

    public void M(g0 g0Var) {
        this.b.W(d(g0Var.j()));
    }

    public synchronized void N() {
        this.f253f++;
    }

    public synchronized void O(o.l0.g.c cVar) {
        this.f254g++;
        if (cVar.a != null) {
            this.e++;
        } else if (cVar.b != null) {
            this.f253f++;
        }
    }

    public void P(i0 i0Var, i0 i0Var2) {
        d.c cVar;
        d dVar = new d(i0Var2);
        try {
            cVar = ((c) i0Var.a()).b.a();
            if (cVar != null) {
                try {
                    dVar.f(cVar);
                    cVar.b();
                } catch (IOException unused) {
                    a(cVar);
                }
            }
        } catch (IOException unused2) {
            cVar = null;
        }
    }

    public final void a(@Nullable d.c cVar) {
        if (cVar != null) {
            try {
                cVar.a();
            } catch (IOException unused) {
            }
        }
    }

    @Nullable
    public i0 c(g0 g0Var) {
        try {
            d.e O = this.b.O(d(g0Var.j()));
            if (O == null) {
                return null;
            }
            try {
                d dVar = new d(O.c(0));
                i0 d2 = dVar.d(O);
                if (dVar.b(g0Var, d2)) {
                    return d2;
                }
                o.l0.e.f(d2.a());
                return null;
            } catch (IOException unused) {
                o.l0.e.f(O);
                return null;
            }
        } catch (IOException unused2) {
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.b.close();
    }

    @Override // java.io.Flushable
    public void flush() {
        this.b.flush();
    }

    public h(File file, long j2, o.l0.l.a aVar) {
        this.a = new a();
        this.b = o.l0.g.d.K(aVar, file, 201105, 2, j2);
    }

    /* compiled from: Cache.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class d {

        /* renamed from: k, reason: collision with root package name */
        public static final String f255k = o.l0.m.f.l().m() + "-Sent-Millis";

        /* renamed from: l, reason: collision with root package name */
        public static final String f256l = o.l0.m.f.l().m() + "-Received-Millis";
        public final String a;
        public final y b;
        public final String c;
        public final Protocol d;
        public final int e;

        /* renamed from: f, reason: collision with root package name */
        public final String f257f;

        /* renamed from: g, reason: collision with root package name */
        public final y f258g;

        /* renamed from: h, reason: collision with root package name */
        @Nullable
        public final x f259h;

        /* renamed from: i, reason: collision with root package name */
        public final long f260i;

        /* renamed from: j, reason: collision with root package name */
        public final long f261j;

        public d(p.r rVar) {
            TlsVersion tlsVersion;
            try {
                p.e d = p.k.d(rVar);
                this.a = d.y();
                this.c = d.y();
                y.a aVar = new y.a();
                int L = h.L(d);
                for (int i2 = 0; i2 < L; i2++) {
                    aVar.c(d.y());
                }
                this.b = aVar.f();
                o.l0.i.k a = o.l0.i.k.a(d.y());
                this.d = a.a;
                this.e = a.b;
                this.f257f = a.c;
                y.a aVar2 = new y.a();
                int L2 = h.L(d);
                for (int i3 = 0; i3 < L2; i3++) {
                    aVar2.c(d.y());
                }
                String str = f255k;
                String g2 = aVar2.g(str);
                String str2 = f256l;
                String g3 = aVar2.g(str2);
                aVar2.h(str);
                aVar2.h(str2);
                this.f260i = g2 != null ? Long.parseLong(g2) : 0L;
                this.f261j = g3 != null ? Long.parseLong(g3) : 0L;
                this.f258g = aVar2.f();
                if (a()) {
                    String y = d.y();
                    if (y.length() <= 0) {
                        m a2 = m.a(d.y());
                        List<Certificate> c = c(d);
                        List<Certificate> c2 = c(d);
                        if (!d.m()) {
                            tlsVersion = TlsVersion.forJavaName(d.y());
                        } else {
                            tlsVersion = TlsVersion.SSL_3_0;
                        }
                        this.f259h = x.c(tlsVersion, a2, c, c2);
                    } else {
                        throw new IOException("expected \"\" but was \"" + y + "\"");
                    }
                } else {
                    this.f259h = null;
                }
            } finally {
                rVar.close();
            }
        }

        public final boolean a() {
            return this.a.startsWith("https://");
        }

        public boolean b(g0 g0Var, i0 i0Var) {
            return this.a.equals(g0Var.j().toString()) && this.c.equals(g0Var.g()) && o.l0.i.e.o(i0Var, this.b, g0Var);
        }

        public final List<Certificate> c(p.e eVar) {
            int L = h.L(eVar);
            if (L == -1) {
                return Collections.emptyList();
            }
            try {
                CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
                ArrayList arrayList = new ArrayList(L);
                for (int i2 = 0; i2 < L; i2++) {
                    String y = eVar.y();
                    p.c cVar = new p.c();
                    cVar.i0(ByteString.decodeBase64(y));
                    arrayList.add(certificateFactory.generateCertificate(cVar.f()));
                }
                return arrayList;
            } catch (CertificateException e) {
                throw new IOException(e.getMessage());
            }
        }

        public i0 d(d.e eVar) {
            String c = this.f258g.c("Content-Type");
            String c2 = this.f258g.c("Content-Length");
            g0.a aVar = new g0.a();
            aVar.k(this.a);
            aVar.g(this.c, null);
            aVar.f(this.b);
            g0 b = aVar.b();
            i0.a aVar2 = new i0.a();
            aVar2.r(b);
            aVar2.o(this.d);
            aVar2.g(this.e);
            aVar2.l(this.f257f);
            aVar2.j(this.f258g);
            aVar2.b(new c(eVar, c, c2));
            aVar2.h(this.f259h);
            aVar2.s(this.f260i);
            aVar2.p(this.f261j);
            return aVar2.c();
        }

        public final void e(p.d dVar, List<Certificate> list) {
            try {
                dVar.G(list.size()).writeByte(10);
                int size = list.size();
                for (int i2 = 0; i2 < size; i2++) {
                    dVar.r(ByteString.of(list.get(i2).getEncoded()).base64()).writeByte(10);
                }
            } catch (CertificateEncodingException e) {
                throw new IOException(e.getMessage());
            }
        }

        public void f(d.c cVar) {
            p.d c = p.k.c(cVar.d(0));
            c.r(this.a).writeByte(10);
            c.r(this.c).writeByte(10);
            c.G(this.b.h()).writeByte(10);
            int h2 = this.b.h();
            for (int i2 = 0; i2 < h2; i2++) {
                c.r(this.b.e(i2)).r(": ").r(this.b.i(i2)).writeByte(10);
            }
            c.r(new o.l0.i.k(this.d, this.e, this.f257f).toString()).writeByte(10);
            c.G(this.f258g.h() + 2).writeByte(10);
            int h3 = this.f258g.h();
            for (int i3 = 0; i3 < h3; i3++) {
                c.r(this.f258g.e(i3)).r(": ").r(this.f258g.i(i3)).writeByte(10);
            }
            c.r(f255k).r(": ").G(this.f260i).writeByte(10);
            c.r(f256l).r(": ").G(this.f261j).writeByte(10);
            if (a()) {
                c.writeByte(10);
                c.r(this.f259h.a().d()).writeByte(10);
                e(c, this.f259h.f());
                e(c, this.f259h.d());
                c.r(this.f259h.g().javaName()).writeByte(10);
            }
            c.close();
        }

        public d(i0 i0Var) {
            this.a = i0Var.V().j().toString();
            this.b = o.l0.i.e.n(i0Var);
            this.c = i0Var.V().g();
            this.d = i0Var.T();
            this.e = i0Var.d();
            this.f257f = i0Var.P();
            this.f258g = i0Var.N();
            this.f259h = i0Var.K();
            this.f260i = i0Var.W();
            this.f261j = i0Var.U();
        }
    }
}
