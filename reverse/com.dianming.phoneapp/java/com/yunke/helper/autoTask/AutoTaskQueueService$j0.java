package com.yunke.helper.autoTask;
final class AutoTaskQueueService$j0 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.autoTask.AutoTaskQueueService a;
    final synthetic String b;
    final synthetic String c;

    AutoTaskQueueService$j0(com.yunke.helper.autoTask.AutoTaskQueueService p1, String p2, String p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((Boolean) p1).booleanValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(boolean p3)
    {
        com.yunke.repository.db.AppDB.Companion.get(this.a).getPendingTasksDao().pendingTasksDeleteTask(this.b, this.c);
        com.yunke.helper.autoTask.AutoTaskQueueService.f(this.a, this.b);
        return;
    }
}
