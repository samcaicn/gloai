package org.chromium.ui.gfx;

import WV.AbstractC0721ah;
import android.provider.Settings;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class Animation {
    public static boolean prefersReducedMotion() {
        if (Settings.Global.getFloat(AbstractC0721ah.a.getContentResolver(), "animator_duration_scale", 1.0f) == 0.0d) {
            return true;
        }
        return false;
    }
}
