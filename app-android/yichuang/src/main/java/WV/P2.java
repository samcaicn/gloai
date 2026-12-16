package WV;

import java.util.function.IntConsumer;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class P2 implements IntConsumer {
    public final /* synthetic */ int a;

    @Override // java.util.function.IntConsumer
    public final void accept(int i) {
        switch (this.a) {
            case 0:
                AbstractC1663pK.e(i, "Android.WebView.ApiCall.Overridden.WebChromeClient.Count");
                return;
            default:
                AbstractC1663pK.e(i, "Android.WebView.ApiCall.Overridden.WebViewClient.Count");
                return;
        }
    }
}
