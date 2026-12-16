package WV;

import android.os.Handler;
import android.view.View;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class XU implements Runnable {
    public final /* synthetic */ YU a;

    public XU(YU yu) {
        this.a = yu;
    }

    @Override // java.lang.Runnable
    public final void run() {
        YU yu = this.a;
        C0838cV c0838cV = yu.b;
        C0709aV c0709aV = c0838cV.d;
        View view = yu.a;
        Handler handler = view.getHandler();
        if (handler == null) {
            return;
        }
        handler.post(new ZU(c0838cV, view, c0709aV, 1));
    }
}
