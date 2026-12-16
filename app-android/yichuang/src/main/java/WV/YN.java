package WV;

import android.view.ViewConfiguration;
import org.chromium.content.browser.selection.SelectionPopupControllerImpl;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class YN implements Runnable {
    public final /* synthetic */ SelectionPopupControllerImpl a;

    public YN(SelectionPopupControllerImpl selectionPopupControllerImpl) {
        this.a = selectionPopupControllerImpl;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = SelectionPopupControllerImpl.O;
        SelectionPopupControllerImpl selectionPopupControllerImpl = this.a;
        selectionPopupControllerImpl.getClass();
        long defaultActionModeHideDuration = ViewConfiguration.getDefaultActionModeHideDuration();
        selectionPopupControllerImpl.b.postDelayed(selectionPopupControllerImpl.k, defaultActionModeHideDuration - 1);
        if (selectionPopupControllerImpl.v()) {
            selectionPopupControllerImpl.m.hide(defaultActionModeHideDuration);
        }
    }
}
