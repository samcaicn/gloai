package glide;

import glide.s_;
import java.util.Objects;
import javax.annotation.Nullable;

/* compiled from: Request.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class aa {
    final t a;
    final String b;
    final s c;

    /* renamed from: d, reason: collision with root package name */
    @Nullable
    final ab f1528d;

    /* renamed from: e, reason: collision with root package name */
    final Object f1529e;

    /* renamed from: f, reason: collision with root package name */
    private String f1530f;

    /* renamed from: g, reason: collision with root package name */
    private volatile d f1531g;

    aa(a aVar) {
        this.a = aVar.a;
        this.b = aVar.b;
        this.c = aVar.c.a();
        this.f1528d = aVar.f1532d;
        this.f1529e = aVar.f1533e != null ? aVar.f1533e : this;
    }

    public void a(String str) {
        this.f1530f = str;
    }

    public t a() {
        return this.a;
    }

    public String b() {
        return this.b;
    }

    public s c() {
        return this.c;
    }

    @Nullable
    public String b(String str) {
        return this.c.a(str);
    }

    @Nullable
    public ab d() {
        return this.f1528d;
    }

    public Object e() {
        return this.f1529e;
    }

    public a f() {
        return new a(this);
    }

    public d g() {
        d dVar = this.f1531g;
        if (dVar != null) {
            return dVar;
        }
        d a2 = d.a(this.c);
        this.f1531g = a2;
        return a2;
    }

    public boolean h() {
        return this.a.c();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Request{method=");
        sb.append(this.b);
        sb.append(", url=");
        sb.append(this.a);
        sb.append(", tag=");
        Object obj = this.f1529e;
        if (obj == this) {
            obj = null;
        }
        sb.append(obj);
        sb.append('}');
        return sb.toString();
    }

    /* compiled from: Request.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class a {
        t a;
        String b;
        s.a c;

        /* renamed from: d, reason: collision with root package name */
        ab f1532d;

        /* renamed from: e, reason: collision with root package name */
        Object f1533e;

        public a() {
            this.b = "GET";
            this.c = new s.a();
        }

        a(aa aaVar) {
            this.a = aaVar.a;
            this.b = aaVar.b;
            this.f1532d = aaVar.f1528d;
            this.f1533e = aaVar.f1529e;
            this.c = aaVar.c.d();
        }

        public a a(t tVar) {
            Objects.requireNonNull(tVar, "url == null");
            this.a = tVar;
            return this;
        }

        public a a(String str) {
            Objects.requireNonNull(str, "url == null");
            if (str.regionMatches(true, 0, "ws:", 0, 3)) {
                str = "http:" + str.substring(3);
            } else if (str.regionMatches(true, 0, "wss:", 0, 4)) {
                str = "https:" + str.substring(4);
            }
            t e2 = t.e(str);
            if (e2 == null) {
                throw new IllegalArgumentException("unexpected url: " + str);
            }
            return a(e2);
        }

        public a a(String str, String str2) {
            this.c.c(str, str2);
            return this;
        }

        public a b(String str, String str2) {
            this.c.a(str, str2);
            return this;
        }

        public a b(String str) {
            this.c.b(str);
            return this;
        }

        public a a(s sVar) {
            this.c = sVar.d();
            return this;
        }

        public a a() {
            return a("GET", (ab) null);
        }

        public a b() {
            return a("HEAD", (ab) null);
        }

        public a a(ab abVar) {
            return a("POST", abVar);
        }

        public a delete(@Nullable ab abVar) {
            return a("DELETE", abVar);
        }

        public a delete() {
            return delete(glide.a_.c_.f1420d);
        }

        public a a(String str, @Nullable ab abVar) {
            Objects.requireNonNull(str, "method == null");
            if (str.length() == 0) {
                throw new IllegalArgumentException("method.length() == 0");
            }
            if (abVar != null && !glide.a_.c_.f.c(str)) {
                throw new IllegalArgumentException("method " + str + " must not have a request body.");
            }
            if (abVar == null && glide.a_.c_.f.b(str)) {
                throw new IllegalArgumentException("method " + str + " must have a request body.");
            }
            this.b = str;
            this.f1532d = abVar;
            return this;
        }

        public a a(Object obj) {
            this.f1533e = obj;
            return this;
        }

        public aa c() {
            if (this.a == null) {
                throw new IllegalStateException("url == null");
            }
            return new aa(this);
        }
    }
}
