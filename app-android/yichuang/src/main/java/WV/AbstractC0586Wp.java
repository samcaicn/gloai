package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Wp, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC0586Wp {
    public static final C0560Vp a = C0560Vp.a;

    public static C0560Vp a(AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp) {
        while (abstractComponentCallbacksC1117gp != null) {
            if (abstractComponentCallbacksC1117gp.n()) {
                abstractComponentCallbacksC1117gp.k();
            }
            abstractComponentCallbacksC1117gp = abstractComponentCallbacksC1117gp.w;
        }
        return a;
    }

    public static final void b(AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp, String str) {
        new RuntimeException("Attempting to reuse fragment " + abstractComponentCallbacksC1117gp + " with previous ID " + str);
        a(abstractComponentCallbacksC1117gp).getClass();
    }
}
