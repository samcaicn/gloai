package glide;

import glide.s_;
import java.io.Closeable;
import javax.annotation.Nullable;

/* compiled from: Response.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class ac implements Closeable {
    final aa a;
    final y b;
    final int c;

    /* renamed from: d, reason: collision with root package name */
    final String f1535d;

    /* renamed from: e, reason: collision with root package name */
    @Nullable
    final r f1536e;

    /* renamed from: f, reason: collision with root package name */
    final s f1537f;

    /* renamed from: g, reason: collision with root package name */
    @Nullable
    final ad f1538g;

    @Nullable
    final ac h;

    @Nullable
    final ac i;

    @Nullable
    final ac j;
    final long k;
    final long l;
    private volatile d m;

    ac(a aVar) {
        this.a = aVar.a;
        this.b = aVar.b;
        this.c = aVar.c;
        this.f1535d = aVar.f1539d;
        this.f1536e = aVar.f1540e;
        this.f1537f = aVar.f1541f.a();
        this.f1538g = aVar.f1542g;
        this.h = aVar.h;
        this.i = aVar.i;
        this.j = aVar.j;
        this.k = aVar.k;
        this.l = aVar.l;
    }

    public aa a() {
        return this.a;
    }

    public y b() {
        return this.b;
    }

    public int c() {
        return this.c;
    }

    public boolean d() {
        int i = this.c;
        return i >= 200 && i < 300;
    }

    public String e() {
        return this.f1535d;
    }

    public r f() {
        return this.f1536e;
    }

    @Nullable
    public String a(String str) {
        return a(str, null);
    }

    @Nullable
    public String a(String str, @Nullable String str2) {
        String a2 = this.f1537f.a(str);
        return a2 != null ? a2 : str2;
    }

    public s g() {
        return this.f1537f;
    }

    @Nullable
    public ad h() {
        return this.f1538g;
    }

    public a i() {
        return new a(this);
    }

    public boolean j() {
        int i = this.c;
        if (i == 307 || i == 308) {
            return true;
        }
        switch (i) {
            case 300:
            case 301:
            case 302:
            case 303:
                return true;
            default:
                return false;
        }
    }

    @Nullable
    public ac k() {
        return this.h;
    }

    @Nullable
    public ac l() {
        return this.i;
    }

    @Nullable
    public ac m() {
        return this.j;
    }

    public d n() {
        d dVar = this.m;
        if (dVar != null) {
            return dVar;
        }
        d a2 = d.a(this.f1537f);
        this.m = a2;
        return a2;
    }

    public long o() {
        return this.k;
    }

    public long p() {
        return this.l;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        ad adVar = this.f1538g;
        if (adVar == null) {
            throw new IllegalStateException("response is not eligible for a body and must not be closed");
        }
        adVar.close();
    }

    public String toString() {
        return "Response{protocol=" + this.b + ", code=" + this.c + ", message=" + this.f1535d + ", url=" + this.a.a() + '}';
    }

    /* compiled from: Response.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class a {
        aa a;
        y b;
        int c;

        /* renamed from: d, reason: collision with root package name */
        String f1539d;

        /* renamed from: e, reason: collision with root package name */
        @Nullable
        r f1540e;

        /* renamed from: f, reason: collision with root package name */
        s.a f1541f;

        /* renamed from: g, reason: collision with root package name */
        ad f1542g;
        ac h;
        ac i;
        ac j;
        long k;
        long l;

        public a() {
            this.c = -1;
            this.f1541f = new s.a();
        }

        a(ac acVar) {
            this.c = -1;
            this.a = acVar.a;
            this.b = acVar.b;
            this.c = acVar.c;
            this.f1539d = acVar.f1535d;
            this.f1540e = acVar.f1536e;
            this.f1541f = acVar.f1537f.d();
            this.f1542g = acVar.f1538g;
            this.h = acVar.h;
            this.i = acVar.i;
            this.j = acVar.j;
            this.k = acVar.k;
            this.l = acVar.l;
        }

        public a a(aa aaVar) {
            this.a = aaVar;
            return this;
        }

        public a a(y yVar) {
            this.b = yVar;
            return this;
        }

        public a a(int i) {
            this.c = i;
            return this;
        }

        public a a(String str) {
            this.f1539d = str;
            return this;
        }

        public a a(@Nullable r rVar) {
            this.f1540e = rVar;
            return this;
        }

        public a a(String str, String str2) {
            this.f1541f.a(str, str2);
            return this;
        }

        public a a(s sVar) {
            this.f1541f = sVar.d();
            return this;
        }

        public a a(@Nullable ad adVar) {
            this.f1542g = adVar;
            return this;
        }

        public a a(@Nullable ac acVar) {
            if (acVar != null) {
                a("networkResponse", acVar);
            }
            this.h = acVar;
            return this;
        }

        public a b(@Nullable ac acVar) {
            if (acVar != null) {
                a("cacheResponse", acVar);
            }
            this.i = acVar;
            return this;
        }

        private void a(String str, ac acVar) {
            if (acVar.f1538g != null) {
                throw new IllegalArgumentException(str + ".body != null");
            }
            if (acVar.h != null) {
                throw new IllegalArgumentException(str + ".networkResponse != null");
            }
            if (acVar.i != null) {
                throw new IllegalArgumentException(str + ".cacheResponse != null");
            }
            if (acVar.j == null) {
                return;
            }
            throw new IllegalArgumentException(str + ".priorResponse != null");
        }

        public a c(@Nullable ac acVar) {
            if (acVar != null) {
                d(acVar);
            }
            this.j = acVar;
            return this;
        }

        private void d(ac acVar) {
            if (acVar.f1538g != null) {
                throw new IllegalArgumentException("priorResponse.body != null");
            }
        }

        public a a(long j) {
            this.k = j;
            return this;
        }

        public a b(long j) {
            this.l = j;
            return this;
        }

        public ac a() {
            if (this.a == null) {
                throw new IllegalStateException("request == null");
            }
            if (this.b == null) {
                throw new IllegalStateException("protocol == null");
            }
            if (this.c < 0) {
                throw new IllegalStateException("code < 0: " + this.c);
            }
            if (this.f1539d == null) {
                throw new IllegalStateException("message == null");
            }
            return new ac(this);
        }
    }
}
