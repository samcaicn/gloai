package com.yunke.helper.autoTask;
final class AutoTaskQueueService$g1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.helper.autoTask.AutoTaskQueueService$g1 a;

    static AutoTaskQueueService$g1()
    {
        com.yunke.helper.autoTask.AutoTaskQueueService$g1.a = new com.yunke.helper.autoTask.AutoTaskQueueService$g1();
        return;
    }

    AutoTaskQueueService$g1()
    {
        super(1);
        return;
    }

    public final void a(com.yunke.common.net.entity.TaskEntity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "taskEntity");
        com.yunke.helper.autoTask.AiRestUtil.a.f(p2);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.common.net.entity.TaskEntity) p1));
        return kotlin.Unit.INSTANCE;
    }
}
