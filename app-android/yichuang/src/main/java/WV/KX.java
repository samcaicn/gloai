package WV;

import android.os.Handler;
import android.os.HandlerThread;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class KX {
    public final Handler a;
    public EX b;
    public boolean c;
    public final HX d = new HX(this);

    public KX() {
        HandlerThread handlerThread = new HandlerThread("seed_holder");
        handlerThread.start();
        this.a = new Handler(handlerThread.getLooper());
    }
}
