package WV;

import android.window.BackEvent;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class U9 {
    public final float a;
    public final float b;
    public final float c;
    public final int d;

    public U9(BackEvent backEvent) {
        float c = C2.c(backEvent);
        float d = C2.d(backEvent);
        float a = C2.a(backEvent);
        int b = C2.b(backEvent);
        this.a = c;
        this.b = d;
        this.c = a;
        this.d = b;
    }

    public final String toString() {
        return "BackEventCompat{touchX=" + this.a + ", touchY=" + this.b + ", progress=" + this.c + ", swipeEdge=" + this.d + '}';
    }
}
