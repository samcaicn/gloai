package WV;

import android.os.Looper;
import android.os.Message;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashSet;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.qe, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1747qe extends WeakReference {
    public static final ReferenceQueue b = new ReferenceQueue();
    public static final Object c = new Object();
    public static final HashSet d;
    public Runnable a;

    static {
        Thread thread = new Thread("CleanupReference");
        thread.setDaemon(true);
        thread.start();
        d = new HashSet();
    }

    public C1747qe(Object obj, Runnable runnable) {
        super(obj, b);
        this.a = runnable;
        a(1);
    }

    public final void a(int i) {
        Message obtain = Message.obtain(AbstractC1683pe.a, i, this);
        if (Looper.myLooper() == obtain.getTarget().getLooper()) {
            obtain.getTarget().handleMessage(obtain);
            obtain.recycle();
        } else {
            obtain.sendToTarget();
        }
    }
}
