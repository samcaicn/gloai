package WV;

import android.os.Handler;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Vc, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0547Vc extends AbstractC0651Zc {
    public final C0625Yc l;
    public final C0625Yc m;

    public C0547Vc(Handler handler, RunnableC0081Dd runnableC0081Dd, String str, String str2, boolean z, boolean z2, boolean z3) {
        super(handler, runnableC0081Dd, str, str2, null, z, z2, false, z3);
        this.l = new C0625Yc(handler, runnableC0081Dd, str, AbstractC1960u.a(str2, "0"), null, z, z2, z3);
        this.m = new C0625Yc(handler, runnableC0081Dd, str, AbstractC1960u.a(str2, "1"), null, z, z2, z3);
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0028 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0029  */
    @Override // WV.AbstractC0651Zc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final WV.C1809rd b(android.content.Context r6, android.os.Bundle r7, WV.C0521Uc r8) {
        /*
            r5 = this;
            WV.Yc r0 = r5.l
            WV.rd r1 = r0.d(r6, r7)
            r2 = 0
            if (r1 != 0) goto Lb
        L9:
            r1 = r2
            goto L26
        Lb:
            boolean r3 = r0.i
            java.lang.String r4 = "ChildProcessConnection.tryStart"
            org.chromium.base.TraceEvent.a(r4, r2)     // Catch: java.lang.Throwable -> L30
            boolean r3 = r1.a(r3)     // Catch: java.lang.Throwable -> L30
            if (r3 != 0) goto L1c
            org.chromium.base.TraceEvent.b(r4)
            goto L9
        L1c:
            r1.g = r8     // Catch: java.lang.Throwable -> L30
            org.chromium.base.TraceEvent.b(r4)
            WV.a4 r0 = r0.m
            r0.add(r1)
        L26:
            if (r1 == 0) goto L29
            return r1
        L29:
            WV.Yc r5 = r5.m
            WV.rd r5 = r5.b(r6, r7, r8)
            return r5
        L30:
            r5 = move-exception
            org.chromium.base.TraceEvent.b(r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.C0547Vc.b(android.content.Context, android.os.Bundle, WV.Uc):WV.rd");
    }

    @Override // WV.AbstractC0651Zc
    public final void c(C1809rd c1809rd) {
        C0625Yc c0625Yc = this.l;
        if (c0625Yc.m.contains(c1809rd)) {
            c0625Yc.c(c1809rd);
            return;
        }
        C0625Yc c0625Yc2 = this.m;
        if (c0625Yc2.m.contains(c1809rd)) {
            c0625Yc2.c(c1809rd);
        }
    }
}
