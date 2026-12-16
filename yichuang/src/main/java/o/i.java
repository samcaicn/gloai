package o;

import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

/* compiled from: CacheControl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class i {
    public final boolean a;
    public final boolean b;
    public final int c;
    public final int d;
    public final boolean e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f262f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f263g;

    /* renamed from: h, reason: collision with root package name */
    public final int f264h;

    /* renamed from: i, reason: collision with root package name */
    public final int f265i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f266j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f267k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f268l;

    /* renamed from: m, reason: collision with root package name */
    @Nullable
    public String f269m;

    /* compiled from: CacheControl.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class a {
        public boolean a;
        public boolean b;
        public int c = -1;
        public int d = -1;
        public int e = -1;

        /* renamed from: f, reason: collision with root package name */
        public boolean f270f;

        /* renamed from: g, reason: collision with root package name */
        public boolean f271g;

        /* renamed from: h, reason: collision with root package name */
        public boolean f272h;

        public i a() {
            return new i(this);
        }

        public a b(int i2, TimeUnit timeUnit) {
            if (i2 >= 0) {
                long seconds = timeUnit.toSeconds(i2);
                this.d = seconds > 2147483647L ? Integer.MAX_VALUE : (int) seconds;
                return this;
            }
            throw new IllegalArgumentException("maxStale < 0: " + i2);
        }

        public a c() {
            this.a = true;
            return this;
        }

        public a d() {
            this.f270f = true;
            return this;
        }
    }

    static {
        a aVar = new a();
        aVar.c();
        aVar.a();
        a aVar2 = new a();
        aVar2.d();
        aVar2.b(Integer.MAX_VALUE, TimeUnit.SECONDS);
        aVar2.a();
    }

    public i(boolean z, boolean z2, int i2, int i3, boolean z3, boolean z4, boolean z5, int i4, int i5, boolean z6, boolean z7, boolean z8, @Nullable String str) {
        this.a = z;
        this.b = z2;
        this.c = i2;
        this.d = i3;
        this.e = z3;
        this.f262f = z4;
        this.f263g = z5;
        this.f264h = i4;
        this.f265i = i5;
        this.f266j = z6;
        this.f267k = z7;
        this.f268l = z8;
        this.f269m = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static o.i k(o.y r22) {
        /*
            Method dump skipped, instructions count: 333
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o.i.k(o.y):o.i");
    }

    public final String a() {
        StringBuilder sb = new StringBuilder();
        if (this.a) {
            sb.append("no-cache, ");
        }
        if (this.b) {
            sb.append("no-store, ");
        }
        if (this.c != -1) {
            sb.append("max-age=");
            sb.append(this.c);
            sb.append(", ");
        }
        if (this.d != -1) {
            sb.append("s-maxage=");
            sb.append(this.d);
            sb.append(", ");
        }
        if (this.e) {
            sb.append("private, ");
        }
        if (this.f262f) {
            sb.append("public, ");
        }
        if (this.f263g) {
            sb.append("must-revalidate, ");
        }
        if (this.f264h != -1) {
            sb.append("max-stale=");
            sb.append(this.f264h);
            sb.append(", ");
        }
        if (this.f265i != -1) {
            sb.append("min-fresh=");
            sb.append(this.f265i);
            sb.append(", ");
        }
        if (this.f266j) {
            sb.append("only-if-cached, ");
        }
        if (this.f267k) {
            sb.append("no-transform, ");
        }
        if (this.f268l) {
            sb.append("immutable, ");
        }
        if (sb.length() == 0) {
            return "";
        }
        sb.delete(sb.length() - 2, sb.length());
        return sb.toString();
    }

    public boolean b() {
        return this.e;
    }

    public boolean c() {
        return this.f262f;
    }

    public int d() {
        return this.c;
    }

    public int e() {
        return this.f264h;
    }

    public int f() {
        return this.f265i;
    }

    public boolean g() {
        return this.f263g;
    }

    public boolean h() {
        return this.a;
    }

    public boolean i() {
        return this.b;
    }

    public boolean j() {
        return this.f266j;
    }

    public String toString() {
        String str = this.f269m;
        if (str != null) {
            return str;
        }
        String a2 = a();
        this.f269m = a2;
        return a2;
    }

    public i(a aVar) {
        this.a = aVar.a;
        this.b = aVar.b;
        this.c = aVar.c;
        this.d = -1;
        this.e = false;
        this.f262f = false;
        this.f263g = false;
        this.f264h = aVar.d;
        this.f265i = aVar.e;
        this.f266j = aVar.f270f;
        this.f267k = aVar.f271g;
        this.f268l = aVar.f272h;
    }
}
