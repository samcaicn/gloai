package com.bytedance.framwork.core.b.f;

/* compiled from: DeviceUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b {
    /* JADX WARN: Code restructure failed: missing block: B:26:0x003b, code lost:
    
        if (r0 == null) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String a() {
        /*
            java.lang.String r0 = "/proc/cpuinfo"
            r1 = 0
            java.io.FileReader r2 = new java.io.FileReader     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L3a
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L3a
            java.io.BufferedReader r0 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L3a
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L3a
        Ld:
            java.lang.String r2 = r0.readLine()     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
            if (r2 == 0) goto L28
            java.lang.String r3 = "Hardware"
            boolean r3 = r2.contains(r3)     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
            if (r3 == 0) goto Ld
            java.lang.String r3 = ":"
            java.lang.String[] r2 = r2.split(r3)     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
            r3 = 1
            r1 = r2[r3]     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
            r0.close()     // Catch: java.lang.Exception -> L27
        L27:
            return r1
        L28:
            r0.close()     // Catch: java.lang.Exception -> L3e
            goto L3e
        L2c:
            r1 = move-exception
            goto L34
        L2e:
            goto L3b
        L30:
            r0 = move-exception
            r4 = r1
            r1 = r0
            r0 = r4
        L34:
            if (r0 == 0) goto L39
            r0.close()     // Catch: java.lang.Exception -> L39
        L39:
            throw r1
        L3a:
            r0 = r1
        L3b:
            if (r0 == 0) goto L3e
            goto L28
        L3e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.framwork.core.b.f.b.a():java.lang.String");
    }
}
