package WV;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import org.chromium.content_public.browser.NavigationController;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class I9 extends Handler {
    public final /* synthetic */ L9 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I9(L9 l9, Looper looper) {
        super(looper);
        this.a = l9;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        NavigationController navigationController = this.a.a.m;
        if (navigationController == null) {
            return;
        }
        int i = message.what;
        if (i != 1) {
            if (i == 2) {
                navigationController.c();
                return;
            }
            throw new IllegalStateException(AbstractC0657Zi.a(message.what, "WebContentsDelegateAdapter: unhandled message "));
        }
        navigationController.e();
    }
}
