package o;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import javax.annotation.Nullable;
import o.y;

/* compiled from: Request.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class g0 {

    /* renamed from: a, reason: collision with root package name */
    public final z f83417a;

    /* renamed from: b, reason: collision with root package name */
    public final String f83418b;

    /* renamed from: c, reason: collision with root package name */
    public final y f83419c;

    /* renamed from: d, reason: collision with root package name */
    @Nullable
    public final h0 f83420d;

    /* renamed from: e, reason: collision with root package name */
    public final Map<Class<?>, Object> f83421e;

    /* renamed from: f, reason: collision with root package name */
    @Nullable
    public volatile i f83422f;

    /* compiled from: Request.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        @Nullable
        public z f83423a;

        /* renamed from: b, reason: collision with root package name */
        public String f83424b;

        /* renamed from: c, reason: collision with root package name */
        public y.a f83425c;

        /* renamed from: d, reason: collision with root package name */
        @Nullable
        public h0 f83426d;

        /* renamed from: e, reason: collision with root package name */
        public Map<Class<?>, Object> f83427e;

        public a() {
            this.f83427e = Collections.emptyMap();
            this.f83424b = "GET";
            this.f83425c = new y.a();
        }

        public a(g0 g0Var) {
            this.f83427e = Collections.emptyMap();
            this.f83423a = g0Var.f83417a;
            this.f83424b = g0Var.f83418b;
            this.f83426d = g0Var.f83420d;
            this.f83427e = g0Var.f83421e.isEmpty() ? Collections.emptyMap() : new LinkedHashMap<>(g0Var.f83421e);
            this.f83425c = g0Var.f83419c.f();
        }

        public a a(String str, String str2) {
            this.f83425c.a(str, str2);
            return this;
        }

        public g0 b() {
            if (this.f83423a != null) {
                return new g0(this);
            }
            throw new IllegalStateException("url == null");
        }

        public a c() {
            g("GET", null);
            return this;
        }

        public a d() {
            g("HEAD", null);
            return this;
        }

        public a e(String str, String str2) {
            this.f83425c.i(str, str2);
            return this;
        }

        public a f(y yVar) {
            this.f83425c = yVar.f();
            return this;
        }

        public a g(String str, @Nullable h0 h0Var) {
            Objects.requireNonNull(str, "method == null");
            if (str.length() == 0) {
                throw new IllegalArgumentException("method.length() == 0");
            }
            if (h0Var != null && !o.l0.i.f.b(str)) {
                throw new IllegalArgumentException("method " + str + " must not have a request body.");
            }
            if (h0Var != null || !o.l0.i.f.e(str)) {
                this.f83424b = str;
                this.f83426d = h0Var;
                return this;
            }
            throw new IllegalArgumentException("method " + str + " must have a request body.");
        }

        public a h(h0 h0Var) {
            g("POST", h0Var);
            return this;
        }

        public a i(String str) {
            this.f83425c.h(str);
            return this;
        }

        public <T> a j(Class<? super T> cls, @Nullable T t2) {
            Objects.requireNonNull(cls, "type == null");
            if (t2 == null) {
                this.f83427e.remove(cls);
            } else {
                if (this.f83427e.isEmpty()) {
                    this.f83427e = new LinkedHashMap();
                }
                this.f83427e.put(cls, cls.cast(t2));
            }
            return this;
        }

        public a k(String str) {
            Objects.requireNonNull(str, "url == null");
            if (str.regionMatches(true, 0, "ws:", 0, 3)) {
                str = "http:" + str.substring(3);
            } else if (str.regionMatches(true, 0, "wss:", 0, 4)) {
                str = "https:" + str.substring(4);
            }
            l(z.l(str));
            return this;
        }

        public a l(z zVar) {
            Objects.requireNonNull(zVar, "url == null");
            this.f83423a = zVar;
            return this;
        }
    }

    public g0(a aVar) {
        this.f83417a = aVar.f83423a;
        this.f83418b = aVar.f83424b;
        this.f83419c = aVar.f83425c.f();
        this.f83420d = aVar.f83426d;
        this.f83421e = o.l0.e.u(aVar.f83427e);
    }

    @Nullable
    public h0 a() {
        return this.f83420d;
    }

    public i b() {
        i iVar = this.f83422f;
        if (iVar != null) {
            return iVar;
        }
        i k2 = i.k(this.f83419c);
        this.f83422f = k2;
        return k2;
    }

    @Nullable
    public String c(String str) {
        return this.f83419c.c(str);
    }

    public List<String> d(String str) {
        return this.f83419c.j(str);
    }

    public y e() {
        return this.f83419c;
    }

    public boolean f() {
        return this.f83417a.n();
    }

    public String g() {
        return this.f83418b;
    }

    public a h() {
        return new a(this);
    }

    @Nullable
    public <T> T i(Class<? extends T> cls) {
        return cls.cast(this.f83421e.get(cls));
    }

    public z j() {
        return this.f83417a;
    }

    public String toString() {
        return "Request{method=" + this.f83418b + ", url=" + ((Object) this.f83417a) + ", tags=" + ((Object) this.f83421e) + '}';
    }
}
