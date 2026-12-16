package WV;

import android.os.Handler;
import android.os.Message;
import android.util.Pair;
import org.chromium.content_public.browser.MessagePayload;
import org.chromium.content_public.browser.MessagePort;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class H3 extends Handler {
    public final InterfaceC0756bD a;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public H3(WV.InterfaceC0756bD r1, android.os.Handler r2) {
        /*
            r0 = this;
            if (r2 != 0) goto L7
            android.os.Looper r2 = android.os.Looper.getMainLooper()
            goto Lb
        L7:
            android.os.Looper r2 = r2.getLooper()
        Lb:
            r0.<init>(r2)
            r0.a = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.H3.<init>(WV.bD, android.os.Handler):void");
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (message.what == 1) {
            Pair pair = (Pair) message.obj;
            this.a.a((MessagePayload) pair.first, (MessagePort[]) pair.second);
            return;
        }
        throw new IllegalStateException("undefined message");
    }
}
