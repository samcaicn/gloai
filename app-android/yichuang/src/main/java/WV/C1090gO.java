package WV;

import java.util.concurrent.atomic.AtomicInteger;
import org.chromium.base.task.TaskRunnerImpl;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.gO, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1090gO extends TaskRunnerImpl implements InterfaceC1025fO {
    public AtomicInteger p;
    public volatile boolean q;

    @Override // org.chromium.base.task.TaskRunnerImpl
    public final void b() {
        this.q = true;
        if (this.p.getAndIncrement() == 0) {
            super.b();
        }
    }

    @Override // org.chromium.base.task.TaskRunnerImpl
    public final void f() {
        super.f();
        if (this.p.decrementAndGet() > 0) {
            if (!this.q) {
                super.h();
            } else {
                super.b();
            }
        }
    }

    @Override // org.chromium.base.task.TaskRunnerImpl
    public final void h() {
        if (this.p.getAndIncrement() == 0) {
            super.h();
        }
    }
}
