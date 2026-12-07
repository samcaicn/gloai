package com.yunke.helper.autoTask;
final class AutoTaskQueueService$j extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function4 {
    final synthetic com.yunke.helper.autoTask.AutoTaskQueueService a;

    AutoTaskQueueService$j(com.yunke.helper.autoTask.AutoTaskQueueService p1)
    {
        this.a = p1;
        super(4);
        return;
    }

    public final void a(retrofit2.Call p2, Throwable p3, String p4, com.yunke.repository.db.table.PendingTasksModel p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "throwable");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "model");
        com.yunke.helper.autoTask.AutoTaskQueueService.k(this.a, p2, p3, p4, p5);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3, Object p4)
    {
        this.a(((retrofit2.Call) p1), ((Throwable) p2), ((String) p3), ((com.yunke.repository.db.table.PendingTasksModel) p4));
        return kotlin.Unit.INSTANCE;
    }
}
