package WV;

import android.webkit.WebViewRenderProcess;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import org.chromium.android_webview.AwRenderProcess;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class F00 extends WebViewRenderProcess {
    public static final WeakHashMap b = new WeakHashMap();
    public WeakReference a;

    /* JADX WARN: Type inference failed for: r1v2, types: [WV.F00, android.webkit.WebViewRenderProcess, java.lang.Object] */
    public static F00 a(AwRenderProcess awRenderProcess) {
        if (awRenderProcess == null) {
            return null;
        }
        WeakHashMap weakHashMap = b;
        F00 f00 = (F00) weakHashMap.get(awRenderProcess);
        if (f00 == null) {
            ?? webViewRenderProcess = new WebViewRenderProcess();
            webViewRenderProcess.a = new WeakReference(awRenderProcess);
            weakHashMap.put(awRenderProcess, webViewRenderProcess);
            return webViewRenderProcess;
        }
        return f00;
    }

    @Override // android.webkit.WebViewRenderProcess
    public final boolean terminate() {
        AwRenderProcess awRenderProcess = (AwRenderProcess) this.a.get();
        if (awRenderProcess == null) {
            return false;
        }
        long j = awRenderProcess.b;
        if (j == 0) {
            return false;
        }
        return J.N.ZJO(5, j, awRenderProcess);
    }
}
