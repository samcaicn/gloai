package f.a.e;

import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import f.aa;
import f.ac;
import f.ad;
import f.s;
import f.u;
import f.x;
import f.y;
import g.r;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* compiled from: Http2Codec.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class f implements f.a.c.c {
    private static final g.f b;
    private static final g.f c;

    /* renamed from: d, reason: collision with root package name */
    private static final g.f f1459d;

    /* renamed from: e, reason: collision with root package name */
    private static final g.f f1460e;

    /* renamed from: f, reason: collision with root package name */
    private static final g.f f1461f;

    /* renamed from: g, reason: collision with root package name */
    private static final g.f f1462g;
    private static final g.f h;
    private static final g.f i;
    private static final List<g.f> j;
    private static final List<g.f> k;
    final f.a.b.g a;
    private final x l;
    private final u.a m;
    private final g n;
    private i o;

    static {
        g.f a2 = g.f.a("connection");
        b = a2;
        g.f a3 = g.f.a("host");
        c = a3;
        g.f a4 = g.f.a("keep-alive");
        f1459d = a4;
        g.f a5 = g.f.a("proxy-connection");
        f1460e = a5;
        g.f a6 = g.f.a("transfer-encoding");
        f1461f = a6;
        g.f a7 = g.f.a("te");
        f1462g = a7;
        g.f a8 = g.f.a("encoding");
        h = a8;
        g.f a9 = g.f.a("upgrade");
        i = a9;
        j = f.a.c.a(a2, a3, a4, a5, a7, a6, a8, a9, c.c, c.f1446d, c.f1447e, c.f1448f);
        k = f.a.c.a(a2, a3, a4, a5, a7, a6, a8, a9);
    }

    public f(x xVar, u.a aVar, f.a.b.g gVar, g gVar2) {
        u.a aVar2 = (u.a) ZeusTransformUtils.wrapperContextForParams(aVar, u.a.class, "com.byted.broadcast.lite");
        this.l = xVar;
        this.m = aVar2;
        this.a = gVar;
        this.n = gVar2;
    }

    @Override // f.a.c.c
    public r a(aa aaVar, long j2) {
        return this.o.h();
    }

    @Override // f.a.c.c
    public void a(aa aaVar) throws IOException {
        if (this.o != null) {
            return;
        }
        i a2 = this.n.a(b(aaVar), aaVar.d() != null);
        this.o = a2;
        a2.e().a(this.m.d(), TimeUnit.MILLISECONDS);
        this.o.f().a(this.m.e(), TimeUnit.MILLISECONDS);
    }

    @Override // f.a.c.c
    public void a() throws IOException {
        this.n.b();
    }

    @Override // f.a.c.c
    public void b() throws IOException {
        this.o.h().close();
    }

    @Override // f.a.c.c
    public ac.a a(boolean z) throws IOException {
        ac.a a2 = a(this.o.d());
        if (z && f.a.a.a.a(a2) == 100) {
            return null;
        }
        return a2;
    }

    public static List<c> b(aa aaVar) {
        s c2 = aaVar.c();
        ArrayList arrayList = new ArrayList(c2.a() + 4);
        arrayList.add(new c(c.c, aaVar.b()));
        arrayList.add(new c(c.f1446d, f.a.c.i.a(aaVar.a())));
        String b2 = aaVar.b("Host");
        if (b2 != null) {
            arrayList.add(new c(c.f1448f, b2));
        }
        arrayList.add(new c(c.f1447e, aaVar.a().b()));
        int a2 = c2.a();
        for (int i2 = 0; i2 < a2; i2++) {
            g.f a3 = g.f.a(c2.a(i2).toLowerCase(Locale.US));
            if (!j.contains(a3)) {
                arrayList.add(new c(a3, c2.b(i2)));
            }
        }
        return arrayList;
    }

    public static ac.a a(List<c> list) throws IOException {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        s.a aVar = new s.a();
        int size = list2.size();
        f.a.c.k kVar = null;
        for (int i2 = 0; i2 < size; i2++) {
            c cVar = (c) ZeusTransformUtils.preCheckCast(list2.get(i2), c.class, "com.byted.broadcast.lite");
            if (cVar == null) {
                if (kVar != null && kVar.b == 100) {
                    aVar = new s.a();
                    kVar = null;
                }
            } else {
                g.f fVar = cVar.f1449g;
                String a2 = cVar.h.a();
                if (fVar.equals(c.b)) {
                    kVar = f.a.c.k.a("HTTP/1.1 " + a2);
                } else if (!k.contains(fVar)) {
                    f.a.a.a.a(aVar, fVar.a(), a2);
                }
            }
        }
        if (kVar == null) {
            throw new ProtocolException("Expected ':status' header not present");
        }
        return new ac.a().a(y.HTTP_2).a(kVar.b).a(kVar.c).a(aVar.a());
    }

    @Override // f.a.c.c
    public ad a(ac acVar) throws IOException {
        this.a.c.responseBodyStart(this.a.b);
        return new f.a.c.h(acVar.a(DownloadUtils.CONTENT_TYPE), f.a.c.e.a(acVar), g.l.a(new a(this, this.o.g())));
    }

    @Override // f.a.c.c
    public void c() {
        i iVar = this.o;
        if (iVar != null) {
            iVar.b(b.CANCEL);
        }
    }

    /* compiled from: Http2Codec.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    class a extends g.h {
        boolean a;
        long b;
        final /* synthetic */ f c;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        a(f.a.e.f r3, g.s r4) {
            /*
                r2 = this;
                java.lang.Class<g.s> r0 = g.s.class
                java.lang.String r1 = "com.byted.broadcast.lite"
                java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                g.s r4 = (g.s) r4
                r2.c = r3
                r2.<init>(r4)
                r3 = 0
                r2.a = r3
                r3 = 0
                r2.b = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: f.a.e.f.a.<init>(f.a.e.f, g.s):void");
        }

        @Override // g.h, g.s
        public long a(g.c cVar, long j) throws IOException {
            try {
                long a = b().a(cVar, j);
                if (a > 0) {
                    this.b += a;
                }
                return a;
            } catch (IOException e2) {
                a(e2);
                throw e2;
            }
        }

        @Override // g.h, g.s, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            super.close();
            a(null);
        }

        private void a(IOException iOException) {
            if (this.a) {
                return;
            }
            this.a = true;
            this.c.a.a(false, this.c, this.b, iOException);
        }
    }
}
