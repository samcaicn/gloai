package WV;

import android.view.View;
import org.chromium.android_webview.devui.MainActivity;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class WA {
    public final /* synthetic */ int a;

    public /* synthetic */ WA(int i) {
        this.a = i;
    }

    public final C0744b10 a(View view, C0744b10 c0744b10) {
        switch (this.a) {
            case 0:
                int i = MainActivity.D;
                C0929dw f = c0744b10.a.f(519);
                view.setPadding(view.getPaddingLeft(), f.b, view.getPaddingRight(), view.getPaddingBottom());
                return c0744b10;
            default:
                int i2 = MainActivity.D;
                view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), c0744b10.a.f(519).d);
                return C0744b10.b;
        }
    }
}
