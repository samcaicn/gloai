package WV;

import android.content.Context;
import android.util.DisplayMetrics;
import android.util.TypedValue;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.lk, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC1433lk {
    public static void a(Context context, DisplayMetrics displayMetrics) {
        int i = displayMetrics.densityDpi;
        context.getResources().getValue(UJ.j, new TypedValue(), true);
        int ceil = ((int) Math.ceil(((int) (i * r1.getFloat())) / 20.0f)) * 20;
        float f = ceil / displayMetrics.densityDpi;
        displayMetrics.density *= f;
        displayMetrics.densityDpi = ceil;
        displayMetrics.xdpi *= f;
        displayMetrics.ydpi *= f;
    }

    public static void b(Context context, DisplayMetrics displayMetrics) {
        int i = displayMetrics.densityDpi;
        context.getResources().getValue(UJ.G, new TypedValue(), true);
        int ceil = ((int) Math.ceil(((int) (i * r1.getFloat())) / 10.0f)) * 10;
        float f = ceil / displayMetrics.densityDpi;
        displayMetrics.density *= f;
        displayMetrics.densityDpi = ceil;
        displayMetrics.xdpi *= f;
        displayMetrics.ydpi *= f;
    }
}
