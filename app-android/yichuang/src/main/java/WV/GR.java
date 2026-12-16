package WV;

import android.database.ContentObserver;
import android.os.Handler;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class GR extends ContentObserver {
    public final /* synthetic */ HR a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GR(HR hr, Handler handler) {
        super(handler);
        this.a = hr;
    }

    @Override // android.database.ContentObserver
    public final boolean deliverSelfNotifications() {
        return true;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        HR hr = this.a;
        hr.a();
        C1403lG c1403lG = hr.d;
        C1339kG a = Q6.a(c1403lG, c1403lG);
        while (a.hasNext()) {
            DR dr = (DR) a.next();
            dr.d = dr.a();
            dr.c();
        }
    }
}
