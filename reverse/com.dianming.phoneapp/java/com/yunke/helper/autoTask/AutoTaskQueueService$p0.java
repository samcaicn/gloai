package com.yunke.helper.autoTask;
final class AutoTaskQueueService$p0 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.helper.autoTask.AutoTaskQueueService$p0 a;

    static AutoTaskQueueService$p0()
    {
        com.yunke.helper.autoTask.AutoTaskQueueService$p0.a = new com.yunke.helper.autoTask.AutoTaskQueueService$p0();
        return;
    }

    AutoTaskQueueService$p0()
    {
        super(1);
        return;
    }

    public final void a(com.yunke.common.net.entity.TaskEntity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "task");
        com.yunke.helper.autoTask.AiRestUtil.a.f(p2);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.common.net.entity.TaskEntity) p1));
        return kotlin.Unit.INSTANCE;
    }
}
