package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class N3 extends AbstractC2311zT {
    public static volatile N3 b;
    public final C0981ej a = new C0981ej();

    public static N3 a() {
        if (b != null) {
            return b;
        }
        synchronized (N3.class) {
            try {
                if (b == null) {
                    b = new N3();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return b;
    }
}
