package WV;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.view.View;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class Y7 {
    public static final int[] c = {0, 0};
    public static final Rect d = new Rect();
    public static final Rect e = new Rect();
    public static final Rect f = new Rect();
    public static final Matrix g = new Matrix();
    public H6 a;
    public View b;

    public static void a(View view, Rect rect) {
        if (view == null) {
            rect.set(0, 0, 0, 0);
            return;
        }
        int[] iArr = c;
        view.getLocationOnScreen(iArr);
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i = iArr[0];
        int i2 = iArr[1];
        rect.set(i, i2, measuredWidth + i, measuredHeight + i2);
    }
}
