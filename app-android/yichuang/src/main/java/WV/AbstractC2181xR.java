package WV;

import android.graphics.PointF;
import android.graphics.RectF;
import org.chromium.gfx.mojom.Rect;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.xR, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC2181xR {
    public static void a(int i) {
        AbstractC1663pK.h(i, 11, "InputMethod.StylusHandwriting.Gesture");
    }

    public static Rect b(PointF pointF) {
        Rect rect = new Rect();
        rect.b = Math.round(pointF.x);
        rect.c = Math.round(pointF.y);
        rect.d = 0;
        rect.e = 0;
        return rect;
    }

    public static Rect c(RectF rectF) {
        Rect rect = new Rect();
        rect.b = Math.round(rectF.left);
        rect.c = Math.round(rectF.top);
        rect.d = Math.round(rectF.right - rectF.left);
        rect.e = Math.round(rectF.bottom - rectF.top);
        return rect;
    }

    public static C1797rR d(String str) {
        if (str == null) {
            str = "";
        }
        int length = str.length();
        short[] sArr = new short[length];
        for (int i = 0; i < length; i++) {
            sArr[i] = (short) str.charAt(i);
        }
        C1797rR c1797rR = new C1797rR();
        c1797rR.b = sArr;
        return c1797rR;
    }

    public static Rect[] e(RectF rectF) {
        return new Rect[]{b(new PointF(rectF.left, (rectF.top + rectF.bottom) / 2.0f)), b(new PointF(rectF.right, (rectF.top + rectF.bottom) / 2.0f))};
    }
}
