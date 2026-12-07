package com.yunke.helper.autoTask;
final class AutoTaskQueueService$m1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.autoTask.AutoTaskQueueService a;

    AutoTaskQueueService$m1(com.yunke.helper.autoTask.AutoTaskQueueService p1)
    {
        this.a = p1;
        super(2);
        return;
    }

    public final void a(String p2, com.yunke.common.net.entity.TaskEntity p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "userId");
        com.yunke.helper.autoTask.AutoTaskQueueService.m(this.a, p2, p3);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.a(((String) p1), ((com.yunke.common.net.entity.TaskEntity) p2));
        return kotlin.Unit.INSTANCE;
    }
}
