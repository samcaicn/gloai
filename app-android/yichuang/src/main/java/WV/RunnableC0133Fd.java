package WV;

import android.content.Context;
import android.os.Bundle;
import org.chromium.content.browser.ChildProcessLauncherHelperImpl;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Fd, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class RunnableC0133Fd implements Runnable {
    public final /* synthetic */ Context a;

    public RunnableC0133Fd(Context context) {
        this.a = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1796rQ c1796rQ = ChildProcessLauncherHelperImpl.l;
        if (c1796rQ != null && c1796rQ.b != null && c1796rQ.d == null) {
            return;
        }
        Bundle bundle = new Bundle();
        ChildProcessLauncherHelperImpl.b(bundle);
        Context context = this.a;
        ChildProcessLauncherHelperImpl.l = new C1796rQ(context, ChildProcessLauncherHelperImpl.a(context, true), bundle);
    }
}
