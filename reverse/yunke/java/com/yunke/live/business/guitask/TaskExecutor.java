package com.yunke.live.business.guitask;
public final class TaskExecutor {
    public static final com.yunke.live.business.guitask.TaskExecutor$Companion Companion;
    public static volatile com.yunke.live.business.guitask.TaskExecutor b;
    public final kotlin.c a;

    static TaskExecutor()
    {
        com.yunke.live.business.guitask.TaskExecutor.Companion = new com.yunke.live.business.guitask.TaskExecutor$Companion(0);
        return;
    }

    private TaskExecutor()
    {
        this.a = kotlin.d.a(com.yunke.live.business.guitask.TaskExecutor$mManager$2.INSTANCE);
        return;
    }

    public synthetic TaskExecutor(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public static final synthetic com.yunke.live.business.guitask.GuiTaskServiceManager a(com.yunke.live.business.guitask.TaskExecutor p0)
    {
        return p0.f();
    }

    public static final synthetic com.yunke.live.business.guitask.TaskExecutor b()
    {
        return com.yunke.live.business.guitask.TaskExecutor.b;
    }

    public static final synthetic void c(com.yunke.live.business.guitask.TaskExecutor p0)
    {
        com.yunke.live.business.guitask.TaskExecutor.b = p0;
        return;
    }

    public static synthetic com.yunke.live.business.guitask.TaskExecutor$ExecuteResult e(com.yunke.live.business.guitask.TaskExecutor p7, String p8, String p9, boolean p10, int p11, long p12, int p14, Object p15)
    {
        if ((p14 & 2) != 0) {
            p9 = "";
        }
        if ((p14 & 4) != 0) {
            p10 = 0;
        }
        if ((p14 & 8) != 0) {
            p11 = 20;
        }
        if ((p14 & 16) != 0) {
            p12 = 60000;
        }
        return p7.d(p8, p9, p10, p11, p12);
    }

    public final com.yunke.live.business.guitask.TaskExecutor$ExecuteResult d(String p10, String p11, boolean p12, int p13, long p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "taskDescription");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "taskTitle");
        com.yunke.live.business.guitask.TaskExecutor$ExecuteResult v0_7 = timber.log.Timber.a.v("TaskExecutor");
        int v1_5 = new StringBuilder();
        v1_5.append("execute: taskDescription=");
        v1_5.append(p10);
        v1_5.append(", taskTitle=");
        v1_5.append(p11);
        v1_5.append(", showFloatingWindow=");
        v1_5.append(p12);
        v1_5.append(", maxRounds=");
        v1_5.append(p13);
        v1_5.append(", timeoutMs=");
        v1_5.append(p14);
        int v8_1 = new Object[0];
        v0_7.a(v1_5.toString(), v8_1);
        return ((com.yunke.live.business.guitask.TaskExecutor$ExecuteResult) kotlinx.coroutines.g.d(0, new com.yunke.live.business.guitask.TaskExecutor$execute$1(this, p10, p11, p12, p13, p14, 0), 1, 0));
    }

    public final com.yunke.live.business.guitask.GuiTaskServiceManager f()
    {
        return ((com.yunke.live.business.guitask.GuiTaskServiceManager) this.a.getValue());
    }

    public final boolean g()
    {
        return this.f().C();
    }
}
