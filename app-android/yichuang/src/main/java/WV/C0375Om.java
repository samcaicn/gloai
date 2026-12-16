package WV;

import android.os.Bundle;
import android.view.contentcapture.ContentCaptureContext;
import android.view.contentcapture.ContentCaptureSession;
import org.chromium.components.content_capture.ContentCaptureFrame;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Om, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0375Om extends AbstractC0694aG {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // WV.AbstractC0694aG
    public final void m() {
        AbstractC0694aG.k("FaviconUpdateTask.updateFavicon");
        C1533nI i = i();
        if (i == null) {
            return;
        }
        C1019fI a = C1019fI.a();
        String str = ((ContentCaptureFrame) this.g.get(0)).f;
        a.getClass();
        Bundle bundle = new Bundle();
        if (str != null) {
            bundle.putCharSequence("favicon", str);
        }
        ContentCaptureSession contentCaptureSession = i.a;
        contentCaptureSession.setContentCaptureContext(new ContentCaptureContext.Builder(contentCaptureSession.getContentCaptureContext().getLocusId()).setExtras(bundle).build());
    }
}
