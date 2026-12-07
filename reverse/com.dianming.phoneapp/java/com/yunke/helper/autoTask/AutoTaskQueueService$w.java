package com.yunke.helper.autoTask;
final class AutoTaskQueueService$w extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function4 {
    final synthetic com.yunke.helper.autoTask.AutoTaskQueueService a;

    AutoTaskQueueService$w(com.yunke.helper.autoTask.AutoTaskQueueService p1)
    {
        this.a = p1;
        super(4);
        return;
    }

    public final void a(com.yunke.repository.model.TiktokTaskConfigModel p2, String p3, String p4, com.yunke.repository.db.table.AppInstanceModel p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "tiktokTaskConfigModel");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "taskKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "taskTypeQ");
        com.yunke.helper.autoTask.AutoTaskQueueService.g(this.a, p2, p3, p4, p5);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3, Object p4)
    {
        this.a(((com.yunke.repository.model.TiktokTaskConfigModel) p1), ((String) p2), ((String) p3), ((com.yunke.repository.db.table.AppInstanceModel) p4));
        return kotlin.Unit.INSTANCE;
    }
}
