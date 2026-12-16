package f.r.a.i;

import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: ThreadManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class c {
    public static a a;

    /* compiled from: ThreadManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class a {
        public int a;
        public long b;
        public int c;
        public ThreadPoolExecutor d;

        public a(int i, int i2, long j) {
            this.a = i;
            this.c = i2;
            this.b = j;
        }

        public void a(Runnable runnable) {
            ThreadPoolExecutor threadPoolExecutor = this.d;
            if (threadPoolExecutor == null || threadPoolExecutor.isShutdown()) {
                this.d = new ThreadPoolExecutor(this.a, this.c, this.b, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), Executors.defaultThreadFactory());
            }
            this.d.execute(runnable);
        }
    }

    public static a a() {
        synchronized (a.class) {
            if (a == null) {
                a = new a(3, 6, 1000L);
            }
        }
        return a;
    }
}
