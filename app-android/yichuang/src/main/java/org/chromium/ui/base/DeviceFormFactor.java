package org.chromium.ui.base;

import WV.AbstractC0721ah;
import WV.XJ;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class DeviceFormFactor {
    @Deprecated
    public static boolean isTablet() {
        if (AbstractC0721ah.a.getResources().getInteger(XJ.a) >= 2) {
            return true;
        }
        return false;
    }
}
