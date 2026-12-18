package com.bytedance.sdk.component.a.b.a_.a_;

import com.bytedance.common.utility.date.DateDef;
import com.bytedance.sdk.component.a.b.aa;
import com.bytedance.sdk.component.a.b.r;
import com.bytedance.sdk.component.a.b.y;
import com.bytedance.ttnet.utils.RetrofitUtils;
import java.util.Date;
import java.util.concurrent.TimeUnit;

/* compiled from: CacheStrategy.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class c {
    public final y a;
    public final aa b;

    c(y yVar, aa aaVar) {
        this.a = yVar;
        this.b = aaVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0056, code lost:
    
        if (r3.l().d() == false) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean a(com.bytedance.sdk.component.a.b.aa r3, com.bytedance.sdk.component.a.b.y r4) {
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
            com.bytedance.sdk.component.a.b.d r0 = r3.l()
            int r0 = r0.c()
            r1 = -1
            if (r0 != r1) goto L5a
            com.bytedance.sdk.component.a.b.d r0 = r3.l()
            boolean r0 = r0.e()
            if (r0 != 0) goto L5a
            com.bytedance.sdk.component.a.b.d r0 = r3.l()
            boolean r0 = r0.d()
            if (r0 == 0) goto L59
            goto L5a
        L59:
            return r2
        L5a:
            com.bytedance.sdk.component.a.b.d r3 = r3.l()
            boolean r3 = r3.b()
            if (r3 != 0) goto L6f
            com.bytedance.sdk.component.a.b.d r3 = r4.f()
            boolean r3 = r3.b()
            if (r3 != 0) goto L6f
            r2 = 1
        L6f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.a.b.a_.a_.c.a(com.bytedance.sdk.component.a.b.aa, com.bytedance.sdk.component.a.b.y):boolean");
    }

    /* compiled from: CacheStrategy.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a {
        final long a;
        final y b;
        final aa c;
        private Date d;
        private String e;
        private Date f;
        private String g;
        private Date h;
        private long i;
        private long j;
        private String k;
        private int l;

        public a(long j, y yVar, aa aaVar) {
            this.l = -1;
            this.a = j;
            this.b = yVar;
            this.c = aaVar;
            if (aaVar != null) {
                this.i = aaVar.m();
                this.j = aaVar.n();
                r g = aaVar.g();
                int a = g.a();
                for (int i = 0; i < a; i++) {
                    String a2 = g.a(i);
                    String b = g.b(i);
                    if ("Date".equalsIgnoreCase(a2)) {
                        this.d = com.bytedance.sdk.component.a.b.a_.c_.d.a(b);
                        this.e = b;
                    } else if ("Expires".equalsIgnoreCase(a2)) {
                        this.h = com.bytedance.sdk.component.a.b.a_.c_.d.a(b);
                    } else if (RetrofitUtils.HNAME_LAST_MODIFIED.equalsIgnoreCase(a2)) {
                        this.f = com.bytedance.sdk.component.a.b.a_.c_.d.a(b);
                        this.g = b;
                    } else if (RetrofitUtils.HNAME_ETAG.equalsIgnoreCase(a2)) {
                        this.k = b;
                    } else if ("Age".equalsIgnoreCase(a2)) {
                        this.l = com.bytedance.sdk.component.a.b.a_.c_.e.b(b, -1);
                    }
                }
            }
        }

        public c a() {
            c b = b();
            return (b.a == null || !this.b.f().i()) ? b : new c(null, null);
        }

        private c b() {
            if (this.c == null) {
                return new c(this.b, null);
            }
            if (this.b.g() && this.c.f() == null) {
                return new c(this.b, null);
            }
            if (!c.a(this.c, this.b)) {
                return new c(this.b, null);
            }
            com.bytedance.sdk.component.a.b.d f = this.b.f();
            if (glide.a() || a(this.b)) {
                return new c(this.b, null);
            }
            com.bytedance.sdk.component.a.b.d l = this.c.l();
            if (l.j()) {
                return new c(null, this.c);
            }
            long d = d();
            long c = c();
            if (glide.c() != -1) {
                c = Math.min(c, TimeUnit.SECONDS.toMillis(glide.c()));
            }
            long j = 0;
            long millis = glide.h() != -1 ? TimeUnit.SECONDS.toMillis(glide.h()) : 0L;
            if (!l.f() && glide.g() != -1) {
                j = TimeUnit.SECONDS.toMillis(glide.g());
            }
            if (!l.a()) {
                long j2 = millis + d;
                if (j2 < j + c) {
                    aa.a i = this.c.i();
                    if (j2 >= c) {
                        i.a("Warning", "110 HttpURLConnection \"Response is stale\"");
                    }
                    if (d > DateDef.DAY && e()) {
                        i.a("Warning", "113 HttpURLConnection \"Heuristic expiration\"");
                    }
                    return new c(null, i.a());
                }
            }
            String str = this.k;
            String str2 = RetrofitUtils.HNAME_IF_MODIFIED_SINCE;
            if (str != null) {
                str2 = RetrofitUtils.HNAME_IF_NONE_MATCH;
            } else if (this.f != null) {
                str = this.g;
            } else if (this.d != null) {
                str = this.e;
            } else {
                return new c(this.b, null);
            }
            r.a b = this.b.c().b();
            com.bytedance.sdk.component.a.b.a_.a_.a.a(b, str2, str);
            return new c(this.b.e().a(b.a()).b(), this.c);
        }

        private long c() {
            if (this.c.l().c() != -1) {
                return TimeUnit.SECONDS.toMillis(r0.c());
            }
            if (this.h != null) {
                Date date = this.d;
                long time = this.h.getTime() - (date != null ? date.getTime() : this.j);
                if (time > 0) {
                    return time;
                }
                return 0L;
            }
            if (this.f == null || this.c.a().a().query() != null) {
                return 0L;
            }
            Date date2 = this.d;
            long time2 = (date2 != null ? date2.getTime() : this.i) - this.f.getTime();
            if (time2 > 0) {
                return time2 / 10;
            }
            return 0L;
        }

        private long d() {
            Date date = this.d;
            long max = date != null ? Math.max(0L, this.j - date.getTime()) : 0L;
            if (this.l != -1) {
                max = Math.max(max, TimeUnit.SECONDS.toMillis(this.l));
            }
            long j = this.j;
            return max + (j - this.i) + (this.a - j);
        }

        private boolean e() {
            return this.c.l().c() == -1 && this.h == null;
        }

        private static boolean a(y yVar) {
            return (yVar.a(RetrofitUtils.HNAME_IF_MODIFIED_SINCE) == null && yVar.a(RetrofitUtils.HNAME_IF_NONE_MATCH) == null) ? false : true;
        }
    }
}
