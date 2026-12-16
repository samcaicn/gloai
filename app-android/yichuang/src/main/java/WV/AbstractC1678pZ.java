package WV;

import org.chromium.content.browser.webcontents.WebContentsImpl;
import org.chromium.content.browser.webcontents.WebContentsObserverProxy;
import org.chromium.content_public.browser.LoadCommittedDetails;
import org.chromium.content_public.browser.MediaSession;
import org.chromium.content_public.browser.NavigationHandle;
import org.chromium.content_public.browser.WebContents;
import org.chromium.ui.base.WindowAndroid;
import org.chromium.url.GURL;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.pZ, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC1678pZ {
    public WebContents a;

    public AbstractC1678pZ(WebContents webContents) {
        c(webContents);
    }

    public final void c(WebContents webContents) {
        WebContentsObserverProxy webContentsObserverProxy;
        WebContents webContents2 = this.a;
        if (webContents2 != webContents) {
            if (webContents2 != null && (webContentsObserverProxy = ((WebContentsImpl) ((InterfaceC1614oZ) webContents2)).d) != null) {
                webContentsObserverProxy.c.c(this);
            }
            this.a = webContents;
            if (webContents != null) {
                WebContentsImpl webContentsImpl = (WebContentsImpl) ((InterfaceC1614oZ) webContents);
                if (webContentsImpl.d == null) {
                    webContentsImpl.d = new WebContentsObserverProxy(webContentsImpl);
                }
                webContentsImpl.d.c.b(this);
            }
        }
    }

    public void didChangeThemeColor() {
    }

    public void didChangeVisibleSecurityState() {
    }

    public void didFirstVisuallyNonEmptyPaint() {
    }

    public void frameReceivedUserActivation() {
    }

    public void mediaStartedPlaying() {
    }

    public void mediaStoppedPlaying() {
    }

    public void navigationEntriesChanged() {
    }

    public void navigationEntriesDeleted() {
    }

    public void onBackgroundColorChanged() {
    }

    public void onWebContentsFocused() {
    }

    public void onWebContentsLostFocus() {
    }

    public void primaryMainDocumentElementAvailable() {
    }

    public void webContentsDestroyed() {
    }

    public void d(WindowAndroid windowAndroid) {
    }

    public void didFinishNavigationInPrimaryMainFrame(NavigationHandle navigationHandle) {
    }

    public void didRedirectNavigation(NavigationHandle navigationHandle) {
    }

    public void didStartLoading(GURL gurl) {
    }

    public void didStartNavigationInPrimaryMainFrame(NavigationHandle navigationHandle) {
    }

    public void e(C0095Dr c0095Dr) {
    }

    public void f(C0095Dr c0095Dr) {
    }

    public void hasEffectivelyFullscreenVideoChange(boolean z) {
    }

    public void loadProgressChanged(float f) {
    }

    public void mediaSessionCreated(MediaSession mediaSession) {
    }

    public void navigationEntryCommitted(LoadCommittedDetails loadCommittedDetails) {
    }

    public void onVisibilityChanged(int i) {
    }

    public void primaryMainFrameRenderProcessGone(int i) {
    }

    public void safeAreaConstraintChanged(boolean z) {
    }

    public void titleWasSet(String str) {
    }

    public void viewportFitChanged(int i) {
    }

    public void virtualKeyboardModeChanged(int i) {
    }

    public void b(C0095Dr c0095Dr, int i) {
    }

    public void didStopLoading(GURL gurl, boolean z) {
    }

    public void didToggleFullscreenModeForTab(boolean z, boolean z2) {
    }

    public void a(C0095Dr c0095Dr, GURL gurl, boolean z, int i) {
    }

    public void didFailLoad(boolean z, int i, GURL gurl, int i2) {
    }
}
