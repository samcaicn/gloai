package com.android.webview.chromium;

import android.content.res.Configuration;
import android.graphics.Canvas;
import android.util.SparseArray;
import android.view.ViewStructure;
import android.webkit.WebView;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class w implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ WebViewChromium b;
    public final /* synthetic */ Object c;

    public /* synthetic */ w(WebViewChromium webViewChromium, Object obj, int i) {
        this.a = i;
        this.c = obj;
        this.b = webViewChromium;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.setPictureListener((WebView.PictureListener) this.c);
                return;
            case 1:
                this.b.autofill((SparseArray) this.c);
                return;
            case 2:
                this.b.onProvideVirtualStructure((ViewStructure) this.c);
                return;
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                this.b.onDraw((Canvas) this.c);
                return;
            default:
                this.b.onConfigurationChanged((Configuration) this.c);
                return;
        }
    }
}
