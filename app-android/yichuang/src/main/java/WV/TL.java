package WV;

import android.content.pm.FeatureInfo;
import android.os.Build;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class TL {
    public static Boolean a;

    public static int a(int i) {
        boolean z;
        Boolean bool = a;
        if (bool != null) {
            z = bool.booleanValue();
        } else {
            if (!"SAMSUNG".equalsIgnoreCase(Build.MANUFACTURER)) {
                a = Boolean.FALSE;
            } else {
                for (FeatureInfo featureInfo : AbstractC0721ah.a.getPackageManager().getSystemAvailableFeatures()) {
                    if ("com.sec.feature.spen_usp".equalsIgnoreCase(featureInfo.name)) {
                        a = Boolean.TRUE;
                        z = true;
                        break;
                    }
                }
                a = Boolean.FALSE;
            }
            z = false;
        }
        if (z) {
            switch (i) {
                case 211:
                    return 0;
                case 212:
                    return 1;
                case 213:
                    return 2;
                case 214:
                    return 3;
            }
        }
        return i;
    }
}
