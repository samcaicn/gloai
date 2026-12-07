package com.yunke.helper.autoTask;
final class AutoTaskQueueService$g extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic com.yunke.helper.autoTask.AutoTaskQueueService a;

    AutoTaskQueueService$g(com.yunke.helper.autoTask.AutoTaskQueueService p1)
    {
        this.a = p1;
        super(3);
        return;
    }

    public final void a(com.yunke.repository.db.table.AggregateChatModel p2, String p3, boolean p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "model");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "userId");
        com.yunke.helper.autoTask.AutoTaskQueueService.J(this.a, p2, p3, p4);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        this.a(((com.yunke.repository.db.table.AggregateChatModel) p1), ((String) p2), ((Boolean) p3).booleanValue());
        return kotlin.Unit.INSTANCE;
    }
}
