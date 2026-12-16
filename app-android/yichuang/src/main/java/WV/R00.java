package WV;

import android.view.WindowInsets;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class R00 {
    public final WindowInsets.Builder a;

    public R00() {
        this(new C0744b10(), false);
        this.a = new WindowInsets.Builder();
    }

    public final C0744b10 a() {
        C0744b10 b = C0744b10.b(null, this.a.build());
        b.a.o();
        return b;
    }

    public R00(C0744b10 c0744b10, boolean z) {
    }

    public R00(C0744b10 c0744b10) {
        this(c0744b10, false);
        WindowInsets.Builder builder;
        WindowInsets a = c0744b10.a();
        if (a != null) {
            builder = new WindowInsets.Builder(a);
        } else {
            builder = new WindowInsets.Builder();
        }
        this.a = builder;
    }
}
