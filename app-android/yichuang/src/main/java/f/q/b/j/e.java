package f.q.b.j;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: TestThreadPoolExecutor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class e {
    public static e b;
    public final ExecutorService a = new ThreadPoolExecutor(10, 10, 60, TimeUnit.SECONDS, new LinkedBlockingQueue());

    public static e a() {
        if (b == null) {
            b = new e();
        }
        return b;
    }

    public void b(Runnable runnable) {
        this.a.submit(runnable);
    }
}
