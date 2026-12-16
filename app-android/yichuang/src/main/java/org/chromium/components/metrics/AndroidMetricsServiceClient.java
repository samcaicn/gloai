package org.chromium.components.metrics;

import WV.AbstractC0468Sb;
import WV.AbstractC0721ah;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class AndroidMetricsServiceClient {
    public static String getAppPackageName() {
        return AbstractC0468Sb.a.b;
    }

    public static int getInstallerPackageType() {
        if ((AbstractC0721ah.a.getApplicationInfo().flags & 1) != 0) {
            return 0;
        }
        if ("com.android.vending".equals(AbstractC0468Sb.a.g)) {
            return 1;
        }
        return 2;
    }
}
