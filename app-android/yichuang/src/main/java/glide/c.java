package glide;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import glide.a_.a_.d;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.util.List;
import javax.annotation.Nullable;

/* compiled from: Cache.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class c implements Closeable, Flushable {
    final glide.a_.a_.f a;
    final glide.a_.a_.d b;

    void update(ac acVar, ac acVar2) {
        d.a aVar;
        b bVar = new b(acVar2);
        try {
            aVar = ((a) ZeusTransformUtils.preCheckCast(acVar.h(), a.class, "com.byted.broadcast.lite")).a.a();
            if (aVar != null) {
                try {
                    bVar.a(aVar);
                    aVar.b();
                } catch (IOException unused) {
                    a(aVar);
                }
            }
        } catch (IOException unused2) {
            aVar = null;
        }
    }

    private void a(@Nullable d.a aVar) {
        if (aVar != null) {
            try {
                aVar.c();
            } catch (IOException unused) {
            }
        }
    }

    public void delete() throws IOException {
        this.b.delete();
    }

    @Override // java.io.Flushable
    public void flush() throws IOException {
        this.b.flush();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.b.close();
    }

    /* compiled from: Cache.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    private static final class b {
        private static final String a = glide.a_.g.f.c().d() + "-Sent-Millis";
        private static final String b = glide.a_.g.f.c().d() + "-Received-Millis";
        private final String c;

        /* renamed from: d, reason: collision with root package name */
        private final s f1549d;

        /* renamed from: e, reason: collision with root package name */
        private final String f1550e;

        /* renamed from: f, reason: collision with root package name */
        private final y f1551f;

        /* renamed from: g, reason: collision with root package name */
        private final int f1552g;
        private final String h;
        private final s i;

        @Nullable
        private final r j;
        private final long k;
        private final long l;

        b(ac acVar) {
            this.c = acVar.a().a().toString();
            this.f1549d = glide.a_.c_.e.b(acVar);
            this.f1550e = acVar.a().b();
            this.f1551f = acVar.b();
            this.f1552g = acVar.c();
            this.h = acVar.e();
            this.i = acVar.g();
            this.j = acVar.f();
            this.k = acVar.o();
            this.l = acVar.p();
        }

        public void a(d.a aVar) throws IOException {
            g.d a2 = g.l.a(aVar.a(0));
            a2.b(this.c).k(10);
            a2.b(this.f1550e).k(10);
            a2.n(this.f1549d.a()).k(10);
            int a3 = this.f1549d.a();
            for (int i = 0; i < a3; i++) {
                a2.b(this.f1549d.a(i)).b(": ").b(this.f1549d.b(i)).k(10);
            }
            a2.b(new glide.a_.c_.k(this.f1551f, this.f1552g, this.h).toString()).k(10);
            a2.n(this.i.a() + 2).k(10);
            int a4 = this.i.a();
            for (int i2 = 0; i2 < a4; i2++) {
                a2.b(this.i.a(i2)).b(": ").b(this.i.b(i2)).k(10);
            }
            a2.b(a).b(": ").n(this.k).k(10);
            a2.b(b).b(": ").n(this.l).k(10);
            if (a()) {
                a2.k(10);
                a2.b(this.j.b().a()).k(10);
                a(a2, this.j.c());
                a(a2, this.j.d());
                a2.b(this.j.a().a()).k(10);
            }
            a2.close();
        }

        private boolean a() {
            return this.c.startsWith("https://");
        }

        private void a(g.d dVar, List<Certificate> list) throws IOException {
            g.d dVar2 = (g.d) ZeusTransformUtils.wrapperContextForParams(dVar, g.d.class, "com.byted.broadcast.lite");
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            try {
                dVar2.n(list2.size()).k(10);
                int size = list2.size();
                for (int i = 0; i < size; i++) {
                    dVar2.b(g.f.a(((Certificate) ZeusTransformUtils.preCheckCast(list2.get(i), Certificate.class, "com.byted.broadcast.lite")).getEncoded()).b()).k(10);
                }
            } catch (CertificateEncodingException e2) {
                throw new IOException(e2.getMessage());
            }
        }
    }

    /* compiled from: Cache.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    private static class a extends ad {
        final d.c a;
        private final g.e b;

        @Nullable
        private final String c;

        /* renamed from: d, reason: collision with root package name */
        @Nullable
        private final String f1548d;

        @Override // glide.ad
        public v a() {
            String str = this.c;
            if (str != null) {
                return v.a(str);
            }
            return null;
        }

        @Override // glide.ad
        public long b() {
            try {
                String str = this.f1548d;
                if (str != null) {
                    return Long.parseLong(str);
                }
                return -1L;
            } catch (NumberFormatException unused) {
                return -1L;
            }
        }

        @Override // glide.ad
        public g.e c() {
            return this.b;
        }
    }
}
