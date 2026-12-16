package org.chromium.content.browser.webcontents;

import J.N;
import WV.AbstractC1678pZ;
import WV.AbstractC1960u;
import WV.C0095Dr;
import WV.C1339kG;
import WV.C1403lG;
import WV.Q6;
import org.chromium.content_public.browser.LoadCommittedDetails;
import org.chromium.content_public.browser.MediaSession;
import org.chromium.content_public.browser.NavigationHandle;
import org.chromium.ui.base.WindowAndroid;
import org.chromium.url.GURL;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class WebContentsObserverProxy extends AbstractC1678pZ {
    public long b;
    public final C1403lG c = new C1403lG();

    public WebContentsObserverProxy(WebContentsImpl webContentsImpl) {
        this.b = N.JOO(11, this, webContentsImpl);
    }

    @Override // WV.AbstractC1678pZ
    public final void a(C0095Dr c0095Dr, GURL gurl, boolean z, int i) {
        C1403lG c1403lG = this.c;
        C1339kG a = Q6.a(c1403lG, c1403lG);
        while (a.hasNext()) {
            ((AbstractC1678pZ) a.next()).a(c0095Dr, gurl, z, i);
        }
    }

    @Override // WV.AbstractC1678pZ
    public final void b(C0095Dr c0095Dr, int i) {
        C1403lG c1403lG = this.c;
        C1339kG a = Q6.a(c1403lG, c1403lG);
        while (a.hasNext()) {
            ((AbstractC1678pZ) a.next()).b(c0095Dr, i);
        }
    }

    @Override // WV.AbstractC1678pZ
    public final void d(WindowAndroid windowAndroid) {
        C1403lG c1403lG = this.c;
        C1339kG a = Q6.a(c1403lG, c1403lG);
        while (a.hasNext()) {
            ((AbstractC1678pZ) a.next()).d(windowAndroid);
        }
    }

    @Override // WV.AbstractC1678pZ
    public final void didChangeThemeColor() {
        C1403lG c1403lG = this.c;
        C1339kG a = Q6.a(c1403lG, c1403lG);
        while (a.hasNext()) {
            ((AbstractC1678pZ) a.next()).didChangeThemeColor();
        }
    }

    @Override // WV.AbstractC1678pZ
    public final void didChangeVisibleSecurityState() {
        C1403lG c1403lG = this.c;
        C1339kG a = Q6.a(c1403lG, c1403lG);
        while (a.hasNext()) {
            ((AbstractC1678pZ) a.next()).didChangeVisibleSecurityState();
        }
    }

    @Override // WV.AbstractC1678pZ
    public final void didFailLoad(boolean z, int i, GURL gurl, int i2) {
        C1403lG c1403lG = this.c;
        C1339kG a = Q6.a(c1403lG, c1403lG);
        while (a.hasNext()) {
            ((AbstractC1678pZ) a.next()).didFailLoad(z, i, gurl, i2);
        }
    }

    public final void didFinishLoadInPrimaryMainFrame(int i, int i2, GURL gurl, boolean z, int i3) {
        a(new C0095Dr(i, i2), gurl, z, i3);
    }

    @Override // WV.AbstractC1678pZ
    public final void didFinishNavigationInPrimaryMainFrame(NavigationHandle navigationHandle) {
        C1403lG c1403lG = this.c;
        C1339kG a = Q6.a(c1403lG, c1403lG);
        while (a.hasNext()) {
            ((AbstractC1678pZ) a.next()).didFinishNavigationInPrimaryMainFrame(navigationHandle);
        }
    }

    @Override // WV.AbstractC1678pZ
    public final void didFirstVisuallyNonEmptyPaint() {
        C1403lG c1403lG = this.c;
        C1339kG a = Q6.a(c1403lG, c1403lG);
        while (a.hasNext()) {
            ((AbstractC1678pZ) a.next()).didFirstVisuallyNonEmptyPaint();
        }
    }

    @Override // WV.AbstractC1678pZ
    public final void didRedirectNavigation(NavigationHandle navigationHandle) {
        C1403lG c1403lG = this.c;
        C1339kG a = Q6.a(c1403lG, c1403lG);
        while (a.hasNext()) {
            ((AbstractC1678pZ) a.next()).didRedirectNavigation(navigationHandle);
        }
    }

    @Override // WV.AbstractC1678pZ
    public final void didStartLoading(GURL gurl) {
        C1403lG c1403lG = this.c;
        C1339kG a = Q6.a(c1403lG, c1403lG);
        while (a.hasNext()) {
            ((AbstractC1678pZ) a.next()).didStartLoading(gurl);
        }
    }

    @Override // WV.AbstractC1678pZ
    public final void didStartNavigationInPrimaryMainFrame(NavigationHandle navigationHandle) {
        C1403lG c1403lG = this.c;
        C1339kG a = Q6.a(c1403lG, c1403lG);
        while (a.hasNext()) {
            ((AbstractC1678pZ) a.next()).didStartNavigationInPrimaryMainFrame(navigationHandle);
        }
    }

    @Override // WV.AbstractC1678pZ
    public final void didStopLoading(GURL gurl, boolean z) {
        C1403lG c1403lG = this.c;
        C1339kG a = Q6.a(c1403lG, c1403lG);
        while (a.hasNext()) {
            ((AbstractC1678pZ) a.next()).didStopLoading(gurl, z);
        }
    }

    @Override // WV.AbstractC1678pZ
    public final void didToggleFullscreenModeForTab(boolean z, boolean z2) {
        C1403lG c1403lG = this.c;
        C1339kG a = Q6.a(c1403lG, c1403lG);
        while (a.hasNext()) {
            ((AbstractC1678pZ) a.next()).didToggleFullscreenModeForTab(z, z2);
        }
    }

    public final void documentLoadedInPrimaryMainFrame(int i, int i2, int i3) {
        b(new C0095Dr(i, i2), i3);
    }

    @Override // WV.AbstractC1678pZ
    public final void e(C0095Dr c0095Dr) {
        C1403lG c1403lG = this.c;
        C1339kG a = Q6.a(c1403lG, c1403lG);
        while (a.hasNext()) {
            ((AbstractC1678pZ) a.next()).e(c0095Dr);
        }
    }

    @Override // WV.AbstractC1678pZ
    public final void f(C0095Dr c0095Dr) {
        C1403lG c1403lG = this.c;
        C1339kG a = Q6.a(c1403lG, c1403lG);
        while (a.hasNext()) {
            ((AbstractC1678pZ) a.next()).f(c0095Dr);
        }
    }

    @Override // WV.AbstractC1678pZ
    public final void frameReceivedUserActivation() {
        C1403lG c1403lG = this.c;
        C1339kG a = Q6.a(c1403lG, c1403lG);
        while (a.hasNext()) {
            ((AbstractC1678pZ) a.next()).frameReceivedUserActivation();
        }
    }

    @Override // WV.AbstractC1678pZ
    public final void hasEffectivelyFullscreenVideoChange(boolean z) {
        C1403lG c1403lG = this.c;
        C1339kG a = Q6.a(c1403lG, c1403lG);
        while (a.hasNext()) {
            ((AbstractC1678pZ) a.next()).hasEffectivelyFullscreenVideoChange(z);
        }
    }

    @Override // WV.AbstractC1678pZ
    public final void loadProgressChanged(float f) {
        C1403lG c1403lG = this.c;
        C1339kG a = Q6.a(c1403lG, c1403lG);
        while (a.hasNext()) {
            ((AbstractC1678pZ) a.next()).loadProgressChanged(f);
        }
    }

    @Override // WV.AbstractC1678pZ
    public final void mediaSessionCreated(MediaSession mediaSession) {
        C1403lG c1403lG = this.c;
        C1339kG a = Q6.a(c1403lG, c1403lG);
        while (a.hasNext()) {
            ((AbstractC1678pZ) a.next()).mediaSessionCreated(mediaSession);
        }
    }

    @Override // WV.AbstractC1678pZ
    public final void mediaStartedPlaying() {
        C1403lG c1403lG = this.c;
        C1339kG a = Q6.a(c1403lG, c1403lG);
        while (a.hasNext()) {
            ((AbstractC1678pZ) a.next()).mediaStartedPlaying();
        }
    }

    @Override // WV.AbstractC1678pZ
    public final void mediaStoppedPlaying() {
        C1403lG c1403lG = this.c;
        C1339kG a = Q6.a(c1403lG, c1403lG);
        while (a.hasNext()) {
            ((AbstractC1678pZ) a.next()).mediaStoppedPlaying();
        }
    }

    @Override // WV.AbstractC1678pZ
    public final void navigationEntriesChanged() {
        C1403lG c1403lG = this.c;
        C1339kG a = Q6.a(c1403lG, c1403lG);
        while (a.hasNext()) {
            ((AbstractC1678pZ) a.next()).navigationEntriesChanged();
        }
    }

    @Override // WV.AbstractC1678pZ
    public final void navigationEntriesDeleted() {
        C1403lG c1403lG = this.c;
        C1339kG a = Q6.a(c1403lG, c1403lG);
        while (a.hasNext()) {
            ((AbstractC1678pZ) a.next()).navigationEntriesDeleted();
        }
    }

    @Override // WV.AbstractC1678pZ
    public final void navigationEntryCommitted(LoadCommittedDetails loadCommittedDetails) {
        C1403lG c1403lG = this.c;
        C1339kG a = Q6.a(c1403lG, c1403lG);
        while (a.hasNext()) {
            ((AbstractC1678pZ) a.next()).navigationEntryCommitted(loadCommittedDetails);
        }
    }

    @Override // WV.AbstractC1678pZ
    public final void onBackgroundColorChanged() {
        C1403lG c1403lG = this.c;
        C1339kG a = Q6.a(c1403lG, c1403lG);
        while (a.hasNext()) {
            ((AbstractC1678pZ) a.next()).onBackgroundColorChanged();
        }
    }

    @Override // WV.AbstractC1678pZ
    public final void onVisibilityChanged(int i) {
        C1403lG c1403lG = this.c;
        C1339kG a = Q6.a(c1403lG, c1403lG);
        while (a.hasNext()) {
            ((AbstractC1678pZ) a.next()).onVisibilityChanged(i);
        }
    }

    @Override // WV.AbstractC1678pZ
    public final void onWebContentsFocused() {
        C1403lG c1403lG = this.c;
        C1339kG a = Q6.a(c1403lG, c1403lG);
        while (a.hasNext()) {
            ((AbstractC1678pZ) a.next()).onWebContentsFocused();
        }
    }

    @Override // WV.AbstractC1678pZ
    public final void onWebContentsLostFocus() {
        C1403lG c1403lG = this.c;
        C1339kG a = Q6.a(c1403lG, c1403lG);
        while (a.hasNext()) {
            ((AbstractC1678pZ) a.next()).onWebContentsLostFocus();
        }
    }

    @Override // WV.AbstractC1678pZ
    public final void primaryMainDocumentElementAvailable() {
        C1403lG c1403lG = this.c;
        C1339kG a = Q6.a(c1403lG, c1403lG);
        while (a.hasNext()) {
            ((AbstractC1678pZ) a.next()).primaryMainDocumentElementAvailable();
        }
    }

    @Override // WV.AbstractC1678pZ
    public final void primaryMainFrameRenderProcessGone(int i) {
        C1403lG c1403lG = this.c;
        C1339kG a = Q6.a(c1403lG, c1403lG);
        while (a.hasNext()) {
            ((AbstractC1678pZ) a.next()).primaryMainFrameRenderProcessGone(i);
        }
    }

    public final void renderFrameCreated(int i, int i2) {
        e(new C0095Dr(i, i2));
    }

    public final void renderFrameDeleted(int i, int i2) {
        f(new C0095Dr(i, i2));
    }

    @Override // WV.AbstractC1678pZ
    public final void safeAreaConstraintChanged(boolean z) {
        C1403lG c1403lG = this.c;
        C1339kG a = Q6.a(c1403lG, c1403lG);
        while (a.hasNext()) {
            ((AbstractC1678pZ) a.next()).safeAreaConstraintChanged(z);
        }
    }

    @Override // WV.AbstractC1678pZ
    public final void titleWasSet(String str) {
        C1403lG c1403lG = this.c;
        C1339kG a = Q6.a(c1403lG, c1403lG);
        while (a.hasNext()) {
            ((AbstractC1678pZ) a.next()).titleWasSet(str);
        }
    }

    @Override // WV.AbstractC1678pZ
    public final void viewportFitChanged(int i) {
        C1403lG c1403lG = this.c;
        C1339kG a = Q6.a(c1403lG, c1403lG);
        while (a.hasNext()) {
            ((AbstractC1678pZ) a.next()).viewportFitChanged(i);
        }
    }

    @Override // WV.AbstractC1678pZ
    public final void virtualKeyboardModeChanged(int i) {
        C1403lG c1403lG = this.c;
        C1339kG a = Q6.a(c1403lG, c1403lG);
        while (a.hasNext()) {
            ((AbstractC1678pZ) a.next()).virtualKeyboardModeChanged(i);
        }
    }

    @Override // WV.AbstractC1678pZ
    public final void webContentsDestroyed() {
        C1403lG c1403lG = this.c;
        C1339kG a = Q6.a(c1403lG, c1403lG);
        while (a.hasNext()) {
            AbstractC1678pZ abstractC1678pZ = (AbstractC1678pZ) a.next();
            abstractC1678pZ.webContentsDestroyed();
            abstractC1678pZ.c(null);
        }
        if (c1403lG.c != 0) {
            a.b();
            String str = "These observers were not removed: ";
            while (a.hasNext()) {
                str = AbstractC1960u.b(str, ((AbstractC1678pZ) a.next()).getClass().getName(), " ");
            }
        }
        c1403lG.clear();
        long j = this.b;
        if (j != 0) {
            N.VJO(114, j, this);
            this.b = 0L;
        }
    }
}
