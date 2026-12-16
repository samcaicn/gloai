package WV;

import java.util.Iterator;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class NO implements InterfaceC1820ro {
    public static final Y3 a = new C2243yP(0);

    public static synchronized void c() {
        synchronized (NO.class) {
            Iterator it = ((X3) a.values()).iterator();
            if (!it.hasNext()) {
                a.clear();
            } else {
                ((NO) it.next()).getClass();
                throw null;
            }
        }
    }
}
