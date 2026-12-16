package WV;

import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Hs, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC0200Hs {
    private static volatile Choreographer choreographer;

    static {
        Object c2303zL;
        try {
            c2303zL = new C0174Gs(a(Looper.getMainLooper()), false);
        } catch (Throwable th) {
            c2303zL = new C2303zL(th);
        }
        if (c2303zL instanceof C2303zL) {
            c2303zL = null;
        }
    }

    public static final Handler a(Looper looper) {
        return (Handler) Handler.class.getDeclaredMethod("createAsync", Looper.class).invoke(null, looper);
    }
}
