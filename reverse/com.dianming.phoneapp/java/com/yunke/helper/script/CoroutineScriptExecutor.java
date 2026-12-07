package com.yunke.helper.script;
public final class CoroutineScriptExecutor {
    public static final com.yunke.helper.script.CoroutineScriptExecutor a;
    private static java.util.concurrent.ExecutorService b;
    private static kotlinx.coroutines.Job c;
    public static final int d;

    static CoroutineScriptExecutor()
    {
        com.yunke.helper.script.CoroutineScriptExecutor.a = new com.yunke.helper.script.CoroutineScriptExecutor();
        com.yunke.helper.script.CoroutineScriptExecutor.d = 8;
        return;
    }

    private CoroutineScriptExecutor()
    {
        return;
    }

    public static final synthetic java.util.concurrent.ExecutorService a()
    {
        return com.yunke.helper.script.CoroutineScriptExecutor.b;
    }

    public static final synthetic void b(kotlinx.coroutines.Job p0)
    {
        com.yunke.helper.script.CoroutineScriptExecutor.c = p0;
        return;
    }

    public static synthetic void i(com.yunke.helper.script.CoroutineScriptExecutor p6, kotlin.jvm.functions.Function1 p7, String p8, kotlin.jvm.functions.Function1 p9, kotlin.jvm.functions.Function1 p10, boolean p11, int p12, Object p13)
    {
        if ((p12 & 16) != 0) {
            p11 = 0;
        }
        p6.h(p7, p8, p9, p10, p11);
        return;
    }

    public static synthetic void n(com.yunke.helper.script.CoroutineScriptExecutor p6, kotlin.jvm.functions.Function1 p7, String p8, kotlin.jvm.functions.Function1 p9, kotlin.jvm.functions.Function1 p10, boolean p11, int p12, Object p13)
    {
        if ((p12 & 16) != 0) {
            p11 = 0;
        }
        p6.m(p7, p8, p9, p10, p11);
        return;
    }

    public static synthetic void q(com.yunke.helper.script.CoroutineScriptExecutor p7, kotlin.jvm.functions.Function1 p8, String p9, kotlin.jvm.functions.Function2 p10, kotlin.jvm.functions.Function1 p11, kotlin.jvm.functions.Function1 p12, Boolean p13, int p14, Object p15)
    {
        if ((p14 & 4) != 0) {
            p10 = com.yunke.helper.script.CoroutineScriptExecutor$q.a;
        }
        if ((p14 & 8) != 0) {
            p11 = com.yunke.helper.script.CoroutineScriptExecutor$r.a;
        }
        if ((p14 & 16) != 0) {
            p12 = com.yunke.helper.script.CoroutineScriptExecutor$s.a;
        }
        if ((p14 & 32) != 0) {
            p13 = Boolean.FALSE;
        }
        p7.p(p8, p9, p10, p11, p12, p13);
        return;
    }

