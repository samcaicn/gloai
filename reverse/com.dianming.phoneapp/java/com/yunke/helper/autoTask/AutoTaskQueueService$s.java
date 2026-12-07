package com.yunke.helper.autoTask;
final class AutoTaskQueueService$s extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic com.yunke.helper.autoTask.AutoTaskQueueService a;

    AutoTaskQueueService$s(com.yunke.helper.autoTask.AutoTaskQueueService p1)
    {
        this.a = p1;
        super(3);
        return;
    }

    public final void a(String p2, com.yunke.common.net.entity.TaskEntity p3, com.yunke.repository.db.table.AppInstanceModel p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "taskEntity");
        com.yunke.helper.autoTask.AutoTaskQueueService.F(this.a, p2, p3, p4);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        this.a(((String) p1), ((com.yunke.common.net.entity.TaskEntity) p2), ((com.yunke.repository.db.table.AppInstanceModel) p3));
        return kotlin.Unit.INSTANCE;
    }
}
