package WV;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.Comparator;
import java.util.PriorityQueue;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class AV {
    public static AV e;
    public final PriorityQueue a = new PriorityQueue((Comparator) new Object());
    public final Handler b = new Handler(Looper.getMainLooper());
    public final InterfaceC2057vV c;
    public C1865sV d;

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.Comparator] */
    public AV() {
        if (Build.VERSION.SDK_INT < 30) {
            this.c = new C2121wV(new RunnableC1993uV(this, 0));
        } else {
            this.c = new C2313zV(new RunnableC1993uV(this, 0));
        }
    }
}
