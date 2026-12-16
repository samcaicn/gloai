package WV;

import android.os.CancellationSignal;
import org.chromium.android_webview.AwContents;
import org.chromium.base.ThreadUtils;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class K6 implements CancellationSignal.OnCancelListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ AwContents b;

    public K6(AwContents awContents, int i) {
        this.a = i;
        this.b = awContents;
    }

    @Override // android.os.CancellationSignal.OnCancelListener
    public final void onCancel() {
        final int i = this.a;
        ThreadUtils.e(new Runnable() { // from class: WV.J6
            @Override // java.lang.Runnable
            public final void run() {
                J.N.VIJ(0, i, K6.this.b.b);
            }
        });
    }
}
