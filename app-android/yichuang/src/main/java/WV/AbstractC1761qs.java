package WV;

import android.os.Bundle;
import org.chromium.content_public.browser.RenderFrameHost;
import org.chromium.content_public.browser.WebContents;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.qs, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC1761qs {
    public static void a(Bundle bundle, RenderFrameHost renderFrameHost) {
        WebContents a;
        boolean z = false;
        if (renderFrameHost != null && (a = AbstractC1742qZ.a(renderFrameHost)) != null && !a.z()) {
            z = a.F();
        }
        bundle.putBoolean("com.android.chrome.INCOGNITO", z);
    }
}