    public final void c()
    {
        java.util.concurrent.ExecutorService v0_0 = com.yunke.helper.script.CoroutineScriptExecutor.c;
        if (v0_0 != null) {
            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0_0, 0, 1, 0);
        }
        java.util.concurrent.ExecutorService v0_1 = com.yunke.helper.script.CoroutineScriptExecutor.b;
        if (v0_1 != null) {
            v0_1.shutdownNow();
        }
        return;
    }

    public final void d(kotlin.jvm.functions.Function1 p11, String p12, kotlin.jvm.functions.Function0 p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "method");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "tag");
        com.yunke.helper.script.Script.a.J(p12);
        com.yunke.helper.task.data.z0.h();
        com.yunke.helper.script.CoroutineScriptExecutor.q(this, p11, p12, new com.yunke.helper.script.CoroutineScriptExecutor$a(p13), 0, new com.yunke.helper.script.CoroutineScriptExecutor$b(p13), 0, 40, 0);
        return;
    }

    public final void e(kotlin.jvm.functions.Function1 p11, String p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "method");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "tag");
        com.yunke.helper.ui.windows.Windows v0_2 = com.yunke.helper.ui.windows.Windows.a;
        v0_2.M();
        v0_2.D();
        com.yunke.helper.script.CoroutineScriptExecutor.q(this, p11, p12, com.yunke.helper.script.CoroutineScriptExecutor$c.a, 0, com.yunke.helper.script.CoroutineScriptExecutor$d.a, 0, 40, 0);
        return;
    }

    public final void f(kotlin.jvm.functions.Function1 p11, String p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "method");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "tag");
        com.yunke.helper.ui.windows.Windows v0_2 = com.yunke.helper.ui.windows.Windows.a;
        v0_2.N();
        v0_2.B();
        com.yunke.helper.script.CoroutineScriptExecutor.q(this, p11, p12, com.yunke.helper.script.CoroutineScriptExecutor$e.a, 0, 0, 0, 56, 0);
        return;
    }

    public final void g(kotlin.jvm.functions.Function1 p11, String p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "method");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "tag");
        com.yunke.helper.script.CoroutineScriptExecutor.q(this, p11, p12, com.yunke.helper.script.CoroutineScriptExecutor$f.a, 0, 0, 0, 56, 0);
        return;
    }

    public final void h(kotlin.jvm.functions.Function1 p9, String p10, kotlin.jvm.functions.Function1 p11, kotlin.jvm.functions.Function1 p12, boolean p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "method");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "tag");
        com.yunke.helper.script.Script v0_5 = new StringBuilder();
        v0_5.append("-进入携程-");
        v0_5.append(p13);
        com.yunke.util.j.c("AutoTaskQueueService", v0_5.toString());
        com.yunke.helper.script.Script.a.J(p10);
        com.yunke.helper.task.data.z0.h();
        this.p(p9, p10, new com.yunke.helper.script.CoroutineScriptExecutor$g(p13, p11), new com.yunke.helper.script.CoroutineScriptExecutor$h(p12), new com.yunke.helper.script.CoroutineScriptExecutor$i(p11), Boolean.TRUE);
        return;
    }

    public final void j(kotlin.jvm.functions.Function1 p11, String p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "method");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "tag");
        com.yunke.helper.script.Script.a.J(p12);
        com.yunke.helper.task.data.z0.h();
        com.yunke.helper.script.CoroutineScriptExecutor.q(this, p11, p12, com.yunke.helper.script.CoroutineScriptExecutor$j.a, 0, 0, 0, 56, 0);
        return;
    }

    public final void k(kotlin.jvm.functions.Function1 p11, String p12, kotlin.jvm.functions.Function1 p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "method");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "tag");
        com.yunke.helper.script.Script.a.J(p12);
        com.yunke.helper.task.data.z0.h();
        com.yunke.helper.script.CoroutineScriptExecutor.q(this, p11, p12, new com.yunke.helper.script.CoroutineScriptExecutor$k(p13), 0, new com.yunke.helper.script.CoroutineScriptExecutor$l(p13), 0, 40, 0);
        return;
    }

    public final void l(kotlin.jvm.functions.Function1 p8, String p9, kotlin.jvm.functions.Function1 p10, kotlin.jvm.functions.Function1 p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "method");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "tag");
        this.m(p8, p9, p10, p11, 1);
        return;
    }

    public final void m(kotlin.jvm.functions.Function1 p11, String p12, kotlin.jvm.functions.Function1 p13, kotlin.jvm.functions.Function1 p14, boolean p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "method");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "tag");
        com.yunke.helper.script.Script v0_5 = new StringBuilder();
        v0_5.append("-进入携程-");
        v0_5.append(p15);
        com.yunke.util.j.c("AutoTaskQueueService", v0_5.toString());
        com.yunke.helper.script.Script.a.J(p12);
        com.yunke.helper.task.data.z0.h();
        com.yunke.helper.script.CoroutineScriptExecutor.q(this, p11, p12, new com.yunke.helper.script.CoroutineScriptExecutor$m(p15, p13), new com.yunke.helper.script.CoroutineScriptExecutor$n(p14), new com.yunke.helper.script.CoroutineScriptExecutor$o(p13), 0, 32, 0);
        return;
    }

    public final void o(kotlin.jvm.functions.Function1 p12, String p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "method");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "tag");
        com.yunke.helper.ui.windows.Windows v0_2 = com.yunke.helper.ui.windows.Windows.a;
        v0_2.g0(p13, 1);
        v0_2.D();
        com.yunke.helper.task.data.z0.h();
        com.yunke.helper.script.CoroutineScriptExecutor.q(this, p12, p13, com.yunke.helper.script.CoroutineScriptExecutor$p.a, 0, 0, 0, 56, 0);
        return;
    }

    public final void p(kotlin.jvm.functions.Function1 p10, String p11, kotlin.jvm.functions.Function2 p12, kotlin.jvm.functions.Function1 p13, kotlin.jvm.functions.Function1 p14, Boolean p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "method");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "tag");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "resultHandler");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "cancelHandler");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "errorHandler");
        com.yunke.util.j.a("AutoTaskQueueService", "协程脚本执行器准备开始执行任务");
        kotlinx.coroutines.CoroutineScope v0_2 = java.util.concurrent.Executors.newCachedThreadPool();
        com.yunke.helper.script.CoroutineScriptExecutor.b = v0_2;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_2);
        com.yunke.helper.script.CoroutineScriptExecutor.c = kotlinx.coroutines.BuildersKt.launch$default(kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.ExecutorsKt.from(v0_2)), 0, 0, new com.yunke.helper.script.CoroutineScriptExecutor$t(p11, p10, p13, p15, p12, p14, 0), 3, 0);
        return;
    }
}
