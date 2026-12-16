package WV;

import android.hardware.display.DisplayManager;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.cq, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0859cq implements DisplayManager.DisplayListener {
    public final /* synthetic */ WindowOnFrameMetricsAvailableListenerC0923dq a;

    public C0859cq(WindowOnFrameMetricsAvailableListenerC0923dq windowOnFrameMetricsAvailableListenerC0923dq) {
        this.a = windowOnFrameMetricsAvailableListenerC0923dq;
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i) {
        this.a.a();
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayAdded(int i) {
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayRemoved(int i) {
    }
}
