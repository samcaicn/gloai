package o;

import java.io.Closeable;
import javax.annotation.Nullable;
import o.y;
import okhttp3.Protocol;

/* compiled from: Response.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class i0 implements Closeable {

    /* renamed from: a, reason: collision with root package name */
    public final g0 f83489a;

    /* renamed from: b, reason: collision with root package name */
    public final Protocol f83490b;

    /* renamed from: c, reason: collision with root package name */
    public final int f83491c;

    /* renamed from: d, reason: collision with root package name */
    public final String f83492d;

    /* renamed from: e, reason: collision with root package name */
    @Nullable
    public final x f83493e;

    /* renamed from: f, reason: collision with root package name */
    public final y f83494f;

    /* renamed from: g, reason: collision with root package name */
    @Nullable
    public final j0 f83495g;

    /* renamed from: h, reason: collision with root package name */
    @Nullable
    public final i0 f83496h;

    /* renamed from: i, reason: collision with root package name */
    @Nullable
    public final i0 f83497i;

    /* renamed from: j, reason: collision with root package name */
    @Nullable
    public final i0 f83498j;

    /* renamed from: k, reason: collision with root package name */
    public final long f83499k;

    /* renamed from: l, reason: collision with root package name */
    public final long f83500l;

    /* renamed from: m, reason: collision with root package name */
    @Nullable
    public final o.l0.h.d f83501m;

    /* renamed from: n, reason: collision with root package name */
    @Nullable
    public volatile i f83502n;

    /* compiled from: Response.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        @Nullable
        public g0 f83503a;

        /* renamed from: b, reason: collision with root package name */
        @Nullable
        public Protocol f83504b;

        /* renamed from: c, reason: collision with root package name */
        public int f83505c;

        /* renamed from: d, reason: collision with root package name */
        public String f83506d;

        /* renamed from: e, reason: collision with root package name */
        @Nullable
        public x f83507e;

        /* renamed from: f, reason: collision with root package name */
        public y.a f83508f;

        /* renamed from: g, reason: collision with root package name */
        @Nullable
        public j0 f83509g;

        /* renamed from: h, reason: collision with root package name */
        @Nullable
        public i0 f83510h;

        /* renamed from: i, reason: collision with root package name */
        @Nullable
        public i0 f83511i;

        /* renamed from: j, reason: collision with root package name */
        @Nullable
        public i0 f83512j;

        /* renamed from: k, reason: collision with root package name */
        public long f83513k;

        /* renamed from: l, reason: collision with root package name */
        public long f83514l;

        /* renamed from: m, reason: collision with root package name */
        @Nullable
        public o.l0.h.d f83515m;

        public a() {
            this.f83505c = -1;
            this.f83508f = new y.a();
        }

        public a(i0 i0Var) {
            this.f83505c = -1;
            this.f83503a = i0Var.f83489a;
            this.f83504b = i0Var.f83490b;
            this.f83505c = i0Var.f83491c;
            this.f83506d = i0Var.f83492d;
            this.f83507e = i0Var.f83493e;
            this.f83508f = i0Var.f83494f.f();
            this.f83509g = i0Var.f83495g;
            this.f83510h = i0Var.f83496h;
            this.f83511i = i0Var.f83497i;
            this.f83512j = i0Var.f83498j;
            this.f83513k = i0Var.f83499k;
            this.f83514l = i0Var.f83500l;
            this.f83515m = i0Var.f83501m;
        }

        public a a(String str, String str2) {
            this.f83508f.a(str, str2);
            return this;
        }

        public a b(@Nullable j0 j0Var) {
            this.f83509g = j0Var;
            return this;
        }

        public i0 c() {
            if (this.f83503a == null) {
                throw new IllegalStateException("request == null");
            }
            if (this.f83504b == null) {
                throw new IllegalStateException("protocol == null");
            }
            if (this.f83505c >= 0) {
                if (this.f83506d != null) {
                    return new i0(this);
                }
                throw new IllegalStateException("message == null");
            }
            throw new IllegalStateException("code < 0: " + this.f83505c);
        }

        public a d(@Nullable i0 i0Var) {
            if (i0Var != null) {
                f("cacheResponse", i0Var);
            }
            this.f83511i = i0Var;
            return this;
        }

        public final void e(i0 i0Var) {
            if (i0Var.f83495g != null) {
                throw new IllegalArgumentException("priorResponse.body != null");
            }
        }

        public final void f(String str, i0 i0Var) {
            if (i0Var.f83495g != null) {
                throw new IllegalArgumentException(str + ".body != null");
            }
            if (i0Var.f83496h != null) {
                throw new IllegalArgumentException(str + ".networkResponse != null");
            }
            if (i0Var.f83497i != null) {
                throw new IllegalArgumentException(str + ".cacheResponse != null");
            }
            if (i0Var.f83498j == null) {
                return;
            }
            throw new IllegalArgumentException(str + ".priorResponse != null");
        }

        public a g(int i2) {
            this.f83505c = i2;
            return this;
        }

        public a h(@Nullable x xVar) {
            this.f83507e = xVar;
            return this;
        }

        public a i(String str, String str2) {
            this.f83508f.i(str, str2);
            return this;
        }

        public a j(y yVar) {
            this.f83508f = yVar.f();
            return this;
        }

        public void k(o.l0.h.d dVar) {
            this.f83515m = dVar;
        }

        public a l(String str) {
            this.f83506d = str;
            return this;
        }

        public a m(@Nullable i0 i0Var) {
            if (i0Var != null) {
                f("networkResponse", i0Var);
            }
            this.f83510h = i0Var;
            return this;
        }

        public a n(@Nullable i0 i0Var) {
            if (i0Var != null) {
                e(i0Var);
            }
            this.f83512j = i0Var;
            return this;
        }

        public a o(Protocol protocol) {
            this.f83504b = protocol;
            return this;
        }

        public a p(long j2) {
            this.f83514l = j2;
            return this;
        }

        public a q(String str) {
            this.f83508f.h(str);
            return this;
        }

        public a r(g0 g0Var) {
            this.f83503a = g0Var;
            return this;
        }

        public a s(long j2) {
            this.f83513k = j2;
            return this;
        }
    }

    public i0(a aVar) {
        this.f83489a = aVar.f83503a;
        this.f83490b = aVar.f83504b;
        this.f83491c = aVar.f83505c;
        this.f83492d = aVar.f83506d;
        this.f83493e = aVar.f83507e;
        this.f83494f = aVar.f83508f.f();
        this.f83495g = aVar.f83509g;
        this.f83496h = aVar.f83510h;
        this.f83497i = aVar.f83511i;
        this.f83498j = aVar.f83512j;
        this.f83499k = aVar.f83513k;
        this.f83500l = aVar.f83514l;
        this.f83501m = aVar.f83515m;
    }

    @Nullable
    public x K() {
        return this.f83493e;
    }

    @Nullable
    public String L(String str) {
        return M(str, null);
    }

    @Nullable
    public String M(String str, @Nullable String str2) {
        String c2 = this.f83494f.c(str);
        return c2 != null ? c2 : str2;
    }

    public y N() {
        return this.f83494f;
    }

    public boolean O() {
        int i2 = this.f83491c;
        return i2 >= 200 && i2 < 300;
    }

    public String P() {
        return this.f83492d;
    }

    @Nullable
    public i0 Q() {
        return this.f83496h;
    }

    public a R() {
        return new a(this);
    }

    @Nullable
    public i0 S() {
        return this.f83498j;
    }

    public Protocol T() {
        return this.f83490b;
    }

    public long U() {
        return this.f83500l;
    }

    public g0 V() {
        return this.f83489a;
    }

    public long W() {
        return this.f83499k;
    }

    @Nullable
    public j0 a() {
        return this.f83495g;
    }

    public i c() {
        i iVar = this.f83502n;
        if (iVar != null) {
            return iVar;
        }
        i k2 = i.k(this.f83494f);
        this.f83502n = k2;
        return k2;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        j0 j0Var = this.f83495g;
        if (j0Var == null) {
            throw new IllegalStateException("response is not eligible for a body and must not be closed");
        }
        j0Var.close();
    }

    public int d() {
        return this.f83491c;
    }

    public String toString() {
        return "Response{protocol=" + ((Object) this.f83490b) + ", code=" + this.f83491c + ", message=" + this.f83492d + ", url=" + ((Object) this.f83489a.j()) + '}';
    }
}
