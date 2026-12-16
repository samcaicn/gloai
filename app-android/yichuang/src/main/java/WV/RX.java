package WV;

import android.util.Log;
import java.io.File;
import java.util.Locale;
import org.chromium.base.PathUtils;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class RX implements InterfaceC1218iM {
    public static boolean c(File file) {
        boolean exists = file.exists();
        Locale locale = Locale.US;
        if (!exists) {
            Log.i("cr_WebViewSafeMode", String.format(locale, "File does not exist (skipping): %s", file));
            return true;
        }
        if (file.delete()) {
            Log.i("cr_WebViewSafeMode", String.format(locale, "Successfully deleted %s", file));
            return true;
        }
        Log.e("cr_WebViewSafeMode", String.format(locale, "Failed to delete %s", file));
        return false;
    }

    @Override // WV.InterfaceC1218iM
    public final String a() {
        return "delete_variations_seed";
    }

    @Override // WV.InterfaceC1218iM
    public final boolean b() {
        return c(UX.e()) & c(UX.d()) & c(new File(PathUtils.b(0), "variations_stamp"));
    }
}
