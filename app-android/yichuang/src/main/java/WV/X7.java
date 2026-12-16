package WV;

import android.graphics.Rect;
import android.view.DisplayCutout;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import org.chromium.android_webview.AwContents;
import org.chromium.content_public.browser.WebContents;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class X7 {
    public final H6 a;
    public View b;

    public X7(H6 h6, ViewGroup viewGroup) {
        this.a = h6;
        this.b = viewGroup;
        viewGroup.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: WV.W7
            @Override // android.view.View.OnApplyWindowInsetsListener
            public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                DisplayCutout displayCutout;
                X7 x7 = X7.this;
                if (view == x7.b && (displayCutout = windowInsets.getDisplayCutout()) != null) {
                    int safeInsetLeft = displayCutout.getSafeInsetLeft();
                    int safeInsetTop = displayCutout.getSafeInsetTop();
                    int safeInsetRight = displayCutout.getSafeInsetRight();
                    int safeInsetBottom = displayCutout.getSafeInsetBottom();
                    AwContents awContents = (AwContents) x7.a.a;
                    float f = awContents.i.a.c.f;
                    int ceil = (int) Math.ceil(safeInsetLeft / f);
                    int ceil2 = (int) Math.ceil(safeInsetTop / f);
                    int ceil3 = (int) Math.ceil(safeInsetRight / f);
                    int ceil4 = (int) Math.ceil(safeInsetBottom / f);
                    WebContents webContents = awContents.j;
                    if (webContents != null) {
                        Rect rect = awContents.s0;
                        rect.set(ceil, ceil2, ceil3, ceil4);
                        webContents.C(rect);
                    }
                }
                return windowInsets;
            }
        });
    }
}
