package glide.a_.c_;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class e2 {

    /* renamed from: b, reason: collision with root package name */
    public static e2 f75203b;

    /* renamed from: a, reason: collision with root package name */
    public final ExecutorService f75204a = new ThreadPoolExecutor(10, 10, 60, TimeUnit.SECONDS, new LinkedBlockingQueue());

    public static e2 a() {
        if (f75203b == null) {
            f75203b = new e2();
        }
        return f75203b;
    }

    public final void b(Runnable runnable) {
        this.f75204a.submit(runnable);
    }
}
