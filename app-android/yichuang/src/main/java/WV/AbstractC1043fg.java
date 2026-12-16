package WV;

import java.io.File;
import java.util.HashMap;
import java.util.HashSet;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.fg, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC1043fg {
    public static boolean a(File file) {
        HashMap hashMap = C1473mM.b;
        C1473mM c1473mM = AbstractC1409lM.a;
        String packageName = AbstractC0721ah.a.getPackageName();
        c1473mM.getClass();
        if (!C1473mM.b(packageName)) {
            AbstractC1663pK.c("Android.WebView.ComponentUpdater.SafeModeActionExecuted", false);
            return false;
        }
        HashSet c = C1473mM.c(packageName);
        if (!c.isEmpty() && c.contains("reset_component_updater")) {
            if (!AbstractC0350Nn.b(file)) {
                AbstractC2269yp.a("Failed to delete ", file.getAbsolutePath(), "cr_AwCUSafeMode");
            }
            AbstractC1663pK.c("Android.WebView.ComponentUpdater.SafeModeActionExecuted", true);
            return true;
        }
        AbstractC1663pK.c("Android.WebView.ComponentUpdater.SafeModeActionExecuted", false);
        return false;
    }
}
