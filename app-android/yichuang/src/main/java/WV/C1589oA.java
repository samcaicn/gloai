package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.oA, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1589oA {
    public static C1589oA c;
    public int b = 0;
    public final Y3 a = new C2243yP(0);

    public static synchronized C1589oA a() {
        C1589oA c1589oA;
        synchronized (C1589oA.class) {
            try {
                if (c == null) {
                    c = new C1589oA();
                }
                c1589oA = c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c1589oA;
    }
}
