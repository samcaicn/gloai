package com.yunke.helper.autoTask;
final class AutoTaskQueueService$b1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.autoTask.AutoTaskQueueService a;
    final synthetic String b;

    AutoTaskQueueService$b1(com.yunke.helper.autoTask.AutoTaskQueueService p1, String p2)
    {
        this.a = p1;
        this.b = p2;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((String) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "userId");
        com.yunke.repository.db.AppDB.Companion.get(this.a).getPendingTasksDao().pendingTasksDeleteTask(p3, this.b);
        com.yunke.helper.autoTask.AutoTaskQueueService.f(this.a, p3);
        return;
    }
}
