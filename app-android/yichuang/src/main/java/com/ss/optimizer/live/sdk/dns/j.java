package com.ss.optimizer.live.sdk.dns;

import java.util.concurrent.Callable;
import java.util.regex.Pattern;

/* compiled from: PingTask.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
class j implements Callable<i> {
    private static Pattern a;
    private final String b;
    private final int c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public j(String str, int i) {
        this.b = str;
        this.c = i;
        if (a == null) {
            a = Pattern.compile(".*?icmp_seq=(\\d+).*?ttl=(\\d+).*?time=([\\d^\\.]+|[1-9]\\d*\\.\\d*|0\\.\\d*[1-9]\\d*).*?ms");
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0047 A[Catch: all -> 0x0094, TRY_LEAVE, TryCatch #2 {all -> 0x0094, blocks: (B:11:0x0032, B:12:0x0041, B:14:0x0047, B:17:0x0054, B:23:0x0076), top: B:10:0x0032 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0076 A[EDGE_INSN: B:22:0x0076->B:23:0x0076 BREAK  A[LOOP:0: B:12:0x0041->B:20:0x0041], SYNTHETIC] */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.ss.optimizer.live.sdk.dns.i call() throws java.lang.Exception {
        /*
            r12 = this;
            int r0 = r12.c
            r1 = 0
            if (r0 != 0) goto Ld
            com.ss.optimizer.live.sdk.dns.i r2 = new com.ss.optimizer.live.sdk.dns.i
            java.lang.String r3 = r12.b
            r2.<init>(r3, r1, r0)
            return r2
        Ld:
            java.util.Locale r0 = java.util.Locale.ENGLISH     // Catch: java.lang.Throwable -> L99
            java.lang.String r2 = "ping -c %1$d %2$s"
            r3 = 2
            java.lang.Object[] r4 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> L99
            r5 = 0
            int r6 = r12.c     // Catch: java.lang.Throwable -> L99
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch: java.lang.Throwable -> L99
            r4[r5] = r6     // Catch: java.lang.Throwable -> L99
            java.lang.String r5 = r12.b     // Catch: java.lang.Throwable -> L99
            r6 = 1
            r4[r6] = r5     // Catch: java.lang.Throwable -> L99
            java.lang.String r0 = java.lang.String.format(r0, r2, r4)     // Catch: java.lang.Throwable -> L99
            java.lang.Runtime r2 = java.lang.Runtime.getRuntime()     // Catch: java.lang.Throwable -> L99
            java.lang.Process r0 = r2.exec(r0)     // Catch: java.lang.Throwable -> L99
            java.io.InputStream r2 = r0.getInputStream()     // Catch: java.lang.Throwable -> L96
            java.io.BufferedReader r4 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L94
            java.io.InputStreamReader r5 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L94
            r5.<init>(r2)     // Catch: java.lang.Throwable -> L94
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L94
            java.util.ArrayList r5 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L94
            r5.<init>()     // Catch: java.lang.Throwable -> L94
        L41:
            java.lang.String r7 = r4.readLine()     // Catch: java.lang.Throwable -> L94
            if (r7 == 0) goto L76
            java.util.regex.Pattern r8 = com.ss.optimizer.live.sdk.dns.j.a     // Catch: java.lang.Throwable -> L94
            java.util.regex.Matcher r7 = r8.matcher(r7)     // Catch: java.lang.Throwable -> L94
            boolean r8 = r7.matches()     // Catch: java.lang.Throwable -> L94
            if (r8 != 0) goto L54
            goto L41
        L54:
            java.lang.String r8 = r7.group(r6)     // Catch: java.lang.Exception -> L41 java.lang.Throwable -> L94
            int r8 = java.lang.Integer.parseInt(r8)     // Catch: java.lang.Exception -> L41 java.lang.Throwable -> L94
            java.lang.String r9 = r7.group(r3)     // Catch: java.lang.Exception -> L41 java.lang.Throwable -> L94
            long r9 = java.lang.Long.parseLong(r9)     // Catch: java.lang.Exception -> L41 java.lang.Throwable -> L94
            r11 = 3
            java.lang.String r7 = r7.group(r11)     // Catch: java.lang.Exception -> L41 java.lang.Throwable -> L94
            float r7 = java.lang.Float.parseFloat(r7)     // Catch: java.lang.Exception -> L41 java.lang.Throwable -> L94
            com.ss.optimizer.live.sdk.dns.a.a r11 = new com.ss.optimizer.live.sdk.dns.a.a     // Catch: java.lang.Exception -> L41 java.lang.Throwable -> L94
            r11.<init>(r8, r9, r7)     // Catch: java.lang.Exception -> L41 java.lang.Throwable -> L94
            r5.add(r11)     // Catch: java.lang.Exception -> L41 java.lang.Throwable -> L94
            goto L41
        L76:
            com.ss.optimizer.live.sdk.dns.i r3 = new com.ss.optimizer.live.sdk.dns.i     // Catch: java.lang.Throwable -> L94
            java.lang.String r4 = r12.b     // Catch: java.lang.Throwable -> L94
            int r6 = r12.c     // Catch: java.lang.Throwable -> L94
            r3.<init>(r4, r5, r6)     // Catch: java.lang.Throwable -> L94
            if (r2 == 0) goto L89
            r2.close()     // Catch: java.io.IOException -> L85
            goto L89
        L85:
            r1 = move-exception
            r1.printStackTrace()
        L89:
            if (r0 == 0) goto L93
            r0.destroy()     // Catch: java.lang.Throwable -> L8f
            goto L93
        L8f:
            r0 = move-exception
            r0.printStackTrace()
        L93:
            return r3
        L94:
            r3 = move-exception
            goto L9c
        L96:
            r3 = move-exception
            r2 = r1
            goto L9c
        L99:
            r3 = move-exception
            r0 = r1
            r2 = r0
        L9c:
            r3.printStackTrace()     // Catch: java.lang.Throwable -> Lbd
            if (r2 == 0) goto La9
            r2.close()     // Catch: java.io.IOException -> La5
            goto La9
        La5:
            r2 = move-exception
            r2.printStackTrace()
        La9:
            if (r0 == 0) goto Lb3
            r0.destroy()     // Catch: java.lang.Throwable -> Laf
            goto Lb3
        Laf:
            r0 = move-exception
            r0.printStackTrace()
        Lb3:
            com.ss.optimizer.live.sdk.dns.i r0 = new com.ss.optimizer.live.sdk.dns.i
            java.lang.String r2 = r12.b
            int r3 = r12.c
            r0.<init>(r2, r1, r3)
            return r0
        Lbd:
            r1 = move-exception
            if (r2 == 0) goto Lc8
            r2.close()     // Catch: java.io.IOException -> Lc4
            goto Lc8
        Lc4:
            r2 = move-exception
            r2.printStackTrace()
        Lc8:
            if (r0 == 0) goto Ld2
            r0.destroy()     // Catch: java.lang.Throwable -> Lce
            goto Ld2
        Lce:
            r0 = move-exception
            r0.printStackTrace()
        Ld2:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.optimizer.live.sdk.dns.j.call():com.ss.optimizer.live.sdk.dns.i");
    }
}
