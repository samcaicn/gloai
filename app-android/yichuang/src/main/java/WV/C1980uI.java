package WV;

import android.os.Bundle;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.uI, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1980uI extends AbstractC2044vI {
    public Bundle c;

    /* JADX WARN: Removed duplicated region for block: B:15:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:53:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v11, types: [WV.tI, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v16, types: [WV.LU, java.lang.Object] */
    @Override // WV.AbstractC2044vI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b() {
        /*
            r7 = this;
            android.os.Bundle r0 = r7.c
            if (r0 == 0) goto L8
            r7.a(r0)
            return
        L8:
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            WV.tI r1 = WV.C1916tI.c
            if (r1 != 0) goto L1f
            WV.tI r1 = new WV.tI
            r1.<init>()
            WV.LU r2 = new WV.LU
            r2.<init>()
            r1.b = r2
            WV.C1916tI.c = r1
        L1f:
            WV.LU r2 = r1.b
            r2.getClass()
            android.content.SharedPreferences r2 = r1.a
            r3 = 0
            if (r2 != 0) goto L45
            android.content.Context r2 = WV.AbstractC0721ah.a
            if (r2 != 0) goto L2f
            r1 = r3
            goto L47
        L2f:
            WV.pR r4 = WV.C1670pR.c()
            java.lang.String r5 = "Components.Policy"
            r6 = 0
            android.content.SharedPreferences r2 = r2.getSharedPreferences(r5, r6)     // Catch: java.lang.Throwable -> L40
            r1.a = r2     // Catch: java.lang.Throwable -> L40
            r4.close()
            goto L45
        L40:
            r7 = move-exception
            r4.close()     // Catch: java.lang.Throwable -> L44
        L44:
            throw r7
        L45:
            android.content.SharedPreferences r1 = r1.a
        L47:
            if (r1 != 0) goto L4a
            goto L55
        L4a:
            WV.pR r2 = WV.C1670pR.c()
            java.util.Map r3 = r1.getAll()     // Catch: java.lang.Throwable -> Lbe
            r2.close()
        L55:
            java.util.Set r1 = r3.entrySet()
            java.util.Iterator r1 = r1.iterator()
        L5d:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L99
            java.lang.Object r2 = r1.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getKey()
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r2 = r2.getValue()
            boolean r4 = r2 instanceof java.lang.Integer
            if (r4 == 0) goto L81
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            r0.putInt(r3, r2)
            goto L5d
        L81:
            boolean r4 = r2 instanceof java.lang.Boolean
            if (r4 == 0) goto L8f
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            r0.putBoolean(r3, r2)
            goto L5d
        L8f:
            boolean r4 = r2 instanceof java.lang.String
            if (r4 == 0) goto L5d
            java.lang.String r2 = (java.lang.String) r2
            r0.putString(r3, r2)
            goto L5d
        L99:
            r7.c = r0
            boolean r1 = r0.isEmpty()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "#refresh() "
            r2.<init>(r3)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            java.lang.String r2 = "cr_PolicyCacheProvider"
            android.util.Log.i(r2, r1)
            android.os.Bundle r1 = r7.c
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto Lbd
            r7.a(r0)
        Lbd:
            return
        Lbe:
            r7 = move-exception
            r2.close()     // Catch: java.lang.Throwable -> Lc2
        Lc2:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.C1980uI.b():void");
    }
}
