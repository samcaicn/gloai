package WV;

import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.view.WindowManager;
import android.view.WindowMetrics;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.wj, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC2135wj {
    public static boolean a(Context context) {
        boolean z;
        int i;
        float f;
        float f2;
        WindowMetrics maximumWindowMetrics;
        Rect bounds;
        Context context2;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 31) {
            z = context.isUiContext();
        } else if (i2 >= 30 && AbstractC0721ah.a(context) == null) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            AbstractC1047fk a = AbstractC1047fk.a(context);
            if (i2 >= 30) {
                if (i2 >= 30 && i2 < 33 && (context2 = ((ZH) a).u) != null) {
                    context = context2;
                }
                maximumWindowMetrics = ((WindowManager) context.getSystemService("window")).getMaximumWindowMetrics();
                bounds = maximumWindowMetrics.getBounds();
                f = Math.min(bounds.right - bounds.left, bounds.bottom - bounds.top);
                f2 = a.f;
            } else {
                int width = a.d.width();
                int height = a.d.height();
                if (width >= height) {
                    width = height;
                }
                f = width;
                f2 = a.f;
            }
            i = (int) ((f / f2) + 0.5f);
        } else {
            AbstractC1047fk a2 = AbstractC1047fk.a(context);
            int width2 = a2.d.width();
            int height2 = a2.d.height();
            if (width2 >= height2) {
                width2 = height2;
            }
            i = (int) ((width2 / a2.f) + 0.5f);
        }
        if (i < 600) {
            return false;
        }
        return true;
    }
}
