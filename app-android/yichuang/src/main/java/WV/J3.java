package WV;

import org.chromium.base.ApplicationStatus;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class J3 implements Runnable {
    /* JADX WARN: Type inference failed for: r0v2, types: [WV.K3, WV.I3, java.lang.Object] */
    @Override // java.lang.Runnable
    public final void run() {
        if (ApplicationStatus.b != null) {
            return;
        }
        ?? obj = new Object();
        ApplicationStatus.b = obj;
        ApplicationStatus.a(obj);
    }
}
