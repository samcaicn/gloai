package WV;

import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class DV implements Runnable {
    public final /* synthetic */ Toolbar a;

    public DV(Toolbar toolbar) {
        this.a = toolbar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0 c0;
        ActionMenuView actionMenuView = this.a.a;
        if (actionMenuView != null && (c0 = actionMenuView.r) != null) {
            c0.h();
        }
    }
}
