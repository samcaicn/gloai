package WV;

import org.chromium.content.browser.selection.SelectionPopupControllerImpl;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.aO, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0702aO {
    public final /* synthetic */ SelectionPopupControllerImpl a;

    public C0702aO(SelectionPopupControllerImpl selectionPopupControllerImpl) {
        this.a = selectionPopupControllerImpl;
    }

    public final void a(PN pn) {
        int i;
        SelectionPopupControllerImpl selectionPopupControllerImpl = this.a;
        if (!selectionPopupControllerImpl.B) {
            selectionPopupControllerImpl.I = null;
            return;
        }
        int i2 = pn.a;
        if (i2 <= 0 && (i = pn.b) >= 0) {
            selectionPopupControllerImpl.I = pn;
            if (i2 == 0 && i == 0) {
                PP pp = selectionPopupControllerImpl.G;
                if (pp != null) {
                    pp.d(selectionPopupControllerImpl.y, selectionPopupControllerImpl.z, pn);
                }
                selectionPopupControllerImpl.C();
                return;
            }
            J.N.VIIJZ(0, i2, i, selectionPopupControllerImpl.e.b, true);
            return;
        }
        selectionPopupControllerImpl.I = null;
        selectionPopupControllerImpl.C();
    }
}
