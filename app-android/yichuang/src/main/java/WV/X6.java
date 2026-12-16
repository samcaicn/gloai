package WV;

import org.chromium.android_webview.AwContents;
import org.chromium.components.navigation_interception.InterceptNavigationDelegate;
import org.chromium.content_public.browser.NavigationHandle;
import org.chromium.url.GURL;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class X6 extends InterceptNavigationDelegate {
    public final /* synthetic */ AwContents a;

    public X6(AwContents awContents) {
        this.a = awContents;
    }

    @Override // org.chromium.components.navigation_interception.InterceptNavigationDelegate
    public final void a(NavigationHandle navigationHandle, C1280jL c1280jL) {
        GURL gurl;
        if (!AbstractC1776r6.a(navigationHandle.a)) {
            if (navigationHandle.e.a.isEmpty()) {
                gurl = navigationHandle.d;
            } else {
                gurl = navigationHandle.e;
            }
            C2097w7 c2097w7 = this.a.n.a;
            String str = gurl.a;
            HandlerC1777r7 handlerC1777r7 = c2097w7.d;
            handlerC1777r7.sendMessage(handlerC1777r7.obtainMessage(2, str));
        }
        c1280jL.a(Boolean.FALSE);
    }
}
