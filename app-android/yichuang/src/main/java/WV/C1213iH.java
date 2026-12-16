package WV;

import android.net.Network;
import android.webkit.PacProcessor;
import com.android.webview.chromium.WebViewChromiumFactoryProvider;
import org.chromium.android_webview.AwPacProcessor;
import org.chromium.base.JNIUtils;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.iH, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1213iH implements PacProcessor {
    public static final /* synthetic */ int b = 0;
    public final AwPacProcessor a = new AwPacProcessor();

    static {
        JNIUtils.a = WebViewChromiumFactoryProvider.class.getClassLoader();
        C0284Ky.i.b();
        J.N.V(5);
    }

    public final String findProxyForUrl(String str) {
        return this.a.makeProxyRequest(str);
    }

    public final Network getNetwork() {
        return this.a.getNetwork();
    }

    public final void release() {
        this.a.destroy();
    }

    public final void setNetwork(Network network) {
        this.a.setNetwork(network);
    }

    public final boolean setProxyScript(String str) {
        return this.a.setProxyScript(str);
    }
}
