package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.va, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2062va extends AbstractC1925tR {
    public static final C0008Ai[] c;
    public static final C0008Ai d;
    public int[] b;

    static {
        C0008Ai[] c0008AiArr = {new C0008Ai(16, 0)};
        c = c0008AiArr;
        d = c0008AiArr[0];
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0037, code lost:
    
        throw new java.lang.RuntimeException("Invalid enum value.");
     */
    /* JADX WARN: Type inference failed for: r0v2, types: [WV.va, WV.tR] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static WV.C2062va d(WV.C0294Li r5) {
        /*
            if (r5 != 0) goto L4
            r5 = 0
            return r5
        L4:
            r5.b()
            WV.Ai[] r0 = WV.C2062va.c     // Catch: java.lang.Throwable -> L2e
            r5.c(r0)     // Catch: java.lang.Throwable -> L2e
            WV.va r0 = new WV.va     // Catch: java.lang.Throwable -> L2e
            r1 = 16
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L2e
            r1 = 8
            int[] r1 = r5.n(r1)     // Catch: java.lang.Throwable -> L2e
            r0.b = r1     // Catch: java.lang.Throwable -> L2e
            r1 = 0
        L1c:
            int[] r2 = r0.b     // Catch: java.lang.Throwable -> L2e
            int r3 = r2.length     // Catch: java.lang.Throwable -> L2e
            if (r1 >= r3) goto L38
            r3 = r2[r1]     // Catch: java.lang.Throwable -> L2e
            if (r3 < 0) goto L30
            r4 = 13
            if (r3 > r4) goto L30
            r2[r1] = r3     // Catch: java.lang.Throwable -> L2e
            int r1 = r1 + 1
            goto L1c
        L2e:
            r0 = move-exception
            goto L3c
        L30:
            org.chromium.mojo.bindings.DeserializationException r0 = new org.chromium.mojo.bindings.DeserializationException     // Catch: java.lang.Throwable -> L2e
            java.lang.String r1 = "Invalid enum value."
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L2e
            throw r0     // Catch: java.lang.Throwable -> L2e
        L38:
            r5.a()
            return r0
        L3c:
            r5.a()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.C2062va.d(WV.Li):WV.va");
    }

    @Override // WV.AbstractC1925tR
    public final void a(C0167Gl c0167Gl) {
        c0167Gl.r(d).m(this.b, 8);
    }
}
