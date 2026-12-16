package q.a.b.j;

import io.netty.util.internal.StringUtil;
import java.util.ArrayList;
import java.util.List;

/* compiled from: QueryBuilder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class f<T> {

    /* renamed from: k, reason: collision with root package name */
    public static boolean f505k;

    /* renamed from: l, reason: collision with root package name */
    public static boolean f506l;
    public final g<T> a;
    public StringBuilder b;
    public final List<Object> c;
    public final List<d<T, ?>> d;
    public final q.a.b.a<T, ?> e;

    /* renamed from: f, reason: collision with root package name */
    public final String f507f;

    /* renamed from: g, reason: collision with root package name */
    public Integer f508g;

    /* renamed from: h, reason: collision with root package name */
    public Integer f509h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f510i;

    /* renamed from: j, reason: collision with root package name */
    public String f511j;

    public f(q.a.b.a<T, ?> aVar) {
        this(aVar, "T");
    }

    public static <T2> f<T2> i(q.a.b.a<T2, ?> aVar) {
        return new f<>(aVar);
    }

    public StringBuilder a(StringBuilder sb, q.a.b.f fVar) {
        this.a.d(fVar);
        sb.append(this.f507f);
        sb.append('.');
        sb.append('\'');
        sb.append(fVar.e);
        sb.append('\'');
        return sb;
    }

    public final void b(StringBuilder sb, String str) {
        this.c.clear();
        for (d<T, ?> dVar : this.d) {
            sb.append(" JOIN ");
            sb.append(StringUtil.DOUBLE_QUOTE);
            sb.append(dVar.b.u());
            sb.append(StringUtil.DOUBLE_QUOTE);
            sb.append(' ');
            sb.append(dVar.e);
            sb.append(" ON ");
            q.a.b.i.d.h(sb, dVar.a, dVar.c);
            sb.append('=');
            q.a.b.i.d.h(sb, dVar.e, dVar.d);
        }
        boolean z = !this.a.e();
        if (z) {
            sb.append(" WHERE ");
            this.a.b(sb, str, this.c);
        }
        for (d<T, ?> dVar2 : this.d) {
            if (!dVar2.f503f.e()) {
                if (!z) {
                    sb.append(" WHERE ");
                    z = true;
                } else {
                    sb.append(" AND ");
                }
                dVar2.f503f.b(sb, dVar2.e, this.c);
            }
        }
    }

    public e<T> c() {
        StringBuilder h2 = h();
        int d = d(h2);
        int e = e(h2);
        String sb = h2.toString();
        f(sb);
        return e.c(this.e, sb, this.c.toArray(), d, e);
    }

    public final int d(StringBuilder sb) {
        if (this.f508g == null) {
            return -1;
        }
        sb.append(" LIMIT ?");
        this.c.add(this.f508g);
        return this.c.size() - 1;
    }

    public final int e(StringBuilder sb) {
        if (this.f509h == null) {
            return -1;
        }
        if (this.f508g != null) {
            sb.append(" OFFSET ?");
            this.c.add(this.f509h);
            return this.c.size() - 1;
        }
        throw new IllegalStateException("Offset cannot be set without limit");
    }

    public final void f(String str) {
        if (f505k) {
            q.a.b.d.a("Built SQL for query: " + str);
        }
        if (f506l) {
            q.a.b.d.a("Values for query: " + this.c);
        }
    }

    public final void g() {
        StringBuilder sb = this.b;
        if (sb == null) {
            this.b = new StringBuilder();
        } else if (sb.length() > 0) {
            this.b.append(",");
        }
    }

    public final StringBuilder h() {
        StringBuilder sb = new StringBuilder(q.a.b.i.d.l(this.e.u(), this.f507f, this.e.p(), this.f510i));
        b(sb, this.f507f);
        StringBuilder sb2 = this.b;
        if (sb2 != null && sb2.length() > 0) {
            sb.append(" ORDER BY ");
            sb.append((CharSequence) this.b);
        }
        return sb;
    }

    public f<T> j(int i2) {
        this.f508g = Integer.valueOf(i2);
        return this;
    }

    public List<T> k() {
        return c().d();
    }

    public f<T> l(q.a.b.f... fVarArr) {
        m(" ASC", fVarArr);
        return this;
    }

    public final void m(String str, q.a.b.f... fVarArr) {
        String str2;
        for (q.a.b.f fVar : fVarArr) {
            g();
            a(this.b, fVar);
            if (String.class.equals(fVar.b) && (str2 = this.f511j) != null) {
                this.b.append(str2);
            }
            this.b.append(str);
        }
    }

    public f<T> n(q.a.b.f... fVarArr) {
        m(" DESC", fVarArr);
        return this;
    }

    public T o() {
        return c().e();
    }

    public f<T> p(h hVar, h... hVarArr) {
        this.a.a(hVar, hVarArr);
        return this;
    }

    public f(q.a.b.a<T, ?> aVar, String str) {
        this.e = aVar;
        this.f507f = str;
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.a = new g<>(aVar, str);
        this.f511j = " COLLATE NOCASE";
    }
}
