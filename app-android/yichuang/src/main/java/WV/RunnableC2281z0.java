package WV;

import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import java.util.Iterator;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.z0, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class RunnableC2281z0 implements Runnable {
    public final C2153x0 a;
    public final /* synthetic */ C0 b;

    public RunnableC2281z0(C0 c0, C2153x0 c2153x0) {
        this.b = c0;
        this.a = c2153x0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        G0 g0;
        CV cv;
        C2153x0 c2153x0;
        C0 c0 = this.b;
        CC cc = c0.c;
        if (cc != null && (g0 = cc.e) != null && (cv = g0.a.s) != null) {
            Toolbar toolbar = cv.a;
            C0 c02 = toolbar.a.r;
            if (c02 == null || (c2153x0 = c02.p) == null || !c2153x0.b()) {
                Iterator it = toolbar.G.b.iterator();
                while (it.hasNext()) {
                    ((C0041Bp) it.next()).a.s();
                }
            }
        }
        ActionMenuView actionMenuView = c0.g;
        if (actionMenuView != null && actionMenuView.getWindowToken() != null) {
            C2153x0 c2153x02 = this.a;
            if (!c2153x02.b()) {
                if (c2153x02.e != null) {
                    c2153x02.d(0, 0, false, false);
                }
            }
            c0.p = c2153x02;
        }
        c0.r = null;
    }
}
