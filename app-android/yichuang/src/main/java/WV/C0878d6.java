package WV;

import android.app.ActivityManager;
import org.chromium.base.task.PostTask;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.d6, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0878d6 implements A7 {
    @Override // WV.A7
    public final void a() {
        C2294zC c2294zC = C2294zC.g;
        if (!c2294zC.d) {
            return;
        }
        c2294zC.d = false;
    }

    @Override // WV.A7
    public final void b() {
        Integer num;
        C2294zC c2294zC = C2294zC.g;
        boolean b = C0686a8.b.b("PostGetMyMemoryStateToBackground");
        c2294zC.e = b;
        if (!c2294zC.d) {
            c2294zC.d = true;
            if (!c2294zC.c) {
                if (b) {
                    PostTask.c(1, new RunnableC2102wC(1, c2294zC));
                    return;
                }
                try {
                    ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
                    ActivityManager.getMyMemoryState(runningAppProcessInfo);
                    num = C2294zC.a(runningAppProcessInfo.lastTrimLevel);
                } catch (Exception unused) {
                    num = null;
                }
                if (num != null) {
                    c2294zC.b(num.intValue());
                }
            }
        }
    }
}
