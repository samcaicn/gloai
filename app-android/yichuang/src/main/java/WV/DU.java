package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class DU {
    public static final ThreadLocal a = new ThreadLocal();

    public static AbstractC0297Ll a() {
        ThreadLocal threadLocal = a;
        AbstractC0297Ll abstractC0297Ll = (AbstractC0297Ll) threadLocal.get();
        if (abstractC0297Ll == null) {
            C2319zb c2319zb = new C2319zb(Thread.currentThread());
            threadLocal.set(c2319zb);
            return c2319zb;
        }
        return abstractC0297Ll;
    }
}
