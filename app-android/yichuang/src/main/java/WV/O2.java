package WV;

import java.lang.reflect.Method;
import java.util.function.Consumer;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class O2 implements Consumer {
    public final /* synthetic */ int a;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        Method method = (Method) obj;
        switch (this.a) {
            case 0:
                AbstractC1663pK.h(Q2.b(method), 30, "Android.WebView.ApiCall.Overridden.WebChromeClient");
                return;
            default:
                AbstractC1663pK.h(Q2.c(method), 25, "Android.WebView.ApiCall.Overridden.WebViewClient");
                return;
        }
    }
}
