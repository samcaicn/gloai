package com.yunke.helper.autoTask;
final class AutoTaskQueueService$o extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function4 {
    final synthetic com.yunke.helper.autoTask.AutoTaskQueueService a;

    AutoTaskQueueService$o(com.yunke.helper.autoTask.AutoTaskQueueService p1)
    {
        this.a = p1;
        super(4);
        return;
    }

    public final void a(String p2, com.yunke.common.net.entity.TaskEntity p3, com.yunke.repository.db.table.PendingTasksModel p4, com.yunke.repository.db.table.AppInstanceModel p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "taskEntity");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "pendingTasksModel");
        com.yunke.helper.autoTask.AutoTaskQueueService.l(this.a, p2, p3, p4, p5);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3, Object p4)
    {
        this.a(((String) p1), ((com.yunke.common.net.entity.TaskEntity) p2), ((com.yunke.repository.db.table.PendingTasksModel) p3), ((com.yunke.repository.db.table.AppInstanceModel) p4));
        return kotlin.Unit.INSTANCE;
    }
}
