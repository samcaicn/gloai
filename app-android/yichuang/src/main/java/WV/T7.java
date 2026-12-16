package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class T7 {
    public static void a() {
        C0686a8 c0686a8 = C0686a8.b;
        if (c0686a8.b("WebViewEnableCrash") && C0109Ef.d.c("webview-force-crash-java")) {
            throw new RuntimeException("WebView Forced Java Crash for WebView Browser Process");
        }
        if (c0686a8.b("WebViewEnableCrash") && C0109Ef.d.c("webview-force-crash-native")) {
            J.N.V(2);
        }
    }
}
