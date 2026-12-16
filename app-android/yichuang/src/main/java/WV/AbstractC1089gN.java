package WV;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.gN, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC1089gN extends AbstractC0634Yl {
    public ExecutorC0085Dh b;

    @Override // WV.AbstractC2197xh
    public final void c(InterfaceC2005uh interfaceC2005uh, Runnable runnable) {
        ExecutorC0085Dh executorC0085Dh = this.b;
        AtomicLongFieldUpdater atomicLongFieldUpdater = ExecutorC0085Dh.h;
        executorC0085Dh.b(runnable, NT.g);
    }
}
