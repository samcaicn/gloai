package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Lk, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC0296Lk {
    public static ClassLoader a;
    public static Thread b;

    /* JADX WARN: Removed duplicated region for block: B:55:0x00a0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x009a A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.ClassLoader a() {
        /*
            java.lang.Thread r0 = WV.AbstractC0296Lk.b
            r1 = 0
            if (r0 != 0) goto L9d
            android.os.Looper r0 = android.os.Looper.getMainLooper()
            java.lang.Thread r0 = r0.getThread()
            java.lang.ThreadGroup r0 = r0.getThreadGroup()
            if (r0 != 0) goto L16
            r4 = r1
            goto L96
        L16:
            java.lang.Class<java.lang.Void> r2 = java.lang.Void.class
            monitor-enter(r2)
            int r3 = r0.activeGroupCount()     // Catch: java.lang.Throwable -> L38 java.lang.SecurityException -> L3a
            java.lang.ThreadGroup[] r4 = new java.lang.ThreadGroup[r3]     // Catch: java.lang.Throwable -> L38 java.lang.SecurityException -> L3a
            r0.enumerate(r4)     // Catch: java.lang.Throwable -> L38 java.lang.SecurityException -> L3a
            r5 = 0
            r6 = r5
        L24:
            if (r6 >= r3) goto L3d
            r7 = r4[r6]     // Catch: java.lang.Throwable -> L38 java.lang.SecurityException -> L3a
            java.lang.String r8 = "dynamiteLoader"
            java.lang.String r9 = r7.getName()     // Catch: java.lang.Throwable -> L38 java.lang.SecurityException -> L3a
            boolean r8 = r8.equals(r9)     // Catch: java.lang.Throwable -> L38 java.lang.SecurityException -> L3a
            if (r8 == 0) goto L35
            goto L3e
        L35:
            int r6 = r6 + 1
            goto L24
        L38:
            r0 = move-exception
            goto L9b
        L3a:
            r0 = move-exception
            r4 = r1
            goto L7b
        L3d:
            r7 = r1
        L3e:
            if (r7 != 0) goto L47
            java.lang.ThreadGroup r7 = new java.lang.ThreadGroup     // Catch: java.lang.Throwable -> L38 java.lang.SecurityException -> L3a
            java.lang.String r3 = "dynamiteLoader"
            r7.<init>(r0, r3)     // Catch: java.lang.Throwable -> L38 java.lang.SecurityException -> L3a
        L47:
            int r0 = r7.activeCount()     // Catch: java.lang.Throwable -> L38 java.lang.SecurityException -> L3a
            java.lang.Thread[] r3 = new java.lang.Thread[r0]     // Catch: java.lang.Throwable -> L38 java.lang.SecurityException -> L3a
            r7.enumerate(r3)     // Catch: java.lang.Throwable -> L38 java.lang.SecurityException -> L3a
        L50:
            if (r5 >= r0) goto L64
            r4 = r3[r5]     // Catch: java.lang.Throwable -> L38 java.lang.SecurityException -> L3a
            java.lang.String r6 = "GmsDynamite"
            java.lang.String r8 = r4.getName()     // Catch: java.lang.Throwable -> L38 java.lang.SecurityException -> L3a
            boolean r6 = r6.equals(r8)     // Catch: java.lang.Throwable -> L38 java.lang.SecurityException -> L3a
            if (r6 == 0) goto L61
            goto L65
        L61:
            int r5 = r5 + 1
            goto L50
        L64:
            r4 = r1
        L65:
            if (r4 != 0) goto L95
            WV.Kk r0 = new WV.Kk     // Catch: java.lang.Throwable -> L38 java.lang.SecurityException -> L7a
            java.lang.String r3 = "GmsDynamite"
            r0.<init>(r7, r3)     // Catch: java.lang.Throwable -> L38 java.lang.SecurityException -> L7a
            r0.setContextClassLoader(r1)     // Catch: java.lang.Throwable -> L38 java.lang.SecurityException -> L76
            r0.start()     // Catch: java.lang.Throwable -> L38 java.lang.SecurityException -> L76
            r4 = r0
            goto L95
        L76:
            r3 = move-exception
            r4 = r0
            r0 = r3
            goto L7b
        L7a:
            r0 = move-exception
        L7b:
            java.lang.String r3 = "DynamiteLoaderV2CL"
            java.lang.String r0 = r0.getMessage()     // Catch: java.lang.Throwable -> L38
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L38
            r5.<init>()     // Catch: java.lang.Throwable -> L38
            java.lang.String r6 = "Failed to enumerate thread/threadgroup "
            r5.append(r6)     // Catch: java.lang.Throwable -> L38
            r5.append(r0)     // Catch: java.lang.Throwable -> L38
            java.lang.String r0 = r5.toString()     // Catch: java.lang.Throwable -> L38
            android.util.Log.w(r3, r0)     // Catch: java.lang.Throwable -> L38
        L95:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L38
        L96:
            WV.AbstractC0296Lk.b = r4
            if (r4 != 0) goto L9d
            return r1
        L9b:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L38
            throw r0
        L9d:
            java.lang.Thread r0 = WV.AbstractC0296Lk.b
            monitor-enter(r0)
            java.lang.Thread r2 = WV.AbstractC0296Lk.b     // Catch: java.lang.Throwable -> La7 java.lang.SecurityException -> La9
            java.lang.ClassLoader r1 = r2.getContextClassLoader()     // Catch: java.lang.Throwable -> La7 java.lang.SecurityException -> La9
            goto Lc4
        La7:
            r1 = move-exception
            goto Lc6
        La9:
            r2 = move-exception
            java.lang.String r3 = "DynamiteLoaderV2CL"
            java.lang.String r2 = r2.getMessage()     // Catch: java.lang.Throwable -> La7
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> La7
            r4.<init>()     // Catch: java.lang.Throwable -> La7
            java.lang.String r5 = "Failed to get thread context classloader "
            r4.append(r5)     // Catch: java.lang.Throwable -> La7
            r4.append(r2)     // Catch: java.lang.Throwable -> La7
            java.lang.String r2 = r4.toString()     // Catch: java.lang.Throwable -> La7
            android.util.Log.w(r3, r2)     // Catch: java.lang.Throwable -> La7
        Lc4:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> La7
            return r1
        Lc6:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> La7
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.AbstractC0296Lk.a():java.lang.ClassLoader");
    }
}
