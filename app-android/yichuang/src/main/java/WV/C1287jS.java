package WV;

import org.chromium.android_webview.AwContents;
import org.chromium.base.ThreadUtils;
import org.chromium.base.TraceEvent;
import org.chromium.support_lib_boundary.ScriptHandlerBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.jS, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1287jS implements ScriptHandlerBoundaryInterface {
    public C1602oN a;

    @Override // org.chromium.support_lib_boundary.ScriptHandlerBoundaryInterface
    public final void remove() {
        TraceEvent i = TraceEvent.i("WebView.APICall.AndroidX.REMOVE_DOCUMENT_START_SCRIPT", null);
        try {
            GS.a(53);
            C1602oN c1602oN = this.a;
            c1602oN.getClass();
            ThreadUtils.a();
            AwContents awContents = (AwContents) c1602oN.a.get();
            if (awContents != null && !awContents.p(1)) {
                J.N.VIJ(2, c1602oN.b, awContents.b);
            }
            if (i != null) {
                i.close();
            }
        } catch (Throwable th) {
            if (i != null) {
                try {
                    i.close();
                } catch (Throwable unused) {
                }
            }
            throw th;
        }
    }
}
