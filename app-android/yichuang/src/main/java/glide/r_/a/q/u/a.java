package glide.r_.a.q.u;

/* compiled from: BannerDataBean.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public Integer f80945a;

    /* renamed from: b, reason: collision with root package name */
    public String f80946b;

    /* renamed from: c, reason: collision with root package name */
    public String f80947c;

    /* renamed from: d, reason: collision with root package name */
    public long f80948d;

    /* renamed from: e, reason: collision with root package name */
    public long f80949e;

    /* renamed from: f, reason: collision with root package name */
    public int f80950f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f80951g = false;

    /* renamed from: h, reason: collision with root package name */
    public long f80952h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f80953i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f80954j;

    public a(Integer num, String str, int i2, long j2) {
        this.f80950f = 1;
        this.f80945a = num;
        this.f80947c = str;
        this.f80950f = i2;
        this.f80952h = j2;
    }

    public a(String str, String str2, int i2, long j2, long j3, long j4) {
        this.f80950f = 1;
        this.f80946b = str;
        this.f80947c = str2;
        this.f80950f = i2;
        this.f80952h = j2;
        if (j2 == 0) {
            this.f80952h = 3000L;
        }
        this.f80948d = j3;
        this.f80949e = j4;
    }

    public long a() {
        return this.f80952h;
    }

    public long b() {
        return this.f80949e;
    }

    public boolean c() {
        return this.f80954j;
    }

    public boolean d() {
        return this.f80953i;
    }

    public boolean e() {
        return this.f80951g;
    }

    public void f(boolean z) {
        this.f80953i = z;
    }

    public void g(boolean z) {
    }

    public void h(boolean z) {
        this.f80951g = z;
    }
}
