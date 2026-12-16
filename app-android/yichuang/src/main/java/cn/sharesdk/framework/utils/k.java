package cn.sharesdk.framework.utils;

import android.text.TextUtils;
import cn.sharesdk.onekeyshare.BuildConfig;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: ThreadPoolManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class k {
    public static ThreadPoolExecutor a;
    private static ScheduledExecutorService b = Executors.newSingleThreadScheduledExecutor();

    /* compiled from: ThreadPoolManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static abstract class a implements Runnable {
        public abstract void a();

        public void a(Throwable th) {
        }

        public String b() {
            return BuildConfig.FLAVOR;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                if (!TextUtils.isEmpty(b())) {
                    Thread.currentThread().setName(b());
                }
                a();
            } catch (Throwable th) {
                try {
                    a(th);
                } catch (Throwable unused) {
                }
                SSDKLog.b().d(th);
            }
        }
    }

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(3, 3, 3L, TimeUnit.MINUTES, new LinkedBlockingQueue());
        a = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(true);
    }

    public static void a(Runnable runnable) {
        try {
            a.execute(runnable);
        } catch (Throwable th) {
            SSDKLog.b().d(th);
        }
    }

    public static <T extends a> void a(T t) {
        try {
            b.execute(t);
        } catch (Throwable th) {
            SSDKLog.b().d(th);
        }
    }
}
