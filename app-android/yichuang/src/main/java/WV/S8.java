package WV;

import org.chromium.android_webview.AwContents;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class S8 {
    public final H6 a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public boolean h;
    public boolean i;
    public int j;
    public int k;

    public S8(H6 h6) {
        this.a = h6;
    }

    public final boolean a(int i, int i2) {
        H6 h6 = this.a;
        int b = h6.b();
        int c = h6.c();
        int min = Math.min(this.d, Math.max(0, i)) - b;
        int min2 = Math.min(this.e, Math.max(0, i2)) - c;
        if (min == 0 && min2 == 0) {
            return false;
        }
        int i3 = b + min;
        int i4 = c + min2;
        long min3 = Math.min((Math.max(Math.abs(min), Math.abs(min2)) * 1000) / 480, 750);
        String str = AwContents.C0;
        AwContents awContents = (AwContents) h6.a;
        if (!awContents.p(0)) {
            J.N.VIIJJ(0, i3, i4, awContents.b, min3);
        }
        awContents.d.postInvalidateOnAnimation();
        return true;
    }

    public final void b(int i, int i2) {
        int min = Math.min(this.d, Math.max(0, i));
        int min2 = Math.min(this.e, Math.max(0, i2));
        if (this.h) {
            this.j = min;
            this.k = min2;
            this.i = true;
        } else if (min != this.b || min2 != this.c) {
            this.b = min;
            this.c = min2;
            H6 h6 = this.a;
            String str = AwContents.C0;
            AwContents awContents = (AwContents) h6.a;
            if (!awContents.p(0)) {
                J.N.VIIJ(2, min, min2, awContents.b);
            }
        }
    }
}
