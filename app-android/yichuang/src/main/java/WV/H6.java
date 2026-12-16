package WV;

import java.lang.ref.WeakReference;
import org.chromium.android_webview.AwContents;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class H6 {
    public final Object a;

    public C1550nZ a() {
        AwContents awContents = (AwContents) ((WeakReference) this.a).get();
        if (awContents == null) {
            return null;
        }
        return awContents.n0;
    }

    public int b() {
        return ((AwContents) this.a).d.getScrollX();
    }

    public int c() {
        return ((AwContents) this.a).d.getScrollY();
    }

    public H6(AwContents awContents) {
        this.a = new WeakReference(awContents);
    }
}
