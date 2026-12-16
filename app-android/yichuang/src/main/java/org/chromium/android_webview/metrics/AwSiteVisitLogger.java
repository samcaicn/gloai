package org.chromium.android_webview.metrics;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class AwSiteVisitLogger {
    /* JADX WARN: Removed duplicated region for block: B:13:0x0078 A[Catch: all -> 0x0054, TryCatch #0 {all -> 0x0054, blocks: (B:3:0x000a, B:5:0x0037, B:7:0x0041, B:8:0x0056, B:10:0x005c, B:11:0x006f, B:13:0x0078, B:14:0x007f), top: B:2:0x000a }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void logVisit(long r21, boolean r23) {
        /*
            java.lang.String r0 = "related_sites_visited_weekly_set"
            java.lang.String r1 = "sites_visited_weekly_set"
            java.lang.String r2 = "sites_visited_weekly_time"
            WV.pR r3 = WV.C1670pR.c()
            android.content.Context r4 = WV.AbstractC0721ah.a     // Catch: java.lang.Throwable -> L54
            java.lang.String r5 = "AwOriginVisitLoggerPrefs"
            r6 = 0
            android.content.SharedPreferences r4 = r4.getSharedPreferences(r5, r6)     // Catch: java.lang.Throwable -> L54
            long r5 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L54
            long r7 = r4.getLong(r2, r5)     // Catch: java.lang.Throwable -> L54
            r9 = 604800000(0x240c8400, double:2.988109026E-315)
            long r9 = r9 + r7
            java.util.HashSet r11 = new java.util.HashSet     // Catch: java.lang.Throwable -> L54
            java.util.Set r12 = java.util.Collections.EMPTY_SET     // Catch: java.lang.Throwable -> L54
            java.util.Set r13 = r4.getStringSet(r1, r12)     // Catch: java.lang.Throwable -> L54
            r11.<init>(r13)     // Catch: java.lang.Throwable -> L54
            java.util.HashSet r13 = new java.util.HashSet     // Catch: java.lang.Throwable -> L54
            java.util.Set r12 = r4.getStringSet(r0, r12)     // Catch: java.lang.Throwable -> L54
            r13.<init>(r12)     // Catch: java.lang.Throwable -> L54
            int r9 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r9 <= 0) goto L6e
            boolean r9 = r11.isEmpty()     // Catch: java.lang.Throwable -> L54
            r20 = 100
            r19 = 99
            if (r9 != 0) goto L56
            java.lang.String r16 = "Android.WebView.SitesVisitedWeekly"
            int r17 = r11.size()     // Catch: java.lang.Throwable -> L54
            WV.fc r14 = WV.FW.a     // Catch: java.lang.Throwable -> L54
            r15 = 3
            r18 = 1
            r14.f(r15, r16, r17, r18, r19, r20)     // Catch: java.lang.Throwable -> L54
            r11.clear()     // Catch: java.lang.Throwable -> L54
            r7 = r5
            goto L56
        L54:
            r0 = move-exception
            goto L96
        L56:
            boolean r9 = r13.isEmpty()     // Catch: java.lang.Throwable -> L54
            if (r9 != 0) goto L6e
            java.lang.String r16 = "Android.WebView.RelatedSitesVisitedWeekly"
            int r17 = r13.size()     // Catch: java.lang.Throwable -> L54
            WV.fc r14 = WV.FW.a     // Catch: java.lang.Throwable -> L54
            r15 = 3
            r18 = 1
            r14.f(r15, r16, r17, r18, r19, r20)     // Catch: java.lang.Throwable -> L54
            r13.clear()     // Catch: java.lang.Throwable -> L54
            goto L6f
        L6e:
            r5 = r7
        L6f:
            java.lang.String r7 = java.lang.Long.toString(r21)     // Catch: java.lang.Throwable -> L54
            r11.add(r7)     // Catch: java.lang.Throwable -> L54
            if (r23 == 0) goto L7f
            java.lang.String r7 = java.lang.Long.toString(r21)     // Catch: java.lang.Throwable -> L54
            r13.add(r7)     // Catch: java.lang.Throwable -> L54
        L7f:
            android.content.SharedPreferences$Editor r4 = r4.edit()     // Catch: java.lang.Throwable -> L54
            android.content.SharedPreferences$Editor r2 = r4.putLong(r2, r5)     // Catch: java.lang.Throwable -> L54
            android.content.SharedPreferences$Editor r1 = r2.putStringSet(r1, r11)     // Catch: java.lang.Throwable -> L54
            android.content.SharedPreferences$Editor r0 = r1.putStringSet(r0, r13)     // Catch: java.lang.Throwable -> L54
            r0.apply()     // Catch: java.lang.Throwable -> L54
            r3.close()
            return
        L96:
            r3.close()     // Catch: java.lang.Throwable -> L99
        L99:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.chromium.android_webview.metrics.AwSiteVisitLogger.logVisit(long, boolean):void");
    }
}
