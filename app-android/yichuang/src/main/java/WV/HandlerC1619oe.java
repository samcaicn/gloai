package WV;

import android.os.Handler;
import android.os.Message;
import android.util.Log;
import java.lang.ref.ReferenceQueue;
import org.chromium.base.TraceEvent;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.oe, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class HandlerC1619oe extends Handler {
    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        try {
            TraceEvent.a("CleanupReference.LazyHolder.handleMessage", null);
            C1747qe c1747qe = (C1747qe) message.obj;
            int i = message.what;
            if (i != 1) {
                if (i != 2) {
                    Log.e("cr_CleanupReference", "Bad message=" + i);
                } else {
                    ReferenceQueue referenceQueue = C1747qe.b;
                    c1747qe.getClass();
                    C1747qe.d.remove(c1747qe);
                    Runnable runnable = c1747qe.a;
                    c1747qe.a = null;
                    if (runnable != null) {
                        runnable.run();
                    }
                    c1747qe.clear();
                }
            } else {
                C1747qe.d.add(c1747qe);
            }
            synchronized (C1747qe.c) {
                while (true) {
                    C1747qe c1747qe2 = (C1747qe) C1747qe.b.poll();
                    if (c1747qe2 != null) {
                        C1747qe.d.remove(c1747qe2);
                        Runnable runnable2 = c1747qe2.a;
                        c1747qe2.a = null;
                        if (runnable2 != null) {
                            runnable2.run();
                        }
                        c1747qe2.clear();
                    } else {
                        C1747qe.c.notifyAll();
                    }
                }
            }
        } finally {
            TraceEvent.b("CleanupReference.LazyHolder.handleMessage");
        }
    }
}
