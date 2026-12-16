package WV;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.Objects;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.b10, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0744b10 {
    public static final C0744b10 b;
    public final Z00 a;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            b = Y00.r;
        } else if (i >= 30) {
            b = X00.q;
        } else {
            b = Z00.b;
        }
    }

    public C0744b10(WindowInsets windowInsets) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            this.a = new V00(this, windowInsets);
        } else if (i >= 30) {
            this.a = new V00(this, windowInsets);
        } else {
            this.a = new V00(this, windowInsets);
        }
    }

    public static C0744b10 b(View view, WindowInsets windowInsets) {
        C0744b10 c0744b10 = new C0744b10(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            ViewTreeObserverOnGlobalLayoutListenerC2188xY viewTreeObserverOnGlobalLayoutListenerC2188xY = AY.a;
            WindowInsets rootWindowInsets = view.getRootWindowInsets();
            C0744b10 c0744b102 = null;
            if (rootWindowInsets != null) {
                c0744b102 = b(null, rootWindowInsets);
                Z00 z00 = c0744b102.a;
                z00.p(c0744b102);
                z00.d(view.getRootView());
            }
            Z00 z002 = c0744b10.a;
            z002.p(c0744b102);
            z002.d(view.getRootView());
            z002.q(view.getWindowSystemUiVisibility());
        }
        return c0744b10;
    }

    public final WindowInsets a() {
        Z00 z00 = this.a;
        if (z00 instanceof U00) {
            return ((U00) z00).c;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0744b10)) {
            return false;
        }
        return Objects.equals(this.a, ((C0744b10) obj).a);
    }

    public final int hashCode() {
        Z00 z00 = this.a;
        if (z00 == null) {
            return 0;
        }
        return z00.hashCode();
    }

    public C0744b10() {
        this.a = new Z00(this);
    }
}
