package com.yunke.helper.autoTask;
final class AutoTaskQueueService$i1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic com.yunke.helper.autoTask.AutoTaskQueueService a;

    AutoTaskQueueService$i1(com.yunke.helper.autoTask.AutoTaskQueueService p1)
    {
        this.a = p1;
        super(3);
        return;
    }

    public final Boolean a(String p2, com.yunke.common.net.entity.TaskEntity p3, com.yunke.repository.db.table.AppInstanceModel p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "taskEntity");
        return Boolean.valueOf(com.yunke.helper.autoTask.AutoTaskQueueService.F(this.a, p2, p3, p4));
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        return this.a(((String) p1), ((com.yunke.common.net.entity.TaskEntity) p2), ((com.yunke.repository.db.table.AppInstanceModel) p3));
    }
}
