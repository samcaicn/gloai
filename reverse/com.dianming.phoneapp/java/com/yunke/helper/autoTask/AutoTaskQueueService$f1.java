package com.yunke.helper.autoTask;
final class AutoTaskQueueService$f1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function4 {
    final synthetic com.yunke.helper.autoTask.AutoTaskQueueService a;

    AutoTaskQueueService$f1(com.yunke.helper.autoTask.AutoTaskQueueService p1)
    {
        this.a = p1;
        super(4);
        return;
    }

    public final void a(String p1, boolean p2, boolean p3, com.yunke.common.net.entity.TaskEntity p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "userId");
        com.yunke.helper.autoTask.AutoTaskQueueService.f(this.a, p1);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3, Object p4)
    {
        this.a(((String) p1), ((Boolean) p2).booleanValue(), ((Boolean) p3).booleanValue(), ((com.yunke.common.net.entity.TaskEntity) p4));
        return kotlin.Unit.INSTANCE;
    }
}
