package com.yunke.helper.autoTask;
final class AutoTaskQueueService$k extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function4 {
    final synthetic com.yunke.helper.autoTask.AutoTaskQueueService a;

    AutoTaskQueueService$k(com.yunke.helper.autoTask.AutoTaskQueueService p1)
    {
        this.a = p1;
        super(4);
        return;
    }

    public final void a(String p10, com.yunke.common.net.entity.TaskEntity p11, com.yunke.repository.db.table.PendingTasksModel p12, com.yunke.repository.db.table.AppInstanceModel p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "taskEntity");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "pendingTasksModel");
        com.yunke.helper.autoTask.AutoTaskQueueService.j(this.a).l(p10, p11, p12, p13, new com.yunke.helper.autoTask.AutoTaskQueueService$k$a(this.a), new com.yunke.helper.autoTask.AutoTaskQueueService$k$b(this.a), new com.yunke.helper.autoTask.AutoTaskQueueService$k$c(this.a));
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3, Object p4)
    {
        this.a(((String) p1), ((com.yunke.common.net.entity.TaskEntity) p2), ((com.yunke.repository.db.table.PendingTasksModel) p3), ((com.yunke.repository.db.table.AppInstanceModel) p4));
        return kotlin.Unit.INSTANCE;
    }
}
