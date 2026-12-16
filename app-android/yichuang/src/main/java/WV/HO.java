package WV;

import java.util.HashMap;
import org.chromium.components.content_capture.ContentCaptureFrame;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class HO extends AbstractC0694aG {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // WV.AbstractC0694aG
    public final void m() {
        C1533nI c1533nI;
        AbstractC0694aG.k("SessionRemovedTask.removeSession");
        C1597oI c1597oI = this.h;
        HashMap a = c1597oI.a();
        C1053fq c1053fq = this.g;
        C1533nI c1533nI2 = (C1533nI) a.remove(Long.valueOf(((ContentCaptureFrame) c1053fq.get(0)).a));
        if (c1533nI2 != null) {
            C1019fI.a().getClass();
            c1533nI2.a.destroy();
            if (c1053fq.size() > 2) {
                c1533nI = (C1533nI) c1597oI.a().get(Long.valueOf(((ContentCaptureFrame) c1053fq.get(1)).a));
            } else {
                c1533nI = c1597oI.a;
            }
            if (c1533nI == null) {
                return;
            }
            C1019fI.a().getClass();
            c1533nI.a.notifyViewDisappeared(c1533nI2.b);
        }
    }
}
