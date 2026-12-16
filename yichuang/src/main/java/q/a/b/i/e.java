package q.a.b.i;

/* compiled from: TableStatements.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    public final q.a.b.g.a f85633a;

    /* renamed from: b, reason: collision with root package name */
    public final String f85634b;

    /* renamed from: c, reason: collision with root package name */
    public final String[] f85635c;

    /* renamed from: d, reason: collision with root package name */
    public final String[] f85636d;

    /* renamed from: e, reason: collision with root package name */
    public q.a.b.g.c f85637e;

    /* renamed from: f, reason: collision with root package name */
    public q.a.b.g.c f85638f;

    /* renamed from: g, reason: collision with root package name */
    public q.a.b.g.c f85639g;

    /* renamed from: h, reason: collision with root package name */
    public q.a.b.g.c f85640h;

    /* renamed from: i, reason: collision with root package name */
    public volatile String f85641i;

    /* renamed from: j, reason: collision with root package name */
    public volatile String f85642j;

    public e(q.a.b.g.a aVar, String str, String[] strArr, String[] strArr2) {
        this.f85633a = aVar;
        this.f85634b = str;
        this.f85635c = strArr;
        this.f85636d = strArr2;
    }

    public q.a.b.g.c a() {
        if (this.f85640h == null) {
            this.f85640h = this.f85633a.c(d.i(this.f85634b));
        }
        return this.f85640h;
    }

    public q.a.b.g.c b() {
        if (this.f85639g == null) {
            q.a.b.g.c c2 = this.f85633a.c(d.j(this.f85634b, this.f85636d));
            synchronized (this) {
                if (this.f85639g == null) {
                    this.f85639g = c2;
                }
            }
            if (this.f85639g != c2) {
                c2.close();
            }
        }
        return this.f85639g;
    }

    public q.a.b.g.c c() {
        if (this.f85637e == null) {
            q.a.b.g.c c2 = this.f85633a.c(d.k("INSERT OR REPLACE INTO ", this.f85634b, this.f85635c));
            synchronized (this) {
                if (this.f85637e == null) {
                    this.f85637e = c2;
                }
            }
            if (this.f85637e != c2) {
                c2.close();
            }
        }
        return this.f85637e;
    }

    public String d() {
        if (this.f85641i == null) {
            this.f85641i = d.l(this.f85634b, "T", this.f85635c, false);
        }
        return this.f85641i;
    }

    public String e() {
        if (this.f85642j == null) {
            StringBuilder sb = new StringBuilder(d());
            sb.append("WHERE ");
            d.e(sb, "T", this.f85636d);
            this.f85642j = sb.toString();
        }
        return this.f85642j;
    }

    public q.a.b.g.c f() {
        if (this.f85638f == null) {
            q.a.b.g.c c2 = this.f85633a.c(d.m(this.f85634b, this.f85635c, this.f85636d));
            synchronized (this) {
                if (this.f85638f == null) {
                    this.f85638f = c2;
                }
            }
            if (this.f85638f != c2) {
                c2.close();
            }
        }
        return this.f85638f;
    }
}
