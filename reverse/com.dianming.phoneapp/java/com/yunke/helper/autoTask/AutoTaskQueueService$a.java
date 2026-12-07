package com.yunke.helper.autoTask;
final class AutoTaskQueueService$a extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic com.yunke.helper.autoTask.AutoTaskQueueService a;

    AutoTaskQueueService$a(com.yunke.helper.autoTask.AutoTaskQueueService p1)
    {
        this.a = p1;
        super(0);
        return;
    }

    public final com.yunke.helper.autoTask.AddAndSendMessageTaskManager a()
    {
        return new com.yunke.helper.autoTask.AddAndSendMessageTaskManager(this.a);
    }

    public bridge synthetic Object invoke()
    {
        return this.a();
    }
}
