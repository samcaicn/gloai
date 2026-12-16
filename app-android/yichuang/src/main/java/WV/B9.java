package WV;

import android.app.job.JobParameters;
import org.chromium.android_webview.services.AwVariationsSeedFetcher;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class B9 extends AbstractC1455m4 {
    public final JobParameters g;
    public final /* synthetic */ AwVariationsSeedFetcher h;

    public B9(AwVariationsSeedFetcher awVariationsSeedFetcher, JobParameters jobParameters) {
        this.h = awVariationsSeedFetcher;
        this.g = jobParameters;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x003a, code lost:
    
        if (r10 != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003c, code lost:
    
        r0.jobFinished(r1, r7.b);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0041, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x006b, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0068, code lost:
    
        if (r7.a != false) goto L19;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [WV.A9, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v5 */
    @Override // WV.AbstractC1455m4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b() {
        /*
            r10 = this;
            org.chromium.android_webview.services.AwVariationsSeedFetcher r0 = r10.h
            android.app.job.JobParameters r1 = r10.g
            r2 = 0
            if (r1 == 0) goto Lc
            android.os.PersistableBundle r3 = r1.getExtras()
            goto Ld
        Lc:
            r3 = r2
        Ld:
            int r4 = org.chromium.android_webview.services.AwVariationsSeedFetcher.d
            r4 = 0
            if (r3 != 0) goto L14
            r5 = r4
            goto L1a
        L14:
            java.lang.String r5 = "RequestFastMode"
            boolean r5 = r3.getBoolean(r5)
        L1a:
            java.lang.String r6 = "PeriodicFastMode"
            if (r3 != 0) goto L20
            r3 = r4
            goto L24
        L20:
            boolean r3 = r3.getBoolean(r6)
        L24:
            WV.A9 r7 = new WV.A9
            r7.<init>()
            r8 = 1
            r7.a = r8
            r7.b = r4
            r7.c = r4
            WV.A9 r7 = r10.i(r5)     // Catch: java.lang.Throwable -> L64
            boolean r10 = r7.a
            boolean r9 = r7.c
            if (r9 == 0) goto L42
            if (r10 == 0) goto L6b
        L3c:
            boolean r10 = r7.b
            r0.jobFinished(r1, r10)
            return r2
        L42:
            if (r5 == 0) goto L66
            if (r3 != 0) goto L66
            android.content.Context r3 = WV.AbstractC0721ah.a     // Catch: java.lang.Throwable -> L64
            java.lang.String r5 = "jobscheduler"
            java.lang.Object r3 = r3.getSystemService(r5)     // Catch: java.lang.Throwable -> L64
            android.app.job.JobScheduler r3 = (android.app.job.JobScheduler) r3     // Catch: java.lang.Throwable -> L64
            org.chromium.android_webview.services.AwVariationsSeedFetcher.b(r3, r8, r8)     // Catch: java.lang.Throwable -> L64
            WV.A9 r3 = new WV.A9     // Catch: java.lang.Throwable -> L64
            r3.<init>(r10, r4, r9)     // Catch: java.lang.Throwable -> L64
            android.os.PersistableBundle r10 = r1.getExtras()     // Catch: java.lang.Throwable -> L61
            r10.putBoolean(r6, r8)     // Catch: java.lang.Throwable -> L61
            r7 = r3
            goto L66
        L61:
            r10 = move-exception
            r7 = r3
            goto L6c
        L64:
            r10 = move-exception
            goto L6c
        L66:
            boolean r10 = r7.a
            if (r10 == 0) goto L6b
            goto L3c
        L6b:
            return r2
        L6c:
            boolean r2 = r7.a
            if (r2 == 0) goto L75
            boolean r2 = r7.b
            r0.jobFinished(r1, r2)
        L75:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.B9.b():java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:113:0x01ca, code lost:
    
        if (r4 != null) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0201, code lost:
    
        if (r4 != null) goto L100;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x029e  */
    /* JADX WARN: Type inference failed for: r0v63, types: [WV.FX, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v0, types: [WV.EX] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v7, types: [int] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r8v10, types: [WV.EX, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v11, types: [WV.CX, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v0, types: [WV.DX, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final WV.A9 i(boolean r21) {
        /*
            Method dump skipped, instructions count: 680
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.B9.i(boolean):WV.A9");
    }

    @Override // WV.AbstractC1455m4
    public final void g(Object obj) {
    }
}
