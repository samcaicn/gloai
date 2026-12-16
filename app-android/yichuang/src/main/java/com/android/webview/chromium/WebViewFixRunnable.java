package com.android.webview.chromium;

import WV.AbstractC0480Sn;
import WV.C0662Zn;
import WV.InterfaceC0126Ew;
import WV.XT;
import WV.YT;
import WV.ZG;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.webkit.WebView;
import org.chromium.android_webview.services.SafeModeService;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class WebViewFixRunnable extends AbstractC0480Sn {
    @Override // WV.AbstractC0480Sn
    public final C0662Zn a(C0662Zn c0662Zn, ZG zg) {
        boolean equals;
        XT xt;
        Context context = c0662Zn.b;
        PackageInfo currentWebViewPackage = WebView.getCurrentWebViewPackage();
        if (currentWebViewPackage == null) {
            equals = false;
        } else {
            equals = context.getPackageName().equals(currentWebViewPackage.packageName);
        }
        if (!equals) {
            return c0662Zn;
        }
        if (zg.b() && ((YT) zg.a()).e == 4) {
            YT yt = (YT) zg.a();
            if (yt.e == 4) {
                xt = (XT) yt.f;
            } else {
                xt = XT.f;
            }
            InterfaceC0126Ew interfaceC0126Ew = xt.e;
            synchronized (SafeModeService.b) {
                SafeModeService.a(interfaceC0126Ew);
            }
            return c0662Zn;
        }
        throw new IllegalArgumentException("Expected Fix.WEBVIEW_SAFEMODE_FIX with a config");
    }
}
