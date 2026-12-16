package WV;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AY {
    public static final ViewTreeObserverOnGlobalLayoutListenerC2188xY a = new ViewTreeObserverOnGlobalLayoutListenerC2188xY();

    public static void a(View view, C0744b10 c0744b10) {
        WindowInsets dispatchApplyWindowInsets;
        int i = Build.VERSION.SDK_INT;
        WindowInsets a2 = c0744b10.a();
        if (a2 != null) {
            if (i >= 30) {
                dispatchApplyWindowInsets = view.dispatchApplyWindowInsets(a2);
            } else {
                int i2 = FY.a;
                dispatchApplyWindowInsets = view.dispatchApplyWindowInsets(a2);
            }
            if (!dispatchApplyWindowInsets.equals(a2)) {
                C0744b10.b(view, dispatchApplyWindowInsets);
            }
        }
    }

    public static void b(View view, K k) {
        J j;
        if (k == null && (view.getAccessibilityDelegate() instanceof J)) {
            k = new K();
        }
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
        if (k == null) {
            j = null;
        } else {
            j = k.b;
        }
        view.setAccessibilityDelegate(j);
    }

    public static void c(View view, WA wa) {
        int i = Build.VERSION.SDK_INT;
        ViewOnApplyWindowInsetsListenerC2252yY viewOnApplyWindowInsetsListenerC2252yY = new ViewOnApplyWindowInsetsListenerC2252yY(view, wa);
        if (i < 30) {
            view.setTag(WJ.s1, viewOnApplyWindowInsetsListenerC2252yY);
        }
        if (view.getTag(WJ.r1) != null) {
            return;
        }
        view.setOnApplyWindowInsetsListener(viewOnApplyWindowInsetsListenerC2252yY);
    }
}
