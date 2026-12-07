package com.yunke.helper.autoTask;
final class AutoTaskQueueService$a1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.autoTask.AutoTaskQueueService a;

    AutoTaskQueueService$a1(com.yunke.helper.autoTask.AutoTaskQueueService p1)
    {
        this.a = p1;
        super(2);
        return;
    }

    public final void a(String p2, com.yunke.repository.db.table.NotificationMessageModel p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "sendModel");
        com.yunke.helper.autoTask.AutoTaskQueueService.G(this.a, p2, p3);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.a(((String) p1), ((com.yunke.repository.db.table.NotificationMessageModel) p2));
        return kotlin.Unit.INSTANCE;
    }
}
