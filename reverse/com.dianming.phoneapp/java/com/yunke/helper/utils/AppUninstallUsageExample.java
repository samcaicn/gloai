package com.yunke.helper.utils;
public final class AppUninstallUsageExample {
    public static final com.yunke.helper.utils.AppUninstallUsageExample a = None;
    private static final String b = "AppUninstallUsageExample";
    private static final long c = 300000;
    private static volatile long d;
    public static final int e;

    static AppUninstallUsageExample()
    {
        com.yunke.helper.utils.AppUninstallUsageExample.a = new com.yunke.helper.utils.AppUninstallUsageExample();
        com.yunke.helper.utils.AppUninstallUsageExample.e = 8;
        return;
    }

    private AppUninstallUsageExample()
    {
        return;
    }

    public static final synthetic long a()
    {
        return com.yunke.helper.utils.AppUninstallUsageExample.d;
    }

    public static final synthetic void b(long p0)
    {
        com.yunke.helper.utils.AppUninstallUsageExample.d = p0;
        return;
    }

    public static synthetic void d(com.yunke.helper.utils.AppUninstallUsageExample p0, android.content.Context p1, kotlin.jvm.functions.Function2 p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        p0.c(p1, p2);
        return;
    }

    public final void c(android.content.Context p8, kotlin.jvm.functions.Function2 p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        kotlinx.coroutines.BuildersKt.launch$default(kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.Dispatchers.getIO()), 0, 0, new com.yunke.helper.utils.AppUninstallUsageExample$a(p8, p9, 0), 3, 0);
        return;
    }

    public final long e()
    {
        long v0_2 = (System.currentTimeMillis() - com.yunke.helper.utils.AppUninstallUsageExample.d);
        if (v0_2 < 300000) {
            return ((300000 - v0_2) / ((long) 1000));
        } else {
            return 0;
        }
    }

    public final void f()
    {
        com.yunke.helper.utils.AppUninstallUsageExample.d = 0;
        com.yunke.util.j.a("AppUninstallUsageExample", "已重置调用时间限制");
        return;
    }
}
