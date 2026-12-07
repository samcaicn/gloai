package com.yunke.live;
final class YKLiveService$executorService$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    public static final com.yunke.live.YKLiveService$executorService$2 INSTANCE;

    static YKLiveService$executorService$2()
    {
        com.yunke.live.YKLiveService$executorService$2.INSTANCE = new com.yunke.live.YKLiveService$executorService$2();
        return;
    }

    public YKLiveService$executorService$2()
    {
        super(0);
        return;
    }

    public static synthetic Thread a(Runnable p0)
    {
        return com.yunke.live.YKLiveService$executorService$2.invoke$lambda$1(p0);
    }

    private static final Thread invoke$lambda$1(Runnable p1)
    {
        Thread v0_1 = new Thread(p1);
        v0_1.setPriority(5);
        return v0_1;
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }

    public final java.util.concurrent.ExecutorService invoke()
    {
        java.util.concurrent.ExecutorService v0_0 = new com.yunke.live.a;
        v0_0();
        return java.util.concurrent.Executors.newCachedThreadPool(v0_0);
    }
}
