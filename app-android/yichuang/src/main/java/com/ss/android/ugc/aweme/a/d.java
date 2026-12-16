package com.ss.android.ugc.aweme.a;

import android.os.Process;
import android.os.SystemClock;
import android.util.Log;
import com.ss.android.ugc.aweme.a.i;
import com.ss.android.ugc.bytex.pthread.base.proxy.PThreadScheduledThreadPoolExecutor;
import com.ss.android.ugc.dex.maindexslimming.annotation.MainDexIgnore;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: NewInstanceFactory.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
class d implements i.a {
    private static final int a;
    private static AtomicInteger b;
    private static final int c;

    /* renamed from: d, reason: collision with root package name */
    private static final int f192d;

    /* renamed from: e, reason: collision with root package name */
    private static final int f193e;

    /* renamed from: f, reason: collision with root package name */
    private static final int f194f;

    /* renamed from: g, reason: collision with root package name */
    private static ExecutorService f195g;
    private static ExecutorService h;
    private static long i;
    private static long j;
    private static final long k;
    private static RejectedExecutionHandler l;
    private static RejectedExecutionHandler m;

    static {
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        a = availableProcessors;
        b = new AtomicInteger(0);
        int i2 = availableProcessors + 1;
        c = i2;
        int max = Math.max(2, Math.min(availableProcessors - 1, 6)) * 2;
        f192d = max;
        int max2 = Math.max(2, Math.min(availableProcessors - 1, 4));
        f193e = max2;
        f194f = (max2 * 2) + 1;
        f195g = a(max, k.IO, "tp-reject");
        h = a(i2, k.DEFAULT, "tp-default-reject");
        k = TimeUnit.SECONDS.toMillis(3L);
        l = new RejectedExecutionHandler() { // from class: com.ss.android.ugc.aweme.a.d.1
            @Override // java.util.concurrent.RejectedExecutionHandler
            public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
                Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
                Log.d("ThreadPool-NewInstanceFactory", String.format("sIORejectHandler: runnable=%s, executor=%s", runnable2, threadPoolExecutor));
                d.f195g.execute(runnable2);
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (elapsedRealtime - d.i >= d.k) {
                    long unused = d.i = elapsedRealtime;
                    e.a().a(runnable2, threadPoolExecutor);
                } else {
                    long unused2 = d.i = elapsedRealtime;
                }
            }
        };
        m = new RejectedExecutionHandler() { // from class: com.ss.android.ugc.aweme.a.d.2
            @Override // java.util.concurrent.RejectedExecutionHandler
            public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
                Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
                Log.d("ThreadPool-NewInstanceFactory", String.format("sDefaultRejectHandler: runnable=%s, executor=%s", runnable2, threadPoolExecutor));
                d.h.execute(runnable2);
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (elapsedRealtime - d.j >= d.k || f.a().a()) {
                    long unused = d.j = elapsedRealtime;
                    e.a().a(runnable2, threadPoolExecutor);
                } else {
                    long unused2 = d.j = elapsedRealtime;
                }
            }
        };
    }

    /* compiled from: NewInstanceFactory.java */
    /* renamed from: com.ss.android.ugc.aweme.a.d$3, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[k.values().length];
            a = iArr;
            try {
                iArr[k.IO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[k.DEFAULT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[k.BACKGROUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[k.SCHEDULED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[k.SERIAL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[k.FIXED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.a.i.a
    public ExecutorService a(h hVar) {
        Log.d("ThreadPool-NewInstanceFactory", String.format("create: taskType=%s", hVar.a));
        switch (AnonymousClass3.a[hVar.a.ordinal()]) {
            case 1:
                return f();
            case 2:
                return g();
            case 3:
                return h();
            case 4:
                return b(hVar);
            case 5:
                return c(hVar);
            case 6:
                return d(hVar);
            default:
                return f();
        }
    }

    private ExecutorService f() {
        return new a(k.IO, 0, MainDexIgnore.IGNORE_METHODS_STATIC, 30L, TimeUnit.SECONDS, new SynchronousQueue(), a("tp-io", false, 0), l);
    }

    private static ExecutorService a(int i2, k kVar, String str) {
        a aVar = new a(kVar, i2, i2, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), a(str, false, 0));
        aVar.allowCoreThreadTimeOut(true);
        return aVar;
    }

    private ExecutorService g() {
        a aVar = new a(k.DEFAULT, f193e, f194f, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(MainDexIgnore.IGNORE_METHODS_STATIC), a("tp-default", false, 0), m);
        aVar.allowCoreThreadTimeOut(true);
        return aVar;
    }

    private ExecutorService h() {
        return new a(k.BACKGROUND, 0, 3, 15L, TimeUnit.SECONDS, new LinkedBlockingQueue(MainDexIgnore.IGNORE_METHODS_STATIC), a("tp-background", true, 10), m);
    }

    private ExecutorService b(h hVar) {
        ThreadFactory a2 = a(hVar.b != null ? hVar.b : "tp-scheduled", false, 0);
        int i2 = hVar.c;
        if (hVar.f217g != null) {
            a2 = hVar.f217g;
        }
        PThreadScheduledThreadPoolExecutor pThreadScheduledThreadPoolExecutor = new PThreadScheduledThreadPoolExecutor(i2, a2);
        pThreadScheduledThreadPoolExecutor.setKeepAliveTime(hVar.f216f >= 0 ? hVar.f216f : 15L, TimeUnit.SECONDS);
        pThreadScheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
        return pThreadScheduledThreadPoolExecutor;
    }

    private ExecutorService c(h hVar) {
        ThreadFactory a2 = a(hVar.b != null ? hVar.b : "tp-serial", false, 0);
        k kVar = k.SERIAL;
        long j2 = hVar.f216f >= 0 ? hVar.f216f : 30L;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        BlockingQueue linkedBlockingQueue = hVar.f214d != null ? hVar.f214d : new LinkedBlockingQueue();
        if (hVar.f217g != null) {
            a2 = hVar.f217g;
        }
        a aVar = new a(kVar, 1, 1, j2, timeUnit, linkedBlockingQueue, a2, hVar.f215e != null ? hVar.f215e : new ThreadPoolExecutor.AbortPolicy());
        aVar.allowCoreThreadTimeOut(true);
        return aVar;
    }

    private ExecutorService d(h hVar) {
        ThreadFactory a2 = a(hVar.b != null ? hVar.b : "tp-fixed", false, 0);
        k kVar = k.FIXED;
        int i2 = hVar.c;
        int i3 = hVar.c;
        long j2 = hVar.f216f >= 0 ? hVar.f216f : 30L;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        BlockingQueue linkedBlockingQueue = hVar.f214d != null ? hVar.f214d : new LinkedBlockingQueue();
        if (hVar.f217g != null) {
            a2 = hVar.f217g;
        }
        a aVar = new a(kVar, i2, i3, j2, timeUnit, linkedBlockingQueue, a2, hVar.f215e != null ? hVar.f215e : new ThreadPoolExecutor.AbortPolicy());
        aVar.allowCoreThreadTimeOut(true);
        return aVar;
    }

    private static ThreadFactory a(final String str, final boolean z, final int i2) {
        return new ThreadFactory() { // from class: com.ss.android.ugc.aweme.a.-$$Lambda$d$7ydmvNl2k08ndHL5ap4jLgrw-9Y
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                Thread a2;
                a2 = d.a(i2, str, z, runnable);
                return a2;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Thread a(final int i2, String str, boolean z, Runnable runnable) {
        final Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        Thread thread = new Thread(new Runnable() { // from class: com.ss.android.ugc.aweme.a.-$$Lambda$d$la9ZR9mgAQBn-uwt6DBQ-F-cMnw
            @Override // java.lang.Runnable
            public final void run() {
                d.a(i2, runnable2);
            }
        });
        thread.setName(str + "-" + b.incrementAndGet());
        thread.setDaemon(z);
        return thread;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(int i2, Runnable runnable) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        a(i2);
        runnable2.run();
    }

    private static void a(int i2) {
        try {
            Process.setThreadPriority(i2);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
