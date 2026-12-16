package WV;

import android.os.Handler;
import android.os.Message;
import android.view.View;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.qN, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1730qN implements Handler.Callback {
    public final View a;
    public final /* synthetic */ C1793rN b;

    public C1730qN(C1793rN c1793rN, View view) {
        this.b = c1793rN;
        this.a = view;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            this.b.b = false;
            this.a.sendAccessibilityEvent(4096);
            return true;
        }
        throw new IllegalStateException(AbstractC0657Zi.a(message.what, "AccessibilityInjector: unhandled message: "));
    }
}
