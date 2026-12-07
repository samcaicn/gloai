package com.yunke.helper.autoTask;
final class EnterpriseAppChecker$a extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    public static final com.yunke.helper.autoTask.EnterpriseAppChecker$a a;

    static EnterpriseAppChecker$a()
    {
        com.yunke.helper.autoTask.EnterpriseAppChecker$a.a = new com.yunke.helper.autoTask.EnterpriseAppChecker$a();
        return;
    }

    EnterpriseAppChecker$a()
    {
        super(0);
        return;
    }

    public static synthetic Thread a(Runnable p0)
    {
        return com.yunke.helper.autoTask.EnterpriseAppChecker$a.c(p0);
    }

    private static final Thread c(Runnable p2)
    {
        Thread v0_1 = new Thread(p2, "EnterpriseAppChecker");
        v0_1.setDaemon(1);
        return v0_1;
    }

    public final java.util.concurrent.ExecutorService b()
    {
        return java.util.concurrent.Executors.newSingleThreadExecutor(new com.yunke.helper.autoTask.h());
    }

    public bridge synthetic Object invoke()
    {
        return this.b();
    }
}
