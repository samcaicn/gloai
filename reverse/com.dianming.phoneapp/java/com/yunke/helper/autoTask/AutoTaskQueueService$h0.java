package com.yunke.helper.autoTask;
final class AutoTaskQueueService$h0 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.autoTask.AutoTaskQueueService a;

    AutoTaskQueueService$h0(com.yunke.helper.autoTask.AutoTaskQueueService p1)
    {
        this.a = p1;
        super(2);
        return;
    }

    public final void a(com.yunke.repository.db.table.AppInstanceModel p3, com.yunke.common.net.entity.TaskEntity p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "taskJson");
        com.yunke.helper.autoTask.AiTaskAutoUtil.a.Y1(this.a, p3, p4);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.a(((com.yunke.repository.db.table.AppInstanceModel) p1), ((com.yunke.common.net.entity.TaskEntity) p2));
        return kotlin.Unit.INSTANCE;
    }
}
