package WV;

import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import org.chromium.components.content_capture.ContentCaptureFrame;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.pV, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1674pV extends AbstractC0694aG {
    public ContentCaptureFrame j;

    @Override // WV.AbstractC0694aG
    public final void m() {
        AbstractC0694aG.k("TitleUpdateTask.updateTitle");
        C1533nI i = i();
        C1019fI a = C1019fI.a();
        ContentCaptureSession contentCaptureSession = i.a;
        C1533nI c1533nI = this.h.a;
        ContentCaptureFrame contentCaptureFrame = this.j;
        long j = contentCaptureFrame.a;
        a.getClass();
        AutofillId newAutofillId = contentCaptureSession.newAutofillId(c1533nI.b, j);
        C1019fI.a().getClass();
        i.a.notifyViewTextChanged(newAutofillId, contentCaptureFrame.e);
    }
}
