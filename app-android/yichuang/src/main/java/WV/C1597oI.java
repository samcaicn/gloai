package WV;

import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import java.util.HashMap;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.oI, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1597oI {
    public final C1533nI a;
    public HashMap b;

    public C1597oI(ContentCaptureSession contentCaptureSession, AutofillId autofillId) {
        this.a = new C1533nI(contentCaptureSession, autofillId);
    }

    public final HashMap a() {
        if (this.b == null) {
            this.b = new HashMap();
        }
        return this.b;
    }
}
