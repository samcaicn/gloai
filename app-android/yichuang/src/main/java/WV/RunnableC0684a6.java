package WV;

import android.os.Bundle;
import java.util.Optional;
import java.util.regex.Pattern;
import org.chromium.android_webview.AwBrowserContext;
import org.chromium.android_webview.AwPrefetchCallback;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.a6, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class RunnableC0684a6 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ AwPrefetchCallback b;
    public final /* synthetic */ Object c;

    public /* synthetic */ RunnableC0684a6(AwPrefetchCallback awPrefetchCallback, Object obj, int i) {
        this.a = i;
        this.b = awPrefetchCallback;
        this.c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AwPrefetchCallback awPrefetchCallback = this.b;
        Object obj = this.c;
        switch (this.a) {
            case 0:
                Pattern pattern = AwBrowserContext.j;
                awPrefetchCallback.a(2, (Bundle) obj);
                return;
            default:
                Pattern pattern2 = AwBrowserContext.j;
                ((WI) awPrefetchCallback).b((Throwable) ((Optional) obj).get());
                return;
        }
    }
}
