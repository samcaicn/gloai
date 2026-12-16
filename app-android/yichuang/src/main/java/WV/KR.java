package WV;

import java.util.HashMap;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class KR {
    public int a;
    public final int b;
    public KR c;
    public final HashMap d = new HashMap(0);

    public KR(int i, int i2) {
        if (i <= i2) {
            this.a = i;
            this.b = i2;
            this.c = null;
            return;
        }
        throw new IllegalArgumentException();
    }

    public final String toString() {
        return AbstractC0657Zi.a(System.identityHashCode(this), "Node");
    }
}
