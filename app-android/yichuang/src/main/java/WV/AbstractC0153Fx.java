package WV;

import android.os.Handler;
import android.os.HandlerThread;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Fx, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC0153Fx {
    public static final Handler a;

    static {
        HandlerThread handlerThread = new HandlerThread("Jank-Tracker");
        handlerThread.start();
        a = new Handler(handlerThread.getLooper());
    }
}
