package com.yunke.helper.autoTask;
final class AutoTaskQueueService$i extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic String a;
    final synthetic com.yunke.helper.autoTask.AutoTaskQueueService b;
    final synthetic String c;

    AutoTaskQueueService$i(String p1, com.yunke.helper.autoTask.AutoTaskQueueService p2, String p3)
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
        if (this.a != null) {
            com.yunke.repository.db.AppDB.Companion.get(this.b).getPendingTasksDao().pendingTasksDeleteTask(this.c, this.a);
        }
        com.yunke.helper.autoTask.AutoTaskQueueService.f(this.b, this.c);
        return;
    }
}
