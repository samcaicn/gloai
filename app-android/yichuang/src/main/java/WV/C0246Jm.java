package WV;

import java.util.Random;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Jm, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0246Jm extends AbstractC1832s {
    public final C0220Im b = new ThreadLocal();

    @Override // WV.AbstractC1832s
    public final Random a() {
        return (Random) this.b.get();
    }
}
