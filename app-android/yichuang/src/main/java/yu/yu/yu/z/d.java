package yu.yu.yu.z;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
public class d implements Runnable {
    public final yu.yu.yu.Vb.b a;
    public final int b;

    public d(yu.yu.yu.Vb.b bVar, int i) {
        this.a = bVar;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        int a = yu.yu.yu.ab.a.a(this.b);
        yu.yu.yu.ab.d.a("timer run-delay[%d]min", Integer.valueOf(a));
        ScheduledExecutorService newSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
        newSingleThreadScheduledExecutor.schedule(new c(this), a, TimeUnit.MINUTES);
        newSingleThreadScheduledExecutor.shutdown();
    }
}
