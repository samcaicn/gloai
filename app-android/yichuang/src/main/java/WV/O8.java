package WV;

import android.os.SystemClock;
import org.chromium.components.safe_browsing.SafeBrowsingApiBridge;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class O8 {
    public final long a;
    public final long b = SystemClock.elapsedRealtimeNanos();
    public boolean c;

    public O8(long j) {
        this.a = j;
    }

    public final void a(UL ul, int i, int i2, int[] iArr, int i3) {
        if (!this.c) {
            this.c = true;
            long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos() - this.b;
            long j = this.a;
            if (C0109Ef.d.c("webview-safebrowsing-block-all-resources")) {
                i2 = 4;
            }
            int i4 = i2;
            long j2 = elapsedRealtimeNanos / 1000;
            ul.getClass();
            if (j == -1) {
                return;
            }
            synchronized (SafeBrowsingApiBridge.b) {
                J.N.VIIIJJO(0, i, i4, i3, j, j2, iArr);
            }
        }
    }
}
