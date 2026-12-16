package WV;

import android.os.Message;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Ra, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class HandlerC0441Ra extends HandlerC0710aW {
    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i = message.what;
        if (i != 1) {
            if (i != 2) {
                Log.wtf("BasePendingResult", AbstractC0657Zi.a(i, "Don't know how to handle message: "), new Exception());
                return;
            } else {
                ((BasePendingResult) message.obj).b(Status.g);
                return;
            }
        }
        Pair pair = (Pair) message.obj;
        if (pair.first == null) {
            try {
                throw null;
            } catch (RuntimeException e) {
                C0415Qa c0415Qa = BasePendingResult.h;
                throw e;
            }
        }
        throw new ClassCastException();
    }
}
