package WV;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class V2 {
    public static final PorterDuff.Mode b = PorterDuff.Mode.SRC_IN;
    public static V2 c;
    public C1728qL a;

    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, WV.V2] */
    public static synchronized void b() {
        synchronized (V2.class) {
            if (c == null) {
                ?? obj = new Object();
                c = obj;
                obj.a = C1728qL.b();
                C1728qL c1728qL = c.a;
                U2 u2 = new U2();
                synchronized (c1728qL) {
                    c1728qL.e = u2;
                }
            }
        }
    }

    public static void c(Drawable drawable, C1482mV c1482mV, int[] iArr) {
        ColorStateList colorStateList;
        PorterDuff.Mode mode;
        PorterDuff.Mode mode2 = C1728qL.f;
        int[] state = drawable.getState();
        if (drawable.mutate() == drawable) {
            if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
                drawable.setState(new int[0]);
                drawable.setState(state);
            }
            boolean z = c1482mV.d;
            if (!z && !c1482mV.c) {
                drawable.clearColorFilter();
                return;
            }
            PorterDuffColorFilter porterDuffColorFilter = null;
            if (z) {
                colorStateList = c1482mV.a;
            } else {
                colorStateList = null;
            }
            if (c1482mV.c) {
                mode = c1482mV.b;
            } else {
                mode = C1728qL.f;
            }
            if (colorStateList != null && mode != null) {
                porterDuffColorFilter = C1728qL.e(colorStateList.getColorForState(iArr, 0), mode);
            }
            drawable.setColorFilter(porterDuffColorFilter);
        }
    }

    public final synchronized Drawable a(Context context, int i) {
        return this.a.c(context, i);
    }
}
