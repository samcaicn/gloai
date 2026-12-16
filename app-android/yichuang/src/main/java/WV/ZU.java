package WV;

import android.os.Handler;
import android.util.Log;
import android.view.View;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class ZU implements Runnable {
    public final /* synthetic */ View a;
    public final /* synthetic */ C0709aV b;
    public final /* synthetic */ int c;
    public final /* synthetic */ C0838cV d;

    public ZU(C0838cV c0838cV, View view, C0709aV c0709aV, int i) {
        this.a = view;
        this.b = c0709aV;
        this.c = i;
        this.d = c0838cV;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0838cV c0838cV = this.d;
        if (!c0838cV.a.b(c0838cV.b)) {
            C0709aV c0709aV = this.b;
            int i = this.c;
            if (i > 0) {
                int i2 = i - 1;
                View view = this.a;
                Handler handler = view.getHandler();
                if (handler != null) {
                    handler.post(new ZU(c0838cV, view, c0709aV, i2));
                    return;
                }
                return;
            }
            c0709aV.getClass();
            AbstractC2083vv.a();
            if (c0709aV.a) {
                return;
            }
            Log.w("cr_Ime", "onRegisterProxyViewFailure");
        }
    }
}
