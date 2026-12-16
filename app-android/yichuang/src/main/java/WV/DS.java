package WV;

import org.chromium.android_webview.AwContents;
import org.chromium.support_lib_boundary.VisualStateCallbackBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class DS extends AwContents.VisualStateCallback {
    public final /* synthetic */ VisualStateCallbackBoundaryInterface a;

    public DS(VisualStateCallbackBoundaryInterface visualStateCallbackBoundaryInterface) {
        this.a = visualStateCallbackBoundaryInterface;
    }

    @Override // org.chromium.android_webview.AwContents.VisualStateCallback
    public final void a(long j) {
        this.a.onComplete(j);
    }
}
