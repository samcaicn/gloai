package WV;

import org.chromium.android_webview.AwPrefetchCallback;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class WI implements AwPrefetchCallback {
    public final /* synthetic */ C0835cS a;

    public WI(C0835cS c0835cS) {
        this.a = c0835cS;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0069  */
    /* JADX WARN: Type inference failed for: r5v2, types: [com.android.webview.chromium.PrefetchException, java.lang.Exception] */
    /* JADX WARN: Type inference failed for: r5v4, types: [com.android.webview.chromium.PrefetchException, java.lang.Exception] */
    @Override // org.chromium.android_webview.AwPrefetchCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(int r5, android.os.Bundle r6) {
        /*
            r4 = this;
            r0 = 2
            r1 = 1
            if (r5 == 0) goto L39
            r2 = 0
            if (r5 == r1) goto L33
            if (r5 == r0) goto L19
            r6 = 3
            if (r5 != r6) goto Ld
            goto L39
        Ld:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "Unhandled or invalid prefetch status code - status_code="
            java.lang.String r5 = WV.AbstractC0657Zi.a(r5, r6)
            r4.<init>(r5)
            throw r4
        L19:
            if (r6 == 0) goto L2d
            java.lang.String r5 = "HttpResponseCode"
            boolean r3 = r6.containsKey(r5)
            if (r3 == 0) goto L2d
            WV.II r3 = new WV.II
            int r5 = r6.getInt(r5)
            r3.<init>(r5, r2)
            goto L3e
        L2d:
            WV.II r3 = new WV.II
            r3.<init>(r0)
            goto L3e
        L33:
            WV.II r3 = new WV.II
            r3.<init>(r2)
            goto L3e
        L39:
            WV.II r3 = new WV.II
            r3.<init>(r1)
        L3e:
            WV.cS r4 = r4.a
            int r5 = r3.a
            if (r5 == 0) goto L69
            if (r5 == r1) goto L5e
            if (r5 == r0) goto L53
            com.android.webview.chromium.PrefetchException r5 = new com.android.webview.chromium.PrefetchException
            java.lang.String r6 = "Unexpected error occurred."
            r5.<init>(r6)
            r4.a(r5)
            return
        L53:
            com.android.webview.chromium.PrefetchNetworkException r5 = new com.android.webview.chromium.PrefetchNetworkException
            int r6 = r3.b
            r5.<init>(r6)
            r4.a(r5)
            return
        L5e:
            com.android.webview.chromium.PrefetchException r5 = new com.android.webview.chromium.PrefetchException
            java.lang.String r6 = "Prefetch Request has failed"
            r5.<init>(r6)
            r4.a(r5)
            return
        L69:
            org.chromium.support_lib_boundary.PrefetchOperationCallbackBoundaryInterface r4 = r4.a
            r4.onSuccess()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.WI.a(int, android.os.Bundle):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.android.webview.chromium.PrefetchException, java.lang.Exception] */
    public final void b(Throwable th) {
        this.a.a(new Exception(th));
    }
}
