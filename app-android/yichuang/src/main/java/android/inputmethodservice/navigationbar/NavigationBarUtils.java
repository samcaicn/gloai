package android.inputmethodservice.navigationbar;

import android.content.res.Resources;
import android.util.TypedValue;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
final class NavigationBarUtils {
    private NavigationBarUtils() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int dpToPx(float dpValue, Resources res) {
        return (int) TypedValue.applyDimension(1, dpValue, res.getDisplayMetrics());
    }
}
