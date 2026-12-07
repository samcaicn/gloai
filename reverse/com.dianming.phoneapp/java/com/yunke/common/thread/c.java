package com.yunke.common.thread;
public class c {
    private static final String a = "SimpleDeferred";
    private static final java.util.concurrent.ExecutorService b;

    static c()
    {
        com.yunke.common.thread.c.b = java.util.concurrent.Executors.newCachedThreadPool();
        return;
    }

    public c()
    {
        return;
    }

    public static synthetic void a(com.yunke.common.thread.c$d p0, java.util.concurrent.Callable p1)
    {
        try {
            p0.i(p1.call());
            return;
        } catch (Throwable v1_2) {
            p0.h(v1_2);
            return;
        }
    }

    public static synthetic void b(Runnable p0, com.yunke.common.thread.c$d p1)
    {
        try {
            p0.run();
            p1.i(0);
            return;
        } catch (Throwable v0_2) {
            p1.h(v0_2);
            return;
        }
    }

    public com.yunke.common.thread.c$c c(Runnable p4)
    {
        java.util.Objects.requireNonNull(p4);
        com.yunke.common.thread.c$d v0_1 = new com.yunke.common.thread.c$d(0);
        com.yunke.common.thread.c.b.execute(new com.yunke.common.thread.b(p4, v0_1));
        return v0_1;
    }

    public com.yunke.common.thread.c$c d(java.util.concurrent.Callable p4)
    {
        java.util.Objects.requireNonNull(p4);
        com.yunke.common.thread.c$d v0_1 = new com.yunke.common.thread.c$d(0);
        com.yunke.common.thread.c.b.execute(new com.yunke.common.thread.a(v0_1, p4));
        return v0_1;
    }
}
