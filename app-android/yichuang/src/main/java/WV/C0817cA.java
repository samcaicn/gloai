package WV;

import android.content.Context;
import android.location.LocationManager;
import android.os.UserManager;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.cA, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0817cA {
    public static C0817cA a;

    public static boolean a() {
        LocationManager locationManager;
        Context context = AbstractC0721ah.a;
        if (!((UserManager) context.getSystemService("user")).hasUserRestriction("no_share_location") && (locationManager = (LocationManager) context.getSystemService("location")) != null && locationManager.isLocationEnabled()) {
            return true;
        }
        return false;
    }
}
