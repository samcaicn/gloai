package WV;

import android.util.Log;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.qn, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class C1756qn implements HG, EG {
    public final /* synthetic */ C0013An a;

    public /* synthetic */ C1756qn(C0013An c0013An) {
        this.a = c0013An;
    }

    public void a(int i, Integer num) {
        C0013An c0013An = this.a;
        if (num != null) {
            if (c0013An.c != null) {
                c0013An.l = num.intValue();
            } else if (c0013An.d != null) {
                c0013An.m = num.intValue();
            }
        }
        c0013An.l(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r3v2, types: [WV.M00, java.lang.Object] */
    @Override // WV.HG
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void b(java.lang.Object r6) {
        /*
            r5 = this;
            WV.An r5 = r5.a
            android.app.PendingIntent r6 = (android.app.PendingIntent) r6
            r0 = 29
            java.lang.String r1 = "cr_Fido2Request"
            if (r6 != 0) goto L13
            java.lang.String r6 = "Didn't receive a pending intent."
            android.util.Log.e(r1, r6)
            r5.l(r0)
            goto L47
        L13:
            WV.V4 r2 = r5.b
            WV.U4 r2 = r2.c
            org.chromium.ui.base.WindowAndroid r2 = r2.a
            if (r2 == 0) goto L3c
            WV.Jv r3 = r2.a()
            java.lang.Object r3 = r3.get()
            if (r3 == 0) goto L3c
            WV.T4 r3 = new WV.T4
            r3.<init>()
            WV.hw r2 = r2.a
            r4 = -1
            if (r2 != 0) goto L34
            java.lang.String.valueOf(r6)
            r6 = r4
            goto L38
        L34:
            int r6 = r2.a(r6, r3)
        L38:
            if (r6 == r4) goto L3c
            r6 = 1
            goto L3d
        L3c:
            r6 = 0
        L3d:
            if (r6 != 0) goto L47
            java.lang.String r6 = "Failed to send intent to FIDO API"
            android.util.Log.e(r1, r6)
            r5.l(r0)
        L47:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.C1756qn.b(java.lang.Object):void");
    }

    @Override // WV.EG
    public void d(Exception exc) {
        C0013An c0013An = this.a;
        Log.e("cr_Fido2Request", "FIDO2 API call failed", exc);
        c0013An.l(2);
    }
}
