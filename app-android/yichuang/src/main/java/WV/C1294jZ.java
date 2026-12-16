package WV;

import android.os.SystemClock;
import org.chromium.content.browser.accessibility.WebContentsAccessibilityImpl;
import org.chromium.content.browser.webcontents.WebContentsImpl;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.jZ, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1294jZ extends AbstractC1678pZ {
    public final /* synthetic */ WebContentsAccessibilityImpl b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1294jZ(WebContentsAccessibilityImpl webContentsAccessibilityImpl, WebContentsImpl webContentsImpl) {
        super(webContentsImpl);
        this.b = webContentsAccessibilityImpl;
    }

    @Override // WV.AbstractC1678pZ
    public final void onVisibilityChanged(int i) {
        WebContentsAccessibilityImpl webContentsAccessibilityImpl = this.b;
        if (i == 2) {
            N n = webContentsAccessibilityImpl.A;
            n.getClass();
            n.f = SystemClock.elapsedRealtime();
            webContentsAccessibilityImpl.v();
            if (webContentsAccessibilityImpl.p()) {
                boolean z = webContentsAccessibilityImpl.f11J;
                N n2 = webContentsAccessibilityImpl.A;
                if (z) {
                    n2.getClass();
                    n2.h = SystemClock.elapsedRealtime();
                    return;
                } else {
                    n2.getClass();
                    n2.g = SystemClock.elapsedRealtime();
                    return;
                }
            }
            return;
        }
        webContentsAccessibilityImpl.A.c();
        if (webContentsAccessibilityImpl.p()) {
            N n3 = webContentsAccessibilityImpl.A;
            n3.b();
            if (webContentsAccessibilityImpl.f11J) {
                n3.i = (SystemClock.elapsedRealtime() - n3.h) + n3.i;
            }
            webContentsAccessibilityImpl.I.a();
        }
    }
}
