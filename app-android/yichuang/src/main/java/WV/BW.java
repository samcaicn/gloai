package WV;

import org.chromium.base.ThreadUtils;
import org.chromium.base.task.TaskRunnerImpl;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class BW extends TaskRunnerImpl implements InterfaceC1025fO {
    @Override // org.chromium.base.task.TaskRunnerImpl
    public final boolean g(Runnable runnable, long j) {
        ThreadUtils.b().postDelayed(runnable, j);
        return true;
    }

    @Override // org.chromium.base.task.TaskRunnerImpl
    public final void h() {
        ThreadUtils.b().post(this.e);
    }
}
