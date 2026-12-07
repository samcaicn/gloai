package com.yunke.helper.autoTask;
final class AutoTaskQueueService$c0 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.autoTask.AutoTaskQueueService a;

    AutoTaskQueueService$c0(com.yunke.helper.autoTask.AutoTaskQueueService p1)
    {
        this.a = p1;
        super(2);
        return;
    }

    public final void a(String p8, com.yunke.repository.db.table.PendingTasksModel p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "failModel");
        com.yunke.helper.autoTask.AutoTaskQueueService.e0(this.a, p8, p9, 0, 4, 0);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.a(((String) p1), ((com.yunke.repository.db.table.PendingTasksModel) p2));
        return kotlin.Unit.INSTANCE;
    }
}
