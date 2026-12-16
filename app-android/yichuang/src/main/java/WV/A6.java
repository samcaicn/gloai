package WV;

import java.util.function.BooleanSupplier;
import org.chromium.android_webview.AwContents;
import org.chromium.android_webview.AwCookieManager;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class A6 implements BooleanSupplier {
    public final /* synthetic */ AwContents a;

    public /* synthetic */ A6(AwContents awContents) {
        this.a = awContents;
    }

    @Override // java.util.function.BooleanSupplier
    public final boolean getAsBoolean() {
        AwCookieManager awCookieManager = this.a.c.g;
        return J.N.ZJO(3, awCookieManager.a, awCookieManager);
    }
}
