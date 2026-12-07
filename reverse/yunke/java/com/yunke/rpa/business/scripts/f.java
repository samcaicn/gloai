package com.yunke.rpa.business.scripts;
public abstract class f {
    public static java.util.concurrent.ThreadPoolExecutor a;
    public static final java.util.concurrent.atomic.AtomicInteger b;
    public static final java.util.concurrent.atomic.AtomicInteger c;

    static f()
    {
        com.yunke.rpa.business.scripts.f.b = new java.util.concurrent.atomic.AtomicInteger(1);
        com.yunke.rpa.business.scripts.f.c = new java.util.concurrent.atomic.AtomicInteger(1);
        return;
    }

    public static final Thread a(Runnable p6)
    {
        int v1_0;
        int v1_1 = System.getSecurityManager();
        if (v1_1 == 0) {
            v1_0 = Thread.currentThread().getThreadGroup();
        } else {
            v1_0 = v1_1.getThreadGroup();
            if (v1_0 == 0) {
            }
        }
        Runnable v2_1 = com.yunke.rpa.business.scripts.f.b.getAndIncrement();
        String v3_1 = com.yunke.rpa.business.scripts.f.c.getAndIncrement();
        long v4_1 = new StringBuilder();
        v4_1.append("script_poll_");
        v4_1.append(v2_1);
        v4_1.append("_");
        v4_1.append(v3_1);
        Thread v0_1 = new Thread(v1_0, p6, v4_1.toString(), 0);
        if (v0_1.isDaemon()) {
            v0_1.setDaemon(0);
        }
        if (v0_1.getPriority() != 5) {
            v0_1.setPriority(5);
        }
        return v0_1;
    }

    public static void b()
    {
        try {
            int v0_0 = com.yunke.rpa.business.scripts.f.a;
        } catch (int v0_1) {
            timber.log.Timber.a.s(v0_1);
            return;
        }
        if ((v0_0 != 0) && (!v0_0.isShutdown())) {
            int v0_3 = com.yunke.rpa.business.scripts.f.a;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_3);
            v0_3.shutdownNow();
            com.yunke.rpa.business.scripts.f.a = 0;
        }
        return;
    }

    public static void c(j4.a p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "method");
        java.util.concurrent.ThreadPoolExecutor v0_4 = com.yunke.rpa.business.scripts.f.a;
        if (v0_4 == null) {
            com.yunke.rpa.business.scripts.f.a = new java.util.concurrent.ThreadPoolExecutor(0, 2147483647, 30, java.util.concurrent.TimeUnit.SECONDS, new java.util.concurrent.SynchronousQueue(), new com.yunke.rpa.business.scripts.d());
        } else {
            if (v0_4.isShutdown() == 1) {
            }
        }
        Object[] v3_1 = new Object[0];
        timber.log.Timber.a.a("Script execute", v3_1);
        java.util.concurrent.ThreadPoolExecutor v0_2 = com.yunke.rpa.business.scripts.f.a;
        if (v0_2 != null) {
            v0_2.execute(new com.yunke.rpa.business.scripts.e(p10));
        }
        return;
    }

    public static final void d(j4.a p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$method");
        try {
            p1.invoke();
        } catch (Exception) {
        }
        return;
    }
}
