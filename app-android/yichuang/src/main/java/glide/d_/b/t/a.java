package glide.d_.b.t;

import androidx.annotation.Nullable;
import glide.d_.b.w.r;
import glide.d_.b.w.w;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class a {
    public static Runnable a = new RunnableC0035a();
    public static int b;

    /* renamed from: glide.d_.b.t.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class RunnableC0035a implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            w b;
            Runnable runnable;
            long j;
            r.b().j(a.a);
            if (glide.d_.b.u.o.c(glide.d_.b.n.x())) {
                a.i();
            }
            if (a.b > 0) {
                if (glide.d_.b.u.a.i(glide.d_.b.n.x())) {
                    b = r.b();
                    runnable = a.a;
                    j = 15000;
                } else {
                    b = r.b();
                    runnable = a.a;
                    j = 60000;
                }
                b.f(runnable, j);
            }
        }
    }

    public static void a() {
        b = 40;
        r.b().e(a);
    }

    public static void b() {
        if (!n.e()) {
            n.f();
        }
        if (glide.d_.b.u.o.c(glide.d_.b.n.x()) && n.d(false)) {
            i();
        }
    }

    public static boolean c() {
        return false;
    }

    public static void d() {
    }

    @Nullable
    public static byte[] h() {
        try {
            return com.apm.insight.k.f.l(glide.d_.b.n.z().getConfigUrl(), null, glide.d_.b.k.b.b().toString().getBytes());
        } catch (Throwable th) {
            glide.d_.b.u.p.f(th);
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0063, code lost:
    
        if (glide.d_.b.t.n.c() != false) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static synchronized void i() {
        /*
            java.lang.Class<glide.d_.b.t.a> r0 = glide.d_.b.t.a.class
            monitor-enter(r0)
            int r1 = glide.d_.b.t.a.b     // Catch: java.lang.Throwable -> L68
            r2 = 1
            if (r1 <= 0) goto Lb
            int r1 = r1 - r2
            glide.d_.b.t.a.b = r1     // Catch: java.lang.Throwable -> L68
        Lb:
            java.lang.String r1 = "try fetchApmConfig"
            glide.d_.b.u.p.a(r1)     // Catch: java.lang.Throwable -> L68
            android.content.Context r1 = glide.d_.b.n.x()     // Catch: java.lang.Throwable -> L68
            boolean r1 = glide.d_.b.u.a.i(r1)     // Catch: java.lang.Throwable -> L68
            r3 = 0
            if (r1 == 0) goto L5c
            r1 = 0
            byte[] r4 = h()     // Catch: java.lang.Throwable -> L33
            if (r4 == 0) goto L39
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L33
            java.lang.String r6 = new java.lang.String     // Catch: java.lang.Throwable -> L33
            r6.<init>(r4)     // Catch: java.lang.Throwable -> L33
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L33
            java.lang.String r4 = "data"
            org.json.JSONArray r1 = r5.optJSONArray(r4)     // Catch: java.lang.Throwable -> L33
            goto L39
        L33:
            r4 = move-exception
            java.lang.String r5 = "npth"
            glide.d_.b.u.p.e(r5, r4)     // Catch: java.lang.Throwable -> L68
        L39:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L68
            r4.<init>()     // Catch: java.lang.Throwable -> L68
            java.lang.String r5 = "after fetchApmConfig net "
            r4.append(r5)     // Catch: java.lang.Throwable -> L68
            r4.append(r1)     // Catch: java.lang.Throwable -> L68
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L68
            glide.d_.b.u.p.a(r4)     // Catch: java.lang.Throwable -> L68
            if (r1 == 0) goto L55
            glide.d_.b.w.b.f(r1, r2)     // Catch: java.lang.Throwable -> L68
        L52:
            glide.d_.b.t.a.b = r3     // Catch: java.lang.Throwable -> L68
            goto L66
        L55:
            int r1 = glide.d_.b.t.a.b     // Catch: java.lang.Throwable -> L68
            int r1 = r1 + (-10)
            glide.d_.b.t.a.b = r1     // Catch: java.lang.Throwable -> L68
            goto L66
        L5c:
            glide.d_.b.t.n.f()     // Catch: java.lang.Throwable -> L68
            boolean r1 = glide.d_.b.t.n.c()     // Catch: java.lang.Throwable -> L68
            if (r1 == 0) goto L66
            goto L52
        L66:
            monitor-exit(r0)
            return
        L68:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: glide.d_.b.t.a.i():void");
    }
}
