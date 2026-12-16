package WV;

import android.os.Handler;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Dx, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class RunnableC0101Dx implements Runnable {
    public final C0988eq a;
    public final C0205Hx b;
    public final boolean c;
    public final Handler d;
    public final C0023Ax e;

    public RunnableC0101Dx(C0988eq c0988eq, C0205Hx c0205Hx, boolean z, Handler handler, C0023Ax c0023Ax) {
        this.a = c0988eq;
        this.b = c0205Hx;
        this.c = z;
        this.d = handler;
        this.e = c0023Ax;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            r6 = this;
            boolean r0 = r6.c
            java.lang.String r1 = java.lang.Boolean.toString(r0)
            WV.Hx r2 = r6.b
            int r3 = r2.a
            java.lang.String r3 = java.lang.Integer.toString(r3)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "StartingScenario:"
            r4.<init>(r5)
            r4.append(r1)
            java.lang.String r1 = ",Scenario:"
            r4.append(r1)
            r4.append(r3)
            java.lang.String r1 = r4.toString()
            java.lang.String r3 = "StartingOrStoppingJankScenario"
            org.chromium.base.TraceEvent r1 = org.chromium.base.TraceEvent.i(r3, r1)
            WV.eq r3 = r6.a
            if (r0 == 0) goto L46
            if (r3 != 0) goto L3d
            java.lang.String r6 = "StartTrackingScenario metrics store null"
            org.chromium.base.TraceEvent.e(r6)     // Catch: java.lang.Throwable -> L3b
            if (r1 == 0) goto L6d
            r1.close()
            return
        L3b:
            r6 = move-exception
            goto L6e
        L3d:
            r3.d(r2)     // Catch: java.lang.Throwable -> L3b
            if (r1 == 0) goto L6d
            r1.close()
            return
        L46:
            WV.Ax r0 = r6.e     // Catch: java.lang.Throwable -> L3b
            if (r0 == 0) goto L60
            long r4 = r0.a     // Catch: java.lang.Throwable -> L3b
            long r2 = r3.a     // Catch: java.lang.Throwable -> L3b
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 <= 0) goto L53
            goto L60
        L53:
            android.os.Handler r0 = r6.d     // Catch: java.lang.Throwable -> L3b
            WV.Cx r2 = new WV.Cx     // Catch: java.lang.Throwable -> L3b
            r2.<init>(r6)     // Catch: java.lang.Throwable -> L3b
            r3 = 100
            r0.postDelayed(r2, r3)     // Catch: java.lang.Throwable -> L3b
            goto L68
        L60:
            WV.Cx r0 = new WV.Cx     // Catch: java.lang.Throwable -> L3b
            r0.<init>(r6)     // Catch: java.lang.Throwable -> L3b
            r0.run()     // Catch: java.lang.Throwable -> L3b
        L68:
            if (r1 == 0) goto L6d
            r1.close()
        L6d:
            return
        L6e:
            if (r1 == 0) goto L73
            r1.close()     // Catch: java.lang.Throwable -> L73
        L73:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.RunnableC0101Dx.run():void");
    }
}
