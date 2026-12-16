package f.a.a;

import com.ss.android.common.util.NetworkUtils;
import f.aa;
import f.ac;
import f.s;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

/* compiled from: CacheStrategy.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class c {

    @Nullable
    public final aa a;

    @Nullable
    public final ac b;

    c(aa aaVar, ac acVar) {
        this.a = aaVar;
        this.b = acVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0056, code lost:
    
        if (r3.n().d() == false) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean a(f.ac r3, f.aa r4) {
        /*
            int r0 = r3.c()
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
            java.lang.String r0 = r3.a(r0)
            if (r0 != 0) goto L5a
            f.d r0 = r3.n()
            int r0 = r0.c()
            r1 = -1
            if (r0 != r1) goto L5a
            f.d r0 = r3.n()
            boolean r0 = r0.e()
            if (r0 != 0) goto L5a
            f.d r0 = r3.n()
            boolean r0 = r0.d()
            if (r0 == 0) goto L59
            goto L5a
        L59:
            return r2
        L5a:
            f.d r3 = r3.n()
            boolean r3 = r3.b()
            if (r3 != 0) goto L6f
            f.d r3 = r4.g()
            boolean r3 = r3.b()
            if (r3 != 0) goto L6f
            r2 = 1
        L6f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: f.a.a.c.a(f.ac, f.aa):boolean");
    }

    /* compiled from: CacheStrategy.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class a {
        final long a;
        final aa b;
        final ac c;

        /* renamed from: d, reason: collision with root package name */
        private Date f1394d;

        /* renamed from: e, reason: collision with root package name */
        private String f1395e;

        /* renamed from: f, reason: collision with root package name */
        private Date f1396f;

        /* renamed from: g, reason: collision with root package name */
        private String f1397g;
        private Date h;
        private long i;
        private long j;
        private String k;
        private int l;

        public a(long j, aa aaVar, ac acVar) {
            this.l = -1;
            this.a = j;
            this.b = aaVar;
            this.c = acVar;
            if (acVar != null) {
                this.i = acVar.o();
                this.j = acVar.p();
                s g2 = acVar.g();
                int a = g2.a();
                for (int i = 0; i < a; i++) {
                    String a2 = g2.a(i);
                    String b = g2.b(i);
                    if ("Date".equalsIgnoreCase(a2)) {
                        this.f1394d = f.a.c.d.a(b);
                        this.f1395e = b;
                    } else if ("Expires".equalsIgnoreCase(a2)) {
                        this.h = f.a.c.d.a(b);
                    } else if ("Last-Modified".equalsIgnoreCase(a2)) {
                        this.f1396f = f.a.c.d.a(b);
                        this.f1397g = b;
                    } else if (NetworkUtils.HNAME_ETAG.equalsIgnoreCase(a2)) {
                        this.k = b;
                    } else if ("Age".equalsIgnoreCase(a2)) {
                        this.l = f.a.c.e.b(b, -1);
                    }
                }
            }
        }

        public c a() {
            c b = b();
            return (b.a == null || !this.b.g().i()) ? b : new c(null, null);
        }

        private c b() {
            if (this.c == null) {
                return new c(this.b, null);
            }
            if (this.b.h() && this.c.f() == null) {
                return new c(this.b, null);
            }
            if (!c.a(this.c, this.b)) {
                return new c(this.b, null);
            }
            f.d g2 = this.b.g();
            if (g2.a() || a(this.b)) {
                return new c(this.b, null);
            }
            f.d n = this.c.n();
            if (n.j()) {
                return new c(null, this.c);
            }
            long d2 = d();
            long c = c();
            if (g2.c() != -1) {
                c = Math.min(c, TimeUnit.SECONDS.toMillis(g2.c()));
            }
            long j = 0;
            long millis = g2.h() != -1 ? TimeUnit.SECONDS.toMillis(g2.h()) : 0L;
            if (!n.f() && g2.g() != -1) {
                j = TimeUnit.SECONDS.toMillis(g2.g());
            }
            if (!n.a()) {
                long j2 = millis + d2;
                if (j2 < j + c) {
                    ac.a i = this.c.i();
                    if (j2 >= c) {
                        i.a("Warning", "110 HttpURLConnection \"Response is stale\"");
                    }
                    if (d2 > 86400000 && e()) {
                        i.a("Warning", "113 HttpURLConnection \"Heuristic expiration\"");
                    }
                    return new c(null, i.a());
                }
            }
            String str = this.k;
            String str2 = NetworkUtils.HNAME_IF_MODIFIED_SINCE;
            if (str != null) {
                str2 = NetworkUtils.HNAME_IF_NONE_MATCH;
            } else if (this.f1396f != null) {
                str = this.f1397g;
            } else if (this.f1394d != null) {
                str = this.f1395e;
            } else {
                return new c(this.b, null);
            }
            s.a d3 = this.b.c().d();
            f.a.a.a.a(d3, str2, str);
            return new c(this.b.f().a(d3.a()).c(), this.c);
        }

        private long c() {
            if (this.c.n().c() != -1) {
                return TimeUnit.SECONDS.toMillis(r0.c());
            }
            if (this.h != null) {
                Date date = this.f1394d;
                long time = this.h.getTime() - (date != null ? date.getTime() : this.j);
                if (time > 0) {
                    return time;
                }
                return 0L;
            }
            if (this.f1396f == null || this.c.a().a().query() != null) {
                return 0L;
            }
            Date date2 = this.f1394d;
            long time2 = (date2 != null ? date2.getTime() : this.i) - this.f1396f.getTime();
            if (time2 > 0) {
                return time2 / 10;
            }
            return 0L;
        }

        private long d() {
            Date date = this.f1394d;
            long max = date != null ? Math.max(0L, this.j - date.getTime()) : 0L;
            if (this.l != -1) {
                max = Math.max(max, TimeUnit.SECONDS.toMillis(this.l));
            }
            long j = this.j;
            return max + (j - this.i) + (this.a - j);
        }

        private boolean e() {
            return this.c.n().c() == -1 && this.h == null;
        }

        private static boolean a(aa aaVar) {
            return (aaVar.b(NetworkUtils.HNAME_IF_MODIFIED_SINCE) == null && aaVar.b(NetworkUtils.HNAME_IF_NONE_MATCH) == null) ? false : true;
        }
    }
}
