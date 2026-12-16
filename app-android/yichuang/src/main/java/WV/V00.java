package WV;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import java.util.Objects;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class V00 extends U00 {
    public C0929dw m;
    public C0929dw n;
    public C0929dw o;
    public C0929dw p;

    public V00(C0744b10 c0744b10, WindowInsets windowInsets) {
        super(c0744b10, windowInsets);
        this.m = null;
        this.n = null;
        this.o = null;
        this.p = null;
    }

    @Override // WV.Z00
    public final C0744b10 a() {
        return C0744b10.b(null, this.c.consumeDisplayCutout());
    }

    @Override // WV.Z00
    public final C0744b10 b() {
        return C0744b10.b(null, this.c.consumeStableInsets());
    }

    @Override // WV.Z00
    public final C0744b10 c() {
        return C0744b10.b(null, this.c.consumeSystemWindowInsets());
    }

    @Override // WV.Z00
    public final C1305jk e() {
        DisplayCutout displayCutout = this.c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new C1305jk(displayCutout);
    }

    @Override // WV.Z00
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof V00) {
            V00 v00 = (V00) obj;
            if (Objects.equals(this.c, v00.c) && Objects.equals(this.f, v00.f)) {
                if ((this.g & 6) == (v00.g & 6)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // WV.Z00
    public final C0929dw g() {
        if (this.o == null) {
            this.o = C0929dw.b(this.c.getMandatorySystemGestureInsets());
        }
        return this.o;
    }

    @Override // WV.Z00
    public final C0929dw h() {
        if (this.m == null) {
            WindowInsets windowInsets = this.c;
            this.m = C0929dw.a(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        }
        return this.m;
    }

    @Override // WV.Z00
    public final int hashCode() {
        return this.c.hashCode();
    }

    @Override // WV.Z00
    public final C0929dw i() {
        if (this.n == null) {
            this.n = C0929dw.b(this.c.getSystemGestureInsets());
        }
        return this.n;
    }

    @Override // WV.Z00
    public final C0929dw k() {
        if (this.p == null) {
            this.p = C0929dw.b(this.c.getTappableElementInsets());
        }
        return this.p;
    }

    @Override // WV.Z00
    public final C0744b10 l(int i, int i2, int i3, int i4) {
        return C0744b10.b(null, this.c.inset(i, i2, i3, i4));
    }

    @Override // WV.Z00
    public final boolean m() {
        return this.c.isConsumed();
    }
}
