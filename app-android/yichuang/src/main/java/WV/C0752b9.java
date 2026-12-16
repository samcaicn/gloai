package WV;

import android.content.Context;
import org.chromium.android_webview.AwBrowserContext;
import org.chromium.android_webview.AwContentsIoThreadClient;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.b9, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0752b9 {
    public Y8 a;
    public final AwContentsIoThreadClient b;
    public final C0816c9 d;
    public final AwBrowserContext e;
    public final Object f = new Object();
    public final Z8 c = new Z8(this);

    public C0752b9(Context context, AwBrowserContext awBrowserContext) {
        this.e = awBrowserContext;
        this.d = new C0816c9(context, awBrowserContext);
        C0687a9 c0687a9 = new C0687a9(this);
        this.b = c0687a9;
        J.N.VJO(0, awBrowserContext.e, c0687a9);
    }
}
