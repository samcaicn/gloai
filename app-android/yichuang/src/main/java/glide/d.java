package glide;

import java.util.concurrent.TimeUnit;
import java.util.zip.ZipUtils;
import javax.annotation.Nullable;

/* compiled from: CacheControl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public static final d f77287a = new a().a().c();

    /* renamed from: b, reason: collision with root package name */
    public static final d f77288b = new a().b().a(Integer.MAX_VALUE, TimeUnit.SECONDS).c();

    /* renamed from: c, reason: collision with root package name */
    @Nullable
    String f77289c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f77290d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f77291e;

    /* renamed from: f, reason: collision with root package name */
    private final int f77292f;

    /* renamed from: g, reason: collision with root package name */
    private final int f77293g;

    /* renamed from: h, reason: collision with root package name */
    private final boolean f77294h;

    /* renamed from: i, reason: collision with root package name */
    private final boolean f77295i;

    /* renamed from: j, reason: collision with root package name */
    private final boolean f77296j;

    /* renamed from: k, reason: collision with root package name */
    private final int f77297k;

    /* renamed from: l, reason: collision with root package name */
    private final int f77298l;

    /* renamed from: m, reason: collision with root package name */
    private final boolean f77299m;

    /* renamed from: n, reason: collision with root package name */
    private final boolean f77300n;

    /* renamed from: o, reason: collision with root package name */
    private final boolean f77301o;

    /* compiled from: CacheControl.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        boolean f77302a;

        /* renamed from: b, reason: collision with root package name */
        boolean f77303b;

        /* renamed from: c, reason: collision with root package name */
        int f77304c = -1;

        /* renamed from: d, reason: collision with root package name */
        int f77305d = -1;

        /* renamed from: e, reason: collision with root package name */
        int f77306e = -1;

        /* renamed from: f, reason: collision with root package name */
        boolean f77307f;

        /* renamed from: g, reason: collision with root package name */
        boolean f77308g;

        /* renamed from: h, reason: collision with root package name */
        boolean f77309h;

        public a a() {
            this.f77302a = true;
            return this;
        }

        public a a(int i2, TimeUnit timeUnit) {
            if (i2 >= 0) {
                long seconds = timeUnit.toSeconds(i2);
                this.f77305d = seconds > ZipUtils.UPPER_UNIXTIME_BOUND ? Integer.MAX_VALUE : (int) seconds;
                return this;
            }
            throw new IllegalArgumentException("maxStale < 0: " + i2);
        }

        public a b() {
            this.f77307f = true;
            return this;
        }

        public d c() {
            return new d(this);
        }
    }

    d(a aVar) {
        this.f77290d = aVar.f77302a;
        this.f77291e = aVar.f77303b;
        this.f77292f = aVar.f77304c;
        this.f77293g = -1;
        this.f77294h = false;
        this.f77295i = false;
        this.f77296j = false;
        this.f77297k = aVar.f77305d;
        this.f77298l = aVar.f77306e;
        this.f77299m = aVar.f77307f;
        this.f77300n = aVar.f77308g;
        this.f77301o = aVar.f77309h;
    }

    private d(boolean z, boolean z2, int i2, int i3, boolean z3, boolean z4, boolean z5, int i4, int i5, boolean z6, boolean z7, boolean z8, @Nullable String str) {
        this.f77290d = z;
        this.f77291e = z2;
        this.f77292f = i2;
        this.f77293g = i3;
        this.f77294h = z3;
        this.f77295i = z4;
        this.f77296j = z5;
        this.f77297k = i4;
        this.f77298l = i5;
        this.f77299m = z6;
        this.f77300n = z7;
        this.f77301o = z8;
        this.f77289c = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static glide.d a(glide.s r22) {
        /*
            Method dump skipped, instructions count: 333
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: glide.d_.a(glide.s):glide.d");
    }

    private String k() {
        StringBuilder sb = new StringBuilder();
        if (this.f77290d) {
            sb.append("no-cache, ");
        }
        if (this.f77291e) {
            sb.append("no-store, ");
        }
        if (this.f77292f != -1) {
            sb.append("max-age=");
            sb.append(this.f77292f);
            sb.append(", ");
        }
        if (this.f77293g != -1) {
            sb.append("s-maxage=");
            sb.append(this.f77293g);
            sb.append(", ");
        }
        if (this.f77294h) {
            sb.append("private, ");
        }
        if (this.f77295i) {
            sb.append("public, ");
        }
        if (this.f77296j) {
            sb.append("must-revalidate, ");
        }
        if (this.f77297k != -1) {
            sb.append("max-stale=");
            sb.append(this.f77297k);
            sb.append(", ");
        }
        if (this.f77298l != -1) {
            sb.append("min-fresh=");
            sb.append(this.f77298l);
            sb.append(", ");
        }
        if (this.f77299m) {
            sb.append("only-if-cached, ");
        }
        if (this.f77300n) {
            sb.append("no-transform, ");
        }
        if (this.f77301o) {
            sb.append("immutable, ");
        }
        if (sb.length() == 0) {
            return "";
        }
        sb.delete(sb.length() - 2, sb.length());
        return sb.toString();
    }

    public boolean a() {
        return this.f77290d;
    }

    public boolean b() {
        return this.f77291e;
    }

    public int c() {
        return this.f77292f;
    }

    public boolean d() {
        return this.f77294h;
    }

    public boolean e() {
        return this.f77295i;
    }

    public boolean f() {
        return this.f77296j;
    }

    public int g() {
        return this.f77297k;
    }

    public int h() {
        return this.f77298l;
    }

    public boolean i() {
        return this.f77299m;
    }

    public boolean j() {
        return this.f77301o;
    }

    public String toString() {
        String str = this.f77289c;
        if (str != null) {
            return str;
        }
        String k2 = k();
        this.f77289c = k2;
        return k2;
    }
}
