package WV;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.h9, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class HandlerC1140h9 extends Handler {
    public final /* synthetic */ C1205i9 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC1140h9(C1205i9 c1205i9, Looper looper) {
        super(looper);
        this.a = c1205i9;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (message.what != 0) {
            return;
        }
        synchronized (this.a.c.j) {
            try {
                if (this.a.c.x0 != 0) {
                    ((Runnable) message.obj).run();
                }
                C1205i9 c1205i9 = this.a;
                c1205i9.b = false;
                c1205i9.c.j.notifyAll();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
