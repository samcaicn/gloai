package o.l0.g;

import io.netty.handler.codec.http.HttpHeaders;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import o.g0;
import o.i;
import o.i0;
import o.y;

/* compiled from: CacheStrategy.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class c {

    @Nullable
    public final g0 a;

    @Nullable
    public final i0 b;

    /* compiled from: CacheStrategy.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static class a {
        public final long a;
        public final g0 b;
        public final i0 c;
        public Date d;
        public String e;

        /* renamed from: f, reason: collision with root package name */
        public Date f296f;

        /* renamed from: g, reason: collision with root package name */
        public String f297g;

        /* renamed from: h, reason: collision with root package name */
        public Date f298h;

        /* renamed from: i, reason: collision with root package name */
        public long f299i;

        /* renamed from: j, reason: collision with root package name */
        public long f300j;

        /* renamed from: k, reason: collision with root package name */
        public String f301k;

        /* renamed from: l, reason: collision with root package name */
        public int f302l;

        public a(long j2, g0 g0Var, i0 i0Var) {
            this.f302l = -1;
            this.a = j2;
            this.b = g0Var;
            this.c = i0Var;
            if (i0Var != null) {
                this.f299i = i0Var.W();
                this.f300j = i0Var.U();
                y N = i0Var.N();
                int h2 = N.h();
                for (int i2 = 0; i2 < h2; i2++) {
                    String e = N.e(i2);
                    String i3 = N.i(i2);
                    if ("Date".equalsIgnoreCase(e)) {
                        this.d = o.l0.i.d.b(i3);
                        this.e = i3;
                    } else if ("Expires".equalsIgnoreCase(e)) {
                        this.f298h = o.l0.i.d.b(i3);
                    } else if ("Last-Modified".equalsIgnoreCase(e)) {
                        this.f296f = o.l0.i.d.b(i3);
                        this.f297g = i3;
                    } else if (HttpHeaders.Names.ETAG.equalsIgnoreCase(e)) {
                        this.f301k = i3;
                    } else if (HttpHeaders.Names.AGE.equalsIgnoreCase(e)) {
                        this.f302l = o.l0.i.e.f(i3, -1);
                    }
                }
            }
        }

        public static boolean e(g0 g0Var) {
            return (g0Var.c("If-Modified-Since") == null && g0Var.c(HttpHeaders.Names.IF_NONE_MATCH) == null) ? false : true;
        }

        public final long a() {
            Date date = this.d;
            long max = date != null ? Math.max(0L, this.f300j - date.getTime()) : 0L;
            int i2 = this.f302l;
            if (i2 != -1) {
                max = Math.max(max, TimeUnit.SECONDS.toMillis(i2));
            }
            long j2 = this.f300j;
            return max + (j2 - this.f299i) + (this.a - j2);
        }

        public final long b() {
            long j2;
            long j3;
            if (this.c.c().d() != -1) {
                return TimeUnit.SECONDS.toMillis(r0.d());
            }
            if (this.f298h != null) {
                Date date = this.d;
                if (date != null) {
                    j3 = date.getTime();
                } else {
                    j3 = this.f300j;
                }
                long time = this.f298h.getTime() - j3;
                if (time > 0) {
                    return time;
                }
                return 0L;
            }
            if (this.f296f == null || this.c.V().j().z() != null) {
                return 0L;
            }
            Date date2 = this.d;
            if (date2 != null) {
                j2 = date2.getTime();
            } else {
                j2 = this.f299i;
            }
            long time2 = j2 - this.f296f.getTime();
            if (time2 > 0) {
                return time2 / 10;
            }
            return 0L;
        }

        public c c() {
            c d = d();
            return (d.a == null || !this.b.b().j()) ? d : new c(null, null);
        }

        public final c d() {
            if (this.c == null) {
                return new c(this.b, null);
            }
            if (this.b.f() && this.c.K() == null) {
                return new c(this.b, null);
            }
            if (!c.a(this.c, this.b)) {
                return new c(this.b, null);
            }
            i b = this.b.b();
            if (!b.h() && !e(this.b)) {
                i c = this.c.c();
                long a = a();
                long b2 = b();
                if (b.d() != -1) {
                    b2 = Math.min(b2, TimeUnit.SECONDS.toMillis(b.d()));
                }
                long j2 = 0;
                long millis = b.f() != -1 ? TimeUnit.SECONDS.toMillis(b.f()) : 0L;
                if (!c.g() && b.e() != -1) {
                    j2 = TimeUnit.SECONDS.toMillis(b.e());
                }
                if (!c.h()) {
                    long j3 = millis + a;
                    if (j3 < j2 + b2) {
                        i0.a R = this.c.R();
                        if (j3 >= b2) {
                            R.a(HttpHeaders.Names.WARNING, "110 HttpURLConnection \"Response is stale\"");
                        }
                        if (a > 86400000 && f()) {
                            R.a(HttpHeaders.Names.WARNING, "113 HttpURLConnection \"Heuristic expiration\"");
                        }
                        return new c(null, R.c());
                    }
                }
                String str = this.f301k;
                String str2 = "If-Modified-Since";
                if (str != null) {
                    str2 = HttpHeaders.Names.IF_NONE_MATCH;
                } else if (this.f296f != null) {
                    str = this.f297g;
                } else if (this.d != null) {
                    str = this.e;
                } else {
                    return new c(this.b, null);
                }
                y.a f2 = this.b.e().f();
                o.l0.c.a.b(f2, str2, str);
                g0.a h2 = this.b.h();
                h2.f(f2.f());
                return new c(h2.b(), this.c);
            }
            return new c(this.b, null);
        }

        public final boolean f() {
            return this.c.c().d() == -1 && this.f298h == null;
        }
    }

    public c(g0 g0Var, i0 i0Var) {
        this.a = g0Var;
        this.b = i0Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0056, code lost:
    
        if (r3.c().b() == false) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean a(o.i0 r3, o.g0 r4) {
        /*
            int r0 = r3.d()
            r1 = 200(0xc8, float:2.8E-43)
            r2 = 0
            if (r0 == r1) goto L5a
            r1 = 410(0x19a, float:5.75E-43)
            if (r0 == r1) goto L5a
            r1 = 414(0x19e, float:5.8E-43)
            if (r0 == r1) goto L5a
            r1 = 501(0x1f5, float:7.02E-43)
            if (r0 == r1) goto L5a
            r1 = 203(0xcb, float:2.84E-43)
            if (r0 == r1) goto L5a
            r1 = 204(0xcc, float:2.86E-43)
            if (r0 == r1) goto L5a
            r1 = 307(0x133, float:4.3E-43)
            if (r0 == r1) goto L31
            r1 = 308(0x134, float:4.32E-43)
            if (r0 == r1) goto L5a
            r1 = 404(0x194, float:5.66E-43)
            if (r0 == r1) goto L5a
            r1 = 405(0x195, float:5.68E-43)
            if (r0 == r1) goto L5a
            switch(r0) {
                case 300: goto L5a;
                case 301: goto L5a;
                case 302: goto L31;
                default: goto L30;
            }
        L30:
            goto L59
        L31:
            java.lang.String r0 = "Expires"
            java.lang.String r0 = r3.L(r0)
            if (r0 != 0) goto L5a
            o.i r0 = r3.c()
            int r0 = r0.d()
            r1 = -1
            if (r0 != r1) goto L5a
            o.i r0 = r3.c()
            boolean r0 = r0.c()
            if (r0 != 0) goto L5a
            o.i r0 = r3.c()
            boolean r0 = r0.b()
            if (r0 == 0) goto L59
            goto L5a
        L59:
            return r2
        L5a:
            o.i r3 = r3.c()
            boolean r3 = r3.i()
            if (r3 != 0) goto L6f
            o.i r3 = r4.b()
            boolean r3 = r3.i()
            if (r3 != 0) goto L6f
            r2 = 1
        L6f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: o.l0.g.c.a(o.i0, o.g0):boolean");
    }
}
