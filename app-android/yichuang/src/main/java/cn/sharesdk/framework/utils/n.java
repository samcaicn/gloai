package cn.sharesdk.framework.utils;

import android.os.Build;
import android.text.TextUtils;
import android.webkit.WebSettings;
import android.webkit.WebView;

/* compiled from: WebViewUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class n {
    public static void a(WebView webView, boolean z) {
        if (webView == null) {
            return;
        }
        try {
            webView.getSettings().setAllowFileAccess(z);
            webView.getSettings().setSavePassword(z);
            if (Build.VERSION.SDK_INT >= 16) {
                webView.getSettings().setAllowFileAccessFromFileURLs(z);
                webView.getSettings().setAllowUniversalAccessFromFileURLs(z);
            }
        } catch (Throwable unused) {
        }
    }

    public static void a(WebSettings webSettings, boolean z) {
        if (webSettings == null) {
            return;
        }
        try {
            String a = i.a("opxLWrBMJweIF1SCwqo+hR2cd4CvxbDxONkTFgKvZMc=");
            if (!TextUtils.isEmpty(a)) {
                webSettings.getClass().getMethod(a, Boolean.TYPE).invoke(webSettings, Boolean.valueOf(z));
            }
            SSDKLog.b().b("wvs");
        } catch (Throwable th) {
            SSDKLog.b().c(th);
        }
    }
}
