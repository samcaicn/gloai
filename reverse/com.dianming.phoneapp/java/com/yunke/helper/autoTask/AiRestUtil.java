package com.yunke.helper.autoTask;
public final class AiRestUtil {
    public static final com.yunke.helper.autoTask.AiRestUtil a;
    public static final int b;

    static AiRestUtil()
    {
        com.yunke.helper.autoTask.AiRestUtil.a = new com.yunke.helper.autoTask.AiRestUtil();
        return;
    }

    private AiRestUtil()
    {
        return;
    }

    public static synthetic void d(com.yunke.helper.autoTask.AiRestUtil p0, boolean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 1;
        }
        p0.c(p1);
        return;
    }

    public final void a(boolean p4)
    {
        String v1_0 = com.yunke.helper.UiApp.mContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "mContext");
        com.yunke.helper.autoTask.AiTaskAutoUtil.a.j(v1_0);
        com.yunke.util.j.c("Script", "---任务执行完毕----任务手动中断，暂时不接着执行了-");
        this.b(p4);
        return;
    }

    public final void b(boolean p4)
    {
        com.yunke.util.LogUtils.a.c("---到达60分钟上限了");
        com.yunke.helper.autoTask.AiRestUtil.d(this, 0, 1, 0);
        if (!com.yunke.helper.autoTask.AiTaskAutoUtil.a.U0()) {
            com.yunke.rpa.api.By.a.U();
            com.yunke.util.j.c("AutoTaskQueueService", "调用了goToHome");
        }
        com.yunke.helper.ui.windows.Windows.a.H();
        if (p4 == null) {
            com.yunke.helper.autoTask.AITaskTimeUtil v4_1 = com.yunke.helper.autoTask.AITaskTimeUtil.a;
            android.app.Application v0_4 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "mContext");
            v4_1.h(v0_4, v4_1.a());
            return;
        } else {
            return;
        }
    }

    public final void c(boolean p6)
    {
        com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm v0_0 = com.yunke.util.TaskAutoManager.a;
        v0_0.u(0);
        com.yunke.util.j.c("AutoTaskQueueService", "TaskAutoManager.setAutoTaskRunning(false)22222");
        android.app.Application v2_3 = com.yunke.helper.UiApp.mContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "mContext");
        v0_0.q(v2_3);
        com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm v0_1 = com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.a;
        com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.b(v0_1, 0, 1, 0);
        android.app.Application v2_1 = com.yunke.helper.UiApp.mContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "mContext");
        v0_1.n(v2_1, 0);
        if (p6 != null) {
            com.yunke.common.utils.b0.s("key_new_wx_task_json", 0);
        }
        com.yunke.helper.autoTask.AiTaskStartActivity.d.a();
        com.yunke.helper.autoTask.AiTaskAutoUtil.a.p();
        com.yunke.common.utils.a.a("com.yunke.helper.autoTask.AiTaskStartActivity");
        return;
    }

    public final void e()
    {
        com.yunke.util.j.c("AutoTaskQueueService", "--restTask，初始化脚本，准备执行---");
        com.yunke.helper.script.Script v0_2 = com.yunke.util.TaskAutoManager.a;
        v0_2.u(1);
        v0_2.t();
        com.yunke.helper.autoTask.AiTaskAutoUtil.a.p();
        com.hjq.window.n.m("msg_deposit_ai");
        com.hjq.window.n.J("msg_deposit_ai");
        com.yunke.helper.script.Script v0_1 = com.yunke.helper.script.Script.a;
        v0_1.y(0);
        v0_1.x(0);
        return;
    }

    public final void f(com.yunke.common.net.entity.TaskEntity p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "data");
        com.yunke.util.TaskAutoManager.a.s();
        com.yunke.helper.task.TaskId.get().mTaskKey = p4.getTaskKey();
        com.yunke.helper.ui.task.TaskDataUtils v0_1 = com.yunke.util.GsonUtils.a.d(p4);
        int v1_1 = new StringBuilder();
        v1_1.append("--startTask，执行任务11---appModel!=null--");
        v1_1.append(v0_1);
        com.yunke.util.j.c("AutoTaskQueueService", v1_1.toString());
        com.yunke.helper.ui.task.TaskDataUtils.a.S(0, p4, 1, 1);
        return;
    }
}
