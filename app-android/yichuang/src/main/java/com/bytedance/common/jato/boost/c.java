package com.bytedance.common.jato.boost;

/* compiled from: ProcTidFetcher.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c {
    private static boolean a = false;
    private static long b;

    /* compiled from: ProcTidFetcher.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface a {
        void a(int i);

        void a(Throwable th);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0099 A[Catch: all -> 0x00cc, TryCatch #0 {all -> 0x00cc, blocks: (B:3:0x000a, B:4:0x0010, B:6:0x0016, B:48:0x0023, B:8:0x002f, B:10:0x0054, B:12:0x005a, B:14:0x005f, B:19:0x0089, B:20:0x0093, B:22:0x0099, B:27:0x00a4, B:30:0x00af, B:26:0x00bb, B:36:0x0090, B:40:0x00be, B:42:0x00c5), top: B:2:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00bb A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void a(com.bytedance.common.jato.boost.c.a r10) {
        /*
            java.lang.Class<com.bytedance.common.jato.boost.c$a> r0 = com.bytedance.common.jato.boost.c.a.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r10 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r10, r0, r1)
            com.bytedance.common.jato.boost.c$a r10 = (com.bytedance.common.jato.boost.c.a) r10
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> Lcc
            com.bytedance.common.jato.boost.c.b = r0     // Catch: java.lang.Throwable -> Lcc
        L10:
            boolean r0 = com.bytedance.common.jato.boost.c.a     // Catch: java.lang.Throwable -> Lcc
            if (r0 == 0) goto L16
            goto Ld0
        L16:
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> Lcc
            long r2 = com.bytedance.common.jato.boost.c.b     // Catch: java.lang.Throwable -> Lcc
            long r0 = r0 - r2
            r2 = 1000(0x3e8, double:4.94E-321)
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 < 0) goto L2f
            java.util.concurrent.TimeoutException r0 = new java.util.concurrent.TimeoutException     // Catch: java.lang.Throwable -> Lcc
            java.lang.String r1 = "too long to fetch renderthread tid"
            r0.<init>(r1)     // Catch: java.lang.Throwable -> Lcc
            r10.a(r0)     // Catch: java.lang.Throwable -> Lcc
            goto Ld0
        L2f:
            java.io.File r0 = new java.io.File     // Catch: java.lang.Throwable -> Lcc
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lcc
            r1.<init>()     // Catch: java.lang.Throwable -> Lcc
            java.lang.String r2 = "/proc/"
            r1.append(r2)     // Catch: java.lang.Throwable -> Lcc
            int r2 = android.os.Process.myPid()     // Catch: java.lang.Throwable -> Lcc
            r1.append(r2)     // Catch: java.lang.Throwable -> Lcc
            java.lang.String r2 = "/task/"
            r1.append(r2)     // Catch: java.lang.Throwable -> Lcc
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> Lcc
            r0.<init>(r1)     // Catch: java.lang.Throwable -> Lcc
            boolean r1 = r0.isDirectory()     // Catch: java.lang.Throwable -> Lcc
            if (r1 == 0) goto Lbe
            java.io.File[] r0 = r0.listFiles()     // Catch: java.lang.Throwable -> Lcc
            if (r0 == 0) goto Lbe
            int r1 = r0.length     // Catch: java.lang.Throwable -> Lcc
            r2 = 0
            r3 = 0
        L5d:
            if (r3 >= r1) goto Lbe
            r4 = r0[r3]     // Catch: java.lang.Throwable -> Lcc
            r5 = 0
            java.lang.String r6 = ""
            java.io.BufferedReader r7 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L8e
            java.io.FileReader r8 = new java.io.FileReader     // Catch: java.lang.Throwable -> L8e
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L8e
            r9.<init>()     // Catch: java.lang.Throwable -> L8e
            java.lang.String r4 = r4.getPath()     // Catch: java.lang.Throwable -> L8e
            r9.append(r4)     // Catch: java.lang.Throwable -> L8e
            java.lang.String r4 = "/stat"
            r9.append(r4)     // Catch: java.lang.Throwable -> L8e
            java.lang.String r4 = r9.toString()     // Catch: java.lang.Throwable -> L8e
            r8.<init>(r4)     // Catch: java.lang.Throwable -> L8e
            r4 = 100
            r7.<init>(r8, r4)     // Catch: java.lang.Throwable -> L8e
            java.lang.String r6 = r7.readLine()     // Catch: java.lang.Throwable -> L8d
            r7.close()     // Catch: java.lang.Throwable -> Lcc
            goto L93
        L8d:
            r5 = r7
        L8e:
            if (r5 == 0) goto L93
            r5.close()     // Catch: java.lang.Throwable -> Lcc
        L93:
            boolean r4 = r6.isEmpty()     // Catch: java.lang.Throwable -> Lcc
            if (r4 != 0) goto Lbb
            java.lang.String r4 = " "
            java.lang.String[] r4 = r6.split(r4)     // Catch: java.lang.Throwable -> Lcc
            int r5 = r4.length     // Catch: java.lang.Throwable -> Lcc
            r6 = 2
            if (r5 >= r6) goto La4
            goto Lbb
        La4:
            r5 = 1
            r6 = r4[r5]     // Catch: java.lang.Throwable -> Lcc
            java.lang.String r7 = "(RenderThread)"
            boolean r6 = r6.equals(r7)     // Catch: java.lang.Throwable -> Lcc
            if (r6 == 0) goto Lbb
            r0 = r4[r2]     // Catch: java.lang.Throwable -> Lcc
            int r0 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.Throwable -> Lcc
            r10.a(r0)     // Catch: java.lang.Throwable -> Lcc
            com.bytedance.common.jato.boost.c.a = r5     // Catch: java.lang.Throwable -> Lcc
            goto Lbe
        Lbb:
            int r3 = r3 + 1
            goto L5d
        Lbe:
            int r0 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> Lcc
            r1 = 29
            if (r0 < r1) goto Lc5
            goto Ld0
        Lc5:
            r0 = 100
            java.lang.Thread.sleep(r0)     // Catch: java.lang.Throwable -> Lcc
            goto L10
        Lcc:
            r0 = move-exception
            r10.a(r0)
        Ld0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.common.jato.boost.c.a(com.bytedance.common.jato.boost.c$a):void");
    }
}
