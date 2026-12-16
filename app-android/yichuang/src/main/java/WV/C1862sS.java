package WV;

import android.webkit.WebView;
import java.lang.reflect.InvocationHandler;
import org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.sS, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1862sS {
    public final WebView a;
    public final WebMessageListenerBoundaryInterface b;
    public final String[] c;

    public C1862sS(WebView webView, InvocationHandler invocationHandler) {
        this.a = webView;
        WebMessageListenerBoundaryInterface webMessageListenerBoundaryInterface = (WebMessageListenerBoundaryInterface) AbstractC0183Hb.a(WebMessageListenerBoundaryInterface.class, invocationHandler);
        this.b = webMessageListenerBoundaryInterface;
        this.c = webMessageListenerBoundaryInterface.getSupportedFeatures();
    }
}
