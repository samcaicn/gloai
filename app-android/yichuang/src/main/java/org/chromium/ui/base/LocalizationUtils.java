package org.chromium.ui.base;

import WV.AW;
import WV.AbstractC0721ah;
import java.util.Locale;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class LocalizationUtils {
    public static String getDisplayNameForLocale(Locale locale, Locale locale2) {
        return locale.getDisplayName(locale2);
    }

    public static Locale getJavaLocale(String str, String str2, String str3) {
        return new Locale(str, str2, str3);
    }

    public static boolean isLayoutRtl() {
        if (AbstractC0721ah.a.getResources().getConfiguration().getLayoutDirection() == 1) {
            return true;
        }
        return false;
    }

    public static boolean shouldMirrorBackForwardGestures() {
        if (!AW.b.b("MirrorBackForwardGesturesInRTL")) {
            return false;
        }
        return isLayoutRtl();
    }
}
