package WV;

import android.os.Handler;
import android.os.Looper;
import org.chromium.base.Callback;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class Q7 implements Callback {
    public final C1425lc a;
    public final Handler b;

    public Q7(C1425lc c1425lc) {
        if (c1425lc != null) {
            if (Looper.myLooper() != null) {
                this.a = c1425lc;
                this.b = new Handler();
                return;
            }
            throw new IllegalStateException("new CookieCallback should be called on a thread with a running Looper.");
        }
    }

    @Override // org.chromium.base.Callback
    /* renamed from: onResult */
    public final void a(Object obj) {
        Boolean bool = (Boolean) obj;
        Handler handler = this.b;
        if (handler == null) {
            return;
        }
        C1425lc c1425lc = this.a;
        c1425lc.getClass();
        handler.post(new RunnableC1361kc(c1425lc, bool));
    }
}
