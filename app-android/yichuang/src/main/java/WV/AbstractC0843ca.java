package WV;

import java.util.concurrent.Callable;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.ca, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC0843ca {
    public static C1768qz a(Callable callable) {
        C1768qz c1768qz = new C1768qz(callable);
        new Thread(c1768qz).start();
        return c1768qz;
    }
}
