package WV;

import java.util.concurrent.Executor;
import org.chromium.android_webview.AwQuotaManagerBridge;
import org.chromium.support_lib_boundary.WebStorageBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class BS implements WebStorageBoundaryInterface {
    public final AwQuotaManagerBridge a;

    public BS(AwQuotaManagerBridge awQuotaManagerBridge) {
        this.a = awQuotaManagerBridge;
    }

    @Override // org.chromium.support_lib_boundary.WebStorageBoundaryInterface
    public final void deleteBrowsingData(Executor executor, Runnable runnable) {
        GS.a(117);
        J.N.VJO(13, this.a.a, new AS(executor, runnable, 0));
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0087  */
    @Override // org.chromium.support_lib_boundary.WebStorageBoundaryInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String deleteBrowsingDataForSite(java.lang.String r5, java.util.concurrent.Executor r6, java.lang.Runnable r7) {
        /*
            r4 = this;
            r0 = 118(0x76, float:1.65E-43)
            WV.GS.a(r0)
            WV.AS r0 = new WV.AS
            r1 = 1
            r0.<init>(r6, r7, r1)
            org.chromium.android_webview.AwQuotaManagerBridge r4 = r4.a
            r4.getClass()
            org.chromium.url.GURL r6 = new org.chromium.url.GURL
            r6.<init>(r5)
            boolean r7 = r6.b
            java.lang.String r1 = ""
            if (r7 == 0) goto L43
            org.chromium.url.Parsed r7 = r6.c
            int r2 = r7.g
            int r7 = r7.h
            if (r7 > 0) goto L25
            r7 = r1
            goto L2c
        L25:
            java.lang.String r3 = r6.a
            int r7 = r7 + r2
            java.lang.String r7 = r3.substring(r2, r7)
        L2c:
            boolean r7 = r7.isEmpty()
            if (r7 != 0) goto L43
            org.chromium.url.Parsed r7 = r6.c
            int r2 = r7.g
            int r7 = r7.h
            if (r7 > 0) goto L3b
            goto L7b
        L3b:
            java.lang.String r6 = r6.a
            int r7 = r7 + r2
            java.lang.String r1 = r6.substring(r2, r7)
            goto L7b
        L43:
            org.chromium.url.GURL r6 = new org.chromium.url.GURL
            java.lang.String r7 = "http://"
            java.lang.String r7 = WV.AbstractC0247Jn.a(r7, r5)
            r6.<init>(r7)
            boolean r7 = r6.b
            if (r7 == 0) goto L7a
            org.chromium.url.Parsed r7 = r6.c
            int r2 = r7.g
            int r7 = r7.h
            if (r7 > 0) goto L5c
            r7 = r1
            goto L63
        L5c:
            java.lang.String r3 = r6.a
            int r7 = r7 + r2
            java.lang.String r7 = r3.substring(r2, r7)
        L63:
            boolean r7 = r7.isEmpty()
            if (r7 != 0) goto L7a
            org.chromium.url.Parsed r7 = r6.c
            int r2 = r7.g
            int r7 = r7.h
            if (r7 > 0) goto L72
            goto L7b
        L72:
            java.lang.String r6 = r6.a
            int r7 = r7 + r2
            java.lang.String r1 = r6.substring(r2, r7)
            goto L7b
        L7a:
            r1 = 0
        L7b:
            if (r1 == 0) goto L87
            r5 = 3
            long r6 = r4.a
            java.lang.Object r4 = J.N.OJOO(r5, r6, r1, r0)
            java.lang.String r4 = (java.lang.String) r4
            return r4
        L87:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "Invalid domain name: "
            java.lang.String r5 = WV.AbstractC0247Jn.a(r6, r5)
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.BS.deleteBrowsingDataForSite(java.lang.String, java.util.concurrent.Executor, java.lang.Runnable):java.lang.String");
    }
}
