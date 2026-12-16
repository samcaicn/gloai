package WV;

import java.util.concurrent.locks.AbstractOwnableSynchronizer;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.ex, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class RunnableC0995ex extends AbstractOwnableSynchronizer implements Runnable {
    public final AbstractRunnableC1125gx a;

    public RunnableC0995ex(AbstractRunnableC1125gx abstractRunnableC1125gx) {
        this.a = abstractRunnableC1125gx;
    }

    public static void a(RunnableC0995ex runnableC0995ex, Thread thread) {
        runnableC0995ex.setExclusiveOwnerThread(thread);
    }

    public final String toString() {
        return this.a.toString();
    }

    @Override // java.lang.Runnable
    public final void run() {
    }
}
