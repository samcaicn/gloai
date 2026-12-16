package WV;

import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.chromium.base.ThreadUtils;
import org.chromium.base.task.PostTask;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class WZ {
    public final ConcurrentLinkedQueue a = new ConcurrentLinkedQueue();
    public volatile boolean b;

    public final void a(Runnable runnable) {
        this.a.add(runnable);
        if (this.b) {
            PostTask.d(7, new Runnable() { // from class: WV.VZ
                @Override // java.lang.Runnable
                public final void run() {
                    WZ.this.b();
                }
            });
        }
    }

    public final void b() {
        ConcurrentLinkedQueue concurrentLinkedQueue = this.a;
        if (concurrentLinkedQueue != null && !concurrentLinkedQueue.isEmpty()) {
            for (Runnable runnable = (Runnable) concurrentLinkedQueue.poll(); runnable != null; runnable = (Runnable) concurrentLinkedQueue.poll()) {
                runnable.run();
            }
        }
    }

    public final Object c(FutureTask futureTask) {
        if (this.b) {
            if (!ThreadUtils.f()) {
                a(futureTask);
                try {
                    return futureTask.get(4L, TimeUnit.SECONDS);
                } catch (TimeoutException e) {
                    throw new RuntimeException("Probable deadlock detected due to WebView API being called on incorrect thread while the UI thread is blocked.", e);
                } catch (Exception e2) {
                    throw new RuntimeException(e2);
                }
            }
            throw new IllegalStateException("This method should only be called off the UI thread");
        }
        throw new RuntimeException("Must be started before we block!");
    }

    public final Object d(Callable callable) {
        return c(new FutureTask(callable));
    }
}
