package org.chromium.components.webauthn.cred_man;

import J.N;
import WV.AbstractC0721ah;
import WV.AbstractC1663pK;
import WV.C1943tj;
import WV.I00;
import WV.Lr;
import android.os.Build;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class CredManSupportProvider {
    public static int a;

    public static int a() {
        int i = a;
        if (i != 0) {
            return i;
        }
        if (Build.VERSION.SDK_INT < 34) {
            a = -1;
            return -1;
        }
        if (AbstractC0721ah.a.getSystemService("credential") == null) {
            a = -1;
            return -1;
        }
        a = 2;
        return 2;
    }

    public static int getCredManSupport() {
        int i;
        int i2 = a;
        if (i2 != 0) {
            return i2;
        }
        if (Build.VERSION.SDK_INT < 34) {
            a = -1;
            return -1;
        }
        int a2 = Lr.a();
        if (a2 != -1) {
            C1943tj c1943tj = C1943tj.b;
            if (c1943tj.a == 0) {
                c1943tj.a = c1943tj.a();
            }
            if (a2 >= N.IIJOO(0, 242300000, c1943tj.a, "WebAuthenticationAndroidCredMan", "min_gms_core_version_no_dots")) {
                boolean z = false;
                if (AbstractC0721ah.a.getSystemService("credential") == null) {
                    a = -1;
                    AbstractC1663pK.c("WebAuthentication.Android.CredManAvailability", false);
                    return a;
                }
                AbstractC1663pK.c("WebAuthentication.Android.CredManAvailability", true);
                if (c1943tj.b("WebAuthenticationAndroidCredMan")) {
                    if (c1943tj.a == 0) {
                        c1943tj.a = c1943tj.a();
                    }
                    boolean ZJOOZ = N.ZJOOZ(0, c1943tj.a, "WebAuthenticationAndroidCredMan", "gpm_in_cred_man", false);
                    if (I00.b().a == 4) {
                        z = true;
                    }
                    if (!ZJOOZ && !z) {
                        i = 3;
                    } else {
                        i = 2;
                    }
                    a = i;
                    return i;
                }
                a = 1;
                return 1;
            }
        }
        a = -1;
        return -1;
    }
}
