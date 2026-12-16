package WV;

import android.os.Message;
import android.util.Log;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.ne, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1555ne extends Thread {
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        while (true) {
            try {
                C1747qe c1747qe = (C1747qe) C1747qe.b.remove();
                Object obj = C1747qe.c;
                synchronized (obj) {
                    Message.obtain(AbstractC1683pe.a, 2, c1747qe).sendToTarget();
                    obj.wait(500L);
                }
            } catch (Exception e) {
                Log.e("cr_CleanupReference", "Queue remove exception:", e);
            }
        }
    }
}
