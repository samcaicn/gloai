package WV;

import android.util.Log;
import android.view.Window;
import java.util.Locale;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Jx, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0257Jx {
    public final WindowOnFrameMetricsAvailableListenerC0923dq a;
    public final C0179Gx b;

    public C0257Jx(WindowOnFrameMetricsAvailableListenerC0923dq windowOnFrameMetricsAvailableListenerC0923dq, C0179Gx c0179Gx) {
        this.a = windowOnFrameMetricsAvailableListenerC0923dq;
        this.b = c0179Gx;
    }

    public final void a(Window window) {
        WindowOnFrameMetricsAvailableListenerC0923dq windowOnFrameMetricsAvailableListenerC0923dq = this.a;
        windowOnFrameMetricsAvailableListenerC0923dq.b.set(false);
        if (window != null) {
            try {
                window.removeOnFrameMetricsAvailableListener(windowOnFrameMetricsAvailableListenerC0923dq);
            } catch (IllegalArgumentException unused) {
                Log.e("cr_JankTracker", String.format(Locale.US, "Could not remove listener %s from window %s", windowOnFrameMetricsAvailableListenerC0923dq, window));
            }
        }
    }
}
