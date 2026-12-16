package WV;

import com.google.android.play.core.integrity.StandardIntegrityException;
import com.google.android.play.core.serviceconnection.ServiceUnavailableException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class WQ extends AbstractRunnableC2240yM {
    public final /* synthetic */ XQ b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WQ(XQ xq, C2183xT c2183xT) {
        super(c2183xT);
        this.b = xq;
    }

    @Override // WV.AbstractRunnableC2240yM
    public final void a(Exception exc) {
        if (!(exc instanceof ServiceUnavailableException)) {
            super.a(exc);
        } else if (XQ.d(this.b)) {
            super.a(new StandardIntegrityException(-2, exc));
        } else {
            super.a(new StandardIntegrityException(-9, exc));
        }
    }
}
