package org.chromium.device.screen_orientation;

import WV.AbstractC0721ah;
import android.provider.Settings;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class ScreenOrientationListener {
    public static boolean isAutoRotateEnabledByUser() {
        if (Settings.System.getInt(AbstractC0721ah.a.getContentResolver(), "accelerometer_rotation", 0) != 1) {
            return false;
        }
        return true;
    }
}
