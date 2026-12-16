package WV;

import android.view.autofill.AutofillId;
import java.util.ArrayList;
import org.chromium.components.content_capture.ContentCaptureData;
import org.chromium.components.content_capture.ContentCaptureFrame;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class QI extends AbstractC0694aG {
    public final ContentCaptureFrame j;

    public QI(C1053fq c1053fq, ContentCaptureFrame contentCaptureFrame, C1597oI c1597oI) {
        super(c1053fq, c1597oI);
        this.j = contentCaptureFrame;
    }

    @Override // WV.AbstractC0694aG
    public final void m() {
        ContentCaptureFrame contentCaptureFrame;
        C1533nI j;
        AbstractC0694aG.k("ProcessContentTaskBase.processContent");
        C1533nI i = i();
        if (i != null && (contentCaptureFrame = this.j) != null && contentCaptureFrame.d != null && (j = j(i, contentCaptureFrame)) != null) {
            ArrayList arrayList = contentCaptureFrame.c;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                if (!o(j, (ContentCaptureData) ((AbstractC0292Lg) obj))) {
                    return;
                }
            }
        }
    }

    public abstract AutofillId n(C1533nI c1533nI, ContentCaptureData contentCaptureData);

    public final boolean o(C1533nI c1533nI, ContentCaptureData contentCaptureData) {
        boolean z;
        if (contentCaptureData != null) {
            ArrayList arrayList = contentCaptureData.c;
            if (arrayList != null && !arrayList.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                AutofillId n = n(c1533nI, contentCaptureData);
                if (n != null) {
                    C1533nI c1533nI2 = new C1533nI(c1533nI.a, n);
                    ArrayList arrayList2 = contentCaptureData.c;
                    int size = arrayList2.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList2.get(i);
                        i++;
                        if (!o(c1533nI2, (ContentCaptureData) ((AbstractC0292Lg) obj))) {
                        }
                    }
                    return true;
                }
            } else if (n(c1533nI, contentCaptureData) != null) {
                return true;
            }
        }
        return false;
    }
}
