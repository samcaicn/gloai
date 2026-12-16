package WV;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.yi, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC2262yi {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v6 */
    public static int a(Context context) {
        int i = 0;
        int i2 = 0;
        i = 0;
        try {
            TypedArray obtainStyledAttributes = AbstractC1427le.b(context).getTheme().obtainStyledAttributes(new int[]{R.attr.isLightTheme});
            try {
                if (obtainStyledAttributes.hasValue(0)) {
                    i = obtainStyledAttributes.getBoolean(0, true);
                    if (i != 0) {
                        i2 = 2;
                    } else {
                        i2 = 1;
                    }
                }
                return i2;
            } finally {
                obtainStyledAttributes.recycle();
            }
        } catch (RuntimeException e) {
            if ("AssetManager has been destroyed".equals(e.getMessage())) {
                return i;
            }
            throw e;
        }
    }

    public static int b(Context context) {
        int i = AbstractC1427le.b(context).getResources().getConfiguration().uiMode & 48;
        if (i != 16) {
            if (i != 32) {
                return 0;
            }
            return 1;
        }
        return 2;
    }
}
