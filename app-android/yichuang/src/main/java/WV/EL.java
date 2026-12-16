package WV;

import com.google.android.gms.common.internal.RootTelemetryConfiguration;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class EL {
    public static EL b;
    public static final RootTelemetryConfiguration c = new RootTelemetryConfiguration(0, false, false, 0, 0);
    public RootTelemetryConfiguration a;

    /* JADX WARN: Type inference failed for: r1v3, types: [WV.EL, java.lang.Object] */
    public static synchronized EL a() {
        EL el;
        synchronized (EL.class) {
            try {
                if (b == null) {
                    b = new Object();
                }
                el = b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return el;
    }
}
