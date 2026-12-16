package WV;

import android.os.Handler;
import android.os.Looper;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class TW {
    public final C1496mj a;
    public Handler b;
    public HashMap c;

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, WV.mj] */
    public TW() {
        Looper myLooper = Looper.myLooper();
        if (myLooper != null) {
            Handler handler = new Handler(myLooper);
            this.a = new Object();
            this.c = new HashMap();
            this.b = handler;
            return;
        }
        throw new IllegalStateException();
    }

    public final RW a(UW uw) {
        this.a.getClass();
        WeakReference weakReference = (WeakReference) this.c.get(uw);
        if (weakReference == null) {
            return null;
        }
        RW rw = (RW) weakReference.get();
        if (rw == null) {
            uw.a(this);
            return null;
        }
        return (RW) uw.a.cast(rw);
    }
}
