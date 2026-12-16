package ab.yu.yu.P;

import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
public enum b {
    instance;

    private final ThreadPoolExecutor c = new ThreadPoolExecutor(0, 25, 30, TimeUnit.SECONDS, new SynchronousQueue(), new a("roo_pool"));

    b() {
    }

    public Future<?> a(Runnable runnable) {
        try {
            return this.c.submit(runnable);
        } catch (RejectedExecutionException e) {
            ThreadPoolExecutor threadPoolExecutor = this.c;
            threadPoolExecutor.setMaximumPoolSize(threadPoolExecutor.getMaximumPoolSize() * 2);
            return this.c.submit(runnable);
        } catch (Exception e2) {
            ab.yu.yu.ab.a.d("ThreadManager", e2.toString());
            return null;
        }
    }
}
