package WV;

import android.os.SystemClock;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.r2, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC1772r2 {
    public static final C1709q2 a;

    static {
        C1709q2 c1709q2;
        try {
            SystemClock.elapsedRealtimeNanos();
            c1709q2 = new C1709q2(0);
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            c1709q2 = new C1709q2(1);
        }
        a = c1709q2;
    }
}
