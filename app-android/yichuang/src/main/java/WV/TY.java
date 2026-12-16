package WV;

import android.view.View;
import org.chromium.base.TraceEvent;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class TY {
    public static void a(View view, String str) {
        TraceEvent.e("requestLayout caller: ".concat(str));
        view.requestLayout();
    }
}
