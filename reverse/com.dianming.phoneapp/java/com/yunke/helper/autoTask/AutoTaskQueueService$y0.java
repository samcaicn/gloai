package com.yunke.helper.autoTask;
final class AutoTaskQueueService$y0 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic com.yunke.helper.autoTask.AutoTaskQueueService a;
    final synthetic String b;
    final synthetic com.yunke.repository.db.table.PendingTasksModel c;

    AutoTaskQueueService$y0(com.yunke.helper.autoTask.AutoTaskQueueService p1, String p2, com.yunke.repository.db.table.PendingTasksModel p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        super(0);
        return;
    }

    public bridge synthetic Object invoke()
    {
        this.invoke();
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke()
    {
        com.yunke.repository.db.AppDB.Companion.get(this.a).getPendingTasksDao().pendingTasksDeleteTask(this.b, this.c.getTaskKey());
        com.yunke.helper.autoTask.AutoTaskQueueService.f(this.a, this.b);
        return;
    }
}
