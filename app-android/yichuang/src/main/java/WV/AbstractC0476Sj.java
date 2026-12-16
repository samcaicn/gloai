package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Sj, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC0476Sj {
    public static Boolean a;

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0069, code lost:
    
        if (r5.intValue() != 1) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0077, code lost:
    
        if (android.provider.Settings.System.getInt(r5.getContentResolver(), "direct_writing", 0) == 1) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean a(WV.C1299je r5) {
        /*
            java.lang.String r0 = "InputMethod.VirtualKeyboard.Handwriting.DWServiceCallbackFailed"
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 31
            r3 = 0
            if (r1 >= r2) goto La
            goto L32
        La:
            java.lang.Boolean r1 = WV.AbstractC0476Sj.a
            r2 = 1
            if (r1 != 0) goto L2a
            java.lang.Class<WV.Qj> r1 = WV.BinderC0424Qj.class
            int r4 = WV.BinderC0424Qj.j     // Catch: java.lang.Throwable -> L23
            r4 = 0
            java.lang.reflect.Constructor r1 = r1.getConstructor(r4)     // Catch: java.lang.Throwable -> L23
            r1.isAccessible()     // Catch: java.lang.Throwable -> L23
            java.lang.Boolean r1 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L23
            WV.AbstractC0476Sj.a = r1     // Catch: java.lang.Throwable -> L23
            WV.AbstractC1663pK.c(r0, r3)     // Catch: java.lang.Throwable -> L23
            goto L2a
        L23:
            WV.AbstractC1663pK.c(r0, r2)
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            WV.AbstractC0476Sj.a = r0
        L2a:
            java.lang.Boolean r0 = WV.AbstractC0476Sj.a
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L33
        L32:
            return r3
        L33:
            if (r5 != 0) goto L37
        L35:
            r0 = r3
            goto L52
        L37:
            boolean r0 = WV.C2245yR.c()     // Catch: java.lang.SecurityException -> L35
            if (r0 == 0) goto L42
            WV.HR r0 = WV.HR.e     // Catch: java.lang.SecurityException -> L35
            java.lang.String r0 = r0.a     // Catch: java.lang.SecurityException -> L35
            goto L4c
        L42:
            android.content.ContentResolver r0 = r5.getContentResolver()     // Catch: java.lang.SecurityException -> L35
            java.lang.String r1 = "default_input_method"
            java.lang.String r0 = android.provider.Settings.Secure.getString(r0, r1)     // Catch: java.lang.SecurityException -> L35
        L4c:
            java.lang.String r1 = "com.samsung.android.honeyboard/.service.HoneyBoardService"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.SecurityException -> L35
        L52:
            if (r0 == 0) goto L7d
            if (r5 != 0) goto L58
        L56:
            r5 = r3
            goto L7a
        L58:
            boolean r0 = WV.C2245yR.c()
            if (r0 == 0) goto L6d
            WV.HR r5 = WV.HR.e
            java.lang.Integer r5 = r5.b
            if (r5 != 0) goto L65
            goto L56
        L65:
            int r5 = r5.intValue()
            if (r5 != r2) goto L56
        L6b:
            r5 = r2
            goto L7a
        L6d:
            android.content.ContentResolver r5 = r5.getContentResolver()     // Catch: java.lang.SecurityException -> L56
            java.lang.String r0 = "direct_writing"
            int r5 = android.provider.Settings.System.getInt(r5, r0, r3)     // Catch: java.lang.SecurityException -> L56
            if (r5 != r2) goto L56
            goto L6b
        L7a:
            if (r5 == 0) goto L7d
            r3 = r2
        L7d:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.AbstractC0476Sj.a(WV.je):boolean");
    }
}
