package f.h.a.a.a.f;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: ThreadPlus.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class c implements Runnable {
    public static ExecutorService a = a.a();
    public static ExecutorService b = a.a();

    static {
        new AtomicInteger();
    }

    public static void a(Runnable runnable) {
        if (runnable != null) {
            a.submit(runnable);
        }
    }
}
