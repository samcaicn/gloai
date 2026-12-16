package WV;

import java.util.function.Function;
import org.chromium.android_webview.AwBrowserContext;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class YI implements Function {
    public final /* synthetic */ int a;

    public /* synthetic */ YI(int i) {
        this.a = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        String str = (String) obj;
        switch (this.a) {
            case 0:
                AwBrowserContext a = AbstractC1007f6.a(str, false);
                if (a != null) {
                    return new XI(a);
                }
                return null;
            default:
                return new XI(AbstractC1007f6.a(str, true));
        }
    }
}
