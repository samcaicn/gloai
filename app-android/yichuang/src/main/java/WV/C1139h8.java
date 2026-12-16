package WV;

import org.chromium.android_webview.AwContents;
import org.chromium.android_webview.AwSettings;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.h8, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1139h8 {
    public boolean a;
    public boolean b;
    public int c;
    public int d;
    public float e;
    public boolean f;
    public boolean g;
    public double h;
    public boolean i;
    public int j;
    public H6 k;

    public final void a(int i, int i2, float f) {
        boolean z;
        boolean z2;
        boolean z3;
        float f2 = this.e;
        int i3 = (int) (i2 * f2 * this.h);
        boolean z4 = false;
        if (f2 != f) {
            z = true;
        } else {
            z = false;
        }
        if (!this.b && (!this.i || i3 < this.j)) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean z5 = this.a;
        if (z5 && !z2) {
            z3 = false;
        } else {
            z3 = true;
        }
        if ((this.d != i && !z5) || ((this.c != i2 && z2) || (z && z3))) {
            z4 = true;
        }
        this.d = i;
        this.c = i2;
        this.e = f;
        if (z4) {
            if (this.f) {
                this.g = true;
            } else {
                TY.a(((AwContents) this.k.a).d, "AwContents.AwLayoutSizerDelegate.requestLayout");
            }
        }
    }

    public final void b() {
        boolean z;
        H6 h6 = this.k;
        AwContents awContents = (AwContents) h6.a;
        if (awContents.d.getLayoutParams() != null && awContents.d.getLayoutParams().height == -2) {
            z = true;
        } else {
            z = false;
        }
        AwSettings awSettings = ((AwContents) h6.a).A;
        synchronized (awSettings.j) {
            try {
                if (awSettings.L != z) {
                    awSettings.L = z;
                    awSettings.y0.b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
