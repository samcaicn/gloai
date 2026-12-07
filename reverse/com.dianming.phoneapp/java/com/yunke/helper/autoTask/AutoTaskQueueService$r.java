package com.yunke.helper.autoTask;
final class AutoTaskQueueService$r extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.autoTask.AutoTaskQueueService a;

    AutoTaskQueueService$r(com.yunke.helper.autoTask.AutoTaskQueueService p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.common.net.entity.TaskEntity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "taskEntity");
        com.yunke.helper.autoTask.AutoTaskQueueService.I(this.a, p2);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.common.net.entity.TaskEntity) p1));
        return kotlin.Unit.INSTANCE;
    }
}
