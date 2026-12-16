package WV;

import android.os.Looper;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class RV implements Runnable {
    /* JADX WARN: Type inference failed for: r1v5, types: [WV.SV, java.lang.Object] */
    @Override // java.lang.Runnable
    public final void run() {
        boolean Z = J.N.Z(5);
        SV sv = SV.b;
        if (sv == null && Z) {
            SV.b = new Object();
            Looper.myQueue().addIdleHandler(SV.b);
        } else if (sv != null && !Z) {
            Looper.myQueue().removeIdleHandler(SV.b);
            SV.b = null;
        }
    }
}
