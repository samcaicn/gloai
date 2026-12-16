package WV;

import java.util.HashMap;
import org.chromium.base.ThreadUtils;
import org.chromium.base.TraceEvent;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class ZI {
    public static ZI b;
    public final HashMap a = new HashMap();

    public final XI a(String str) {
        TraceEvent i = TraceEvent.i("WebView.ProfileStore.ApiCall.GET_PROFILE", null);
        try {
            ThreadUtils.a();
            XI xi = (XI) this.a.computeIfAbsent(str, new YI(0));
            if (i != null) {
                i.close();
            }
            return xi;
        } catch (Throwable th) {
            if (i != null) {
                try {
                    i.close();
                } catch (Throwable unused) {
                }
            }
            throw th;
        }
    }
}
