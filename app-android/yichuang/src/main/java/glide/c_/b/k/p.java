package glide.c_.b.k;

import android.webkit.JsPromptResult;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.alipay.sdk.widget.WebViewWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class p extends WebChromeClient {
    public final /* synthetic */ WebViewWindow a;

    public p(WebViewWindow webViewWindow) {
        this.a = webViewWindow;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        return WebViewWindow.n(this.a).a(this.a, str, str2, str3, jsPromptResult);
    }

    @Override // android.webkit.WebChromeClient
    public void onProgressChanged(WebView webView, int i) {
        if (i == 100) {
            WebViewWindow.m(this.a).setVisibility(4);
            return;
        }
        if (4 == WebViewWindow.m(this.a).getVisibility()) {
            WebViewWindow.m(this.a).setVisibility(0);
        }
        WebViewWindow.m(this.a).setProgress(i);
    }

    @Override // android.webkit.WebChromeClient
    public void onReceivedTitle(WebView webView, String str) {
        WebViewWindow.n(this.a).e(this.a, str);
    }
}
