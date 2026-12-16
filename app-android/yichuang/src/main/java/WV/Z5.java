package WV;

import java.util.regex.Pattern;
import org.chromium.android_webview.AwBrowserContext;
import org.chromium.android_webview.AwPrefetchCallback;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class Z5 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ AwPrefetchCallback b;

    public /* synthetic */ Z5(AwPrefetchCallback awPrefetchCallback, int i) {
        this.a = i;
        this.b = awPrefetchCallback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AwPrefetchCallback awPrefetchCallback = this.b;
        switch (this.a) {
            case 0:
                Pattern pattern = AwBrowserContext.j;
                awPrefetchCallback.a(0, null);
                return;
            case 1:
                Pattern pattern2 = AwBrowserContext.j;
                awPrefetchCallback.a(1, null);
                return;
            default:
                Pattern pattern3 = AwBrowserContext.j;
                awPrefetchCallback.a(3, null);
                return;
        }
    }
}
