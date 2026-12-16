package WV;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.yY, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class ViewOnApplyWindowInsetsListenerC2252yY implements View.OnApplyWindowInsetsListener {
    public C0744b10 a = null;
    public final /* synthetic */ View b;
    public final /* synthetic */ WA c;

    public ViewOnApplyWindowInsetsListenerC2252yY(View view, WA wa) {
        this.b = view;
        this.c = wa;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        C0744b10 b = C0744b10.b(view, windowInsets);
        int i = Build.VERSION.SDK_INT;
        WA wa = this.c;
        if (i < 30) {
            int i2 = WJ.u1;
            View view2 = this.b;
            View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = (View.OnApplyWindowInsetsListener) view2.getTag(i2);
            if (onApplyWindowInsetsListener != null) {
                onApplyWindowInsetsListener.onApplyWindowInsets(view2, windowInsets);
            }
            if (b.equals(this.a)) {
                return wa.a(view, b).a();
            }
        }
        this.a = b;
        C0744b10 a = wa.a(view, b);
        if (i >= 30) {
            return a.a();
        }
        ViewTreeObserverOnGlobalLayoutListenerC2188xY viewTreeObserverOnGlobalLayoutListenerC2188xY = AY.a;
        view.requestApplyInsets();
        return a.a();
    }
}
