package com.yunke.helper.autoTask;
final class AutoTaskQueueService$d extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic com.yunke.helper.autoTask.AutoTaskQueueService a;

    AutoTaskQueueService$d(com.yunke.helper.autoTask.AutoTaskQueueService p1)
    {
        this.a = p1;
        super(0);
        return;
    }

    public final com.yunke.helper.autoTask.CustomerExpansionTaskManager a()
    {
        return new com.yunke.helper.autoTask.CustomerExpansionTaskManager(this.a);
    }

    public bridge synthetic Object invoke()
    {
        return this.a();
    }
}
