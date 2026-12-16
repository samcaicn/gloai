package WV;

import android.os.Message;
import android.util.Log;
import org.chromium.android_webview.AwSettings;
import org.chromium.base.ThreadUtils;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.i9, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1205i9 {
    public HandlerC1140h9 a;
    public boolean b;
    public final /* synthetic */ AwSettings c;

    public C1205i9(AwSettings awSettings) {
        this.c = awSettings;
    }

    public final void a(Runnable runnable) {
        if (this.a != null) {
            if (ThreadUtils.f()) {
                runnable.run();
                return;
            }
            this.b = true;
            this.a.sendMessage(Message.obtain(null, 0, runnable));
            while (this.b) {
                try {
                    this.c.j.wait();
                } catch (InterruptedException e) {
                    Log.e("cr_AwSettings", "Interrupted waiting a Runnable to complete", e);
                    this.b = false;
                    return;
                }
            }
        }
    }

    public final void b() {
        a(new RunnableC0881d9(this.c, 11));
    }
}
