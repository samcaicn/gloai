package WV;

import android.nfc.NfcAdapter;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.lF, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1402lF implements NfcAdapter.ReaderCallback {
    public final C1466mF a;

    public C1402lF(C1466mF c1466mF) {
        this.a = c1466mF;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0063, code lost:
    
        android.util.Log.w("cr_NfcBlocklist", "Access to NFC tag is blocked.");
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x009d  */
    @Override // android.nfc.NfcAdapter.ReaderCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onTagDiscovered(android.nfc.Tag r7) {
        /*
            r6 = this;
            WV.mF r6 = r6.a
            r6.getClass()
            long r0 = java.lang.System.currentTimeMillis()
            long r2 = r6.p
            long r2 = r0 - r2
            r4 = 1000(0x3e8, double:4.94E-321)
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 <= 0) goto L1a
            android.os.Vibrator r2 = r6.o
            r3 = 200(0xc8, double:9.9E-322)
            r2.vibrate(r3)
        L1a:
            r6.p = r0
            r0 = 0
            if (r7 != 0) goto L22
        L1f:
            r2 = r0
            goto L99
        L22:
            WV.aF r1 = WV.C0693aF.c
            if (r1 != 0) goto L2d
            WV.aF r1 = new WV.aF
            r1.<init>()
            WV.C0693aF.c = r1
        L2d:
            WV.aF r1 = WV.C0693aF.c
            r1.getClass()
            android.nfc.tech.IsoDep r2 = android.nfc.tech.IsoDep.get(r7)
            if (r2 == 0) goto L6e
            byte[] r2 = r2.getHistoricalBytes()
            r3 = 0
            r4 = r3
        L3e:
            r5 = 2
            if (r4 >= r5) goto L4f
            byte[][] r5 = WV.C0693aF.b
            r5 = r5[r4]
            boolean r5 = java.util.Arrays.equals(r2, r5)
            if (r5 == 0) goto L4c
            goto L63
        L4c:
            int r4 = r4 + 1
            goto L3e
        L4f:
            java.util.ArrayList r4 = r1.a
            int r5 = r4.size()
            if (r3 >= r5) goto L6e
            java.lang.Object r4 = r4.get(r3)
            byte[] r4 = (byte[]) r4
            boolean r4 = java.util.Arrays.equals(r2, r4)
            if (r4 == 0) goto L6b
        L63:
            java.lang.String r7 = "cr_NfcBlocklist"
            java.lang.String r1 = "Access to NFC tag is blocked."
            android.util.Log.w(r7, r1)
            goto L1f
        L6b:
            int r3 = r3 + 1
            goto L4f
        L6e:
            android.nfc.tech.Ndef r1 = android.nfc.tech.Ndef.get(r7)
            if (r1 == 0) goto L84
            WV.wF r2 = new WV.wF
            WV.vF r3 = new WV.vF
            r4 = 1
            r3.<init>(r1, r4)
            byte[] r7 = r7.getId()
            r2.<init>(r1, r3, r7)
            goto L99
        L84:
            android.nfc.tech.NdefFormatable r1 = android.nfc.tech.NdefFormatable.get(r7)
            if (r1 == 0) goto L1f
            WV.wF r2 = new WV.wF
            WV.vF r3 = new WV.vF
            r4 = 0
            r3.<init>(r1, r4)
            byte[] r7 = r7.getId()
            r2.<init>(r1, r3, r7)
        L99:
            r6.l = r2
            if (r2 != 0) goto Ld7
            java.lang.String r7 = "cr_NfcImpl"
            java.lang.String r1 = "This tag is not supported."
            android.util.Log.w(r7, r1)
            r7 = 1
            WV.oE r2 = WV.C1466mF.h(r7, r1)
            r6.t(r2)
            WV.oE r2 = WV.C1466mF.h(r7, r1)
            WV.kF r3 = r6.j
            if (r3 != 0) goto Lb5
            goto Lbf
        Lb5:
            WV.DF r3 = r3.c
            r3.a(r2)
            r6.j = r0
            r6.k()
        Lbf:
            r6.l = r0
            WV.oE r7 = WV.C1466mF.h(r7, r1)
            WV.jF r1 = r6.k
            if (r1 != 0) goto Lca
            goto Ld4
        Lca:
            WV.DF r1 = r1.a
            r1.a(r7)
            r6.k = r0
            r6.k()
        Ld4:
            r6.l = r0
            return
        Ld7:
            r6.y()
            r6.x()
            r6.w()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.C1402lF.onTagDiscovered(android.nfc.Tag):void");
    }
}
