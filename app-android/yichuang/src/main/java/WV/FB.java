package WV;

import android.adservices.measurement.MeasurementManager;
import android.content.Context;
import android.os.Build;
import android.os.ext.SdkExtensions;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class FB {
    public final KB a;

    public FB(KB kb) {
        this.a = kb;
    }

    public static final FB a(Context context) {
        int i;
        KB kb;
        MeasurementManager measurementManager;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 33) {
            SdkExtensions.getExtensionVersion(1000000);
        }
        int i3 = 0;
        if (i2 >= 33) {
            i = SdkExtensions.getExtensionVersion(1000000);
        } else {
            i = 0;
        }
        if (i >= 5) {
            kb = new KB(AbstractC2165xB.a(context.getSystemService(AbstractC2165xB.b())));
        } else {
            if (i2 == 31 || i2 == 32) {
                i3 = SdkExtensions.getExtensionVersion(31);
            }
            if (i3 >= 9) {
                try {
                    measurementManager = MeasurementManager.get(context);
                    kb = new KB(measurementManager);
                } catch (NoClassDefFoundError unused) {
                    int i4 = Build.VERSION.SDK_INT;
                    if (i4 == 31 || i4 == 32) {
                        SdkExtensions.getExtensionVersion(31);
                    }
                }
            }
            kb = null;
        }
        if (kb == null) {
            return null;
        }
        return new FB(kb);
    }
}
