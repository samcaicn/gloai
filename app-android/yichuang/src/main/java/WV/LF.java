package WV;

import android.graphics.Rect;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class LF {
    public final Rect a;
    public final Rect b;

    public LF(int i, int i2, Rect rect, int[] iArr, int[] iArr2) {
        this.a = new Rect(rect.left, rect.top, i - rect.right, i2 - rect.bottom);
        int[] iArr3 = new int[iArr.length];
        int[] iArr4 = new int[iArr2.length];
        System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
        System.arraycopy(iArr2, 0, iArr4, 0, iArr2.length);
        this.b = new Rect(iArr3[0], iArr4[0], iArr3[1], iArr4[1]);
    }
}
