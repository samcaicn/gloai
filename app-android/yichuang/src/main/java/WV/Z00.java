package WV;

import android.os.Build;
import android.view.View;
import java.util.Objects;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class Z00 {
    public static final C0744b10 b;
    public final C0744b10 a;

    static {
        R00 r00;
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            r00 = new R00();
        } else if (i >= 30) {
            r00 = new R00();
        } else {
            r00 = new R00();
        }
        b = r00.a().a.a().a.b().a.c();
    }

    public Z00(C0744b10 c0744b10) {
        this.a = c0744b10;
    }

    public C0744b10 a() {
        return this.a;
    }

    public C0744b10 b() {
        return this.a;
    }

    public C0744b10 c() {
        return this.a;
    }

    public C1305jk e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Z00)) {
            return false;
        }
        Z00 z00 = (Z00) obj;
        if (n() == z00.n() && m() == z00.m() && Objects.equals(j(), z00.j()) && Objects.equals(h(), z00.h()) && Objects.equals(e(), z00.e())) {
            return true;
        }
        return false;
    }

    public C0929dw f(int i) {
        return C0929dw.e;
    }

    public C0929dw g() {
        return j();
    }

    public C0929dw h() {
        return C0929dw.e;
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(n()), Boolean.valueOf(m()), j(), h(), e());
    }

    public C0929dw i() {
        return j();
    }

    public C0929dw j() {
        return C0929dw.e;
    }

    public C0929dw k() {
        return j();
    }

    public C0744b10 l(int i, int i2, int i3, int i4) {
        return b;
    }

    public boolean m() {
        return false;
    }

    public boolean n() {
        return false;
    }

    public void o() {
    }

    public void d(View view) {
    }

    public void p(C0744b10 c0744b10) {
    }

    public void q(int i) {
    }
}
