package WV;

import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import org.chromium.components.content_capture.ContentCaptureData;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Tg, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0499Tg extends QI {
    @Override // WV.QI
    public final AutofillId n(C1533nI c1533nI, ContentCaptureData contentCaptureData) {
        C1019fI a = C1019fI.a();
        C1533nI c1533nI2 = this.h.a;
        long j = contentCaptureData.a;
        a.getClass();
        ContentCaptureSession contentCaptureSession = c1533nI.a;
        AutofillId newAutofillId = contentCaptureSession.newAutofillId(c1533nI2.b, j);
        C1019fI.a().getClass();
        contentCaptureSession.notifyViewTextChanged(newAutofillId, contentCaptureData.d);
        return newAutofillId;
    }
}
