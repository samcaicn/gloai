package com.apm.insight.k;

import android.content.Context;
import com.apm.insight.runtime.v;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static Runnable f660a = new Runnable() { // from class: com.apm.insight.k.a.1
        @Override // java.lang.Runnable
        public void run() {
            v b2;
            Runnable runnable;
            long j;
            com.apm.insight.runtime.q.b().b(a.f660a);
            if (com.apm.insight.l.p.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.apm.insight.g.g(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
                a.i();
            }
            if (a.f661b > 0) {
                if (com.apm.insight.l.a.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.apm.insight.g.g(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
                    b2 = com.apm.insight.runtime.q.b();
                    runnable = a.f660a;
                    j = 15000;
                } else {
                    b2 = com.apm.insight.runtime.q.b();
                    runnable = a.f660a;
                    j = 60000;
                }
                b2.a(runnable, j);
            }
        }
    };

    /* renamed from: b, reason: collision with root package name */
    private static int f661b = 0;

    public static void a() {
        f661b = 40;
        com.apm.insight.runtime.q.b().a(f660a);
    }

    public static void b() {
        if (!o.b()) {
            o.c();
        }
        if (com.apm.insight.l.p.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.apm.insight.g.g(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) && o.a(false)) {
            i();
        }
    }

    public static boolean c() {
        return false;
    }

    public static void d() {
    }

    private static byte[] h() {
        try {
            return f.a(com.apm.insight.g.i().getConfigUrl(), (Map<String, String>) null, com.apm.insight.entity.b.a().toString().getBytes());
        } catch (Throwable th) {
            com.apm.insight.l.q.a(th);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0074, code lost:
    
        if (com.apm.insight.k.o.a() != false) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static synchronized void i() {
        /*
            java.lang.Class<com.apm.insight.k.a> r0 = com.apm.insight.k.a.class
            monitor-enter(r0)
            int r1 = com.apm.insight.k.a.f661b     // Catch: java.lang.Throwable -> L79
            r2 = 1
            if (r1 <= 0) goto Lb
            int r1 = r1 - r2
            com.apm.insight.k.a.f661b = r1     // Catch: java.lang.Throwable -> L79
        Lb:
            java.lang.String r1 = "try fetchApmConfig"
            com.apm.insight.l.q.a(r1)     // Catch: java.lang.Throwable -> L79
            android.content.Context r1 = com.apm.insight.g.g()     // Catch: java.lang.Throwable -> L79
            java.lang.String r3 = "com.byted.broadcast.lite"
            android.content.Context r1 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r1, r3)     // Catch: java.lang.Throwable -> L79
            java.lang.Class<android.content.Context> r3 = android.content.Context.class
            java.lang.String r4 = "com.byted.broadcast.lite"
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r3, r4)     // Catch: java.lang.Throwable -> L79
            android.content.Context r1 = (android.content.Context) r1     // Catch: java.lang.Throwable -> L79
            boolean r1 = com.apm.insight.l.a.b(r1)     // Catch: java.lang.Throwable -> L79
            r3 = 0
            if (r1 == 0) goto L6d
            r1 = 0
            byte[] r4 = h()     // Catch: java.lang.Throwable -> L44
            if (r4 == 0) goto L4a
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L44
            java.lang.String r6 = new java.lang.String     // Catch: java.lang.Throwable -> L44
            r6.<init>(r4)     // Catch: java.lang.Throwable -> L44
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L44
            java.lang.String r4 = "data"
            org.json.JSONArray r1 = r5.optJSONArray(r4)     // Catch: java.lang.Throwable -> L44
            goto L4a
        L44:
            r4 = move-exception
            java.lang.String r5 = "npth"
            com.apm.insight.l.q.a(r5, r4)     // Catch: java.lang.Throwable -> L79
        L4a:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L79
            r4.<init>()     // Catch: java.lang.Throwable -> L79
            java.lang.String r5 = "after fetchApmConfig net "
            r4.append(r5)     // Catch: java.lang.Throwable -> L79
            r4.append(r1)     // Catch: java.lang.Throwable -> L79
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L79
            com.apm.insight.l.q.a(r4)     // Catch: java.lang.Throwable -> L79
            if (r1 == 0) goto L66
            com.apm.insight.runtime.a.a(r1, r2)     // Catch: java.lang.Throwable -> L79
        L63:
            com.apm.insight.k.a.f661b = r3     // Catch: java.lang.Throwable -> L79
            goto L77
        L66:
            int r1 = com.apm.insight.k.a.f661b     // Catch: java.lang.Throwable -> L79
            int r1 = r1 + (-10)
            com.apm.insight.k.a.f661b = r1     // Catch: java.lang.Throwable -> L79
            goto L77
        L6d:
            com.apm.insight.k.o.c()     // Catch: java.lang.Throwable -> L79
            boolean r1 = com.apm.insight.k.o.a()     // Catch: java.lang.Throwable -> L79
            if (r1 == 0) goto L77
            goto L63
        L77:
            monitor-exit(r0)
            return
        L79:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.k.a.i():void");
    }
}
