package WV;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import org.chromium.base.task.PostTask;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.rO, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class ExecutorC1794rO implements Executor {
    public final ArrayDeque a = new ArrayDeque();
    public Runnable b;

    public final synchronized void a() {
        Runnable runnable = (Runnable) this.a.poll();
        this.b = runnable;
        if (runnable != null) {
            ExecutorC1263j4 executorC1263j4 = AbstractC1455m4.e;
            PostTask.c(1, runnable);
        }
    }

    @Override // java.util.concurrent.Executor
    public final synchronized void execute(final Runnable runnable) {
        this.a.offer(new Runnable() { // from class: WV.qO
            @Override // java.lang.Runnable
            public final void run() {
                Runnable runnable2 = runnable;
                ExecutorC1794rO executorC1794rO = ExecutorC1794rO.this;
                executorC1794rO.getClass();
                try {
                    runnable2.run();
                } finally {
                    executorC1794rO.a();
                }
            }
        });
        if (this.b == null) {
            a();
        }
    }
}
