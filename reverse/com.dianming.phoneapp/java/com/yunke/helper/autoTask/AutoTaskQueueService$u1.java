package com.yunke.helper.autoTask;
final class AutoTaskQueueService$u1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic com.yunke.helper.autoTask.AutoTaskQueueService a;

    AutoTaskQueueService$u1(com.yunke.helper.autoTask.AutoTaskQueueService p1)
    {
        this.a = p1;
        super(0);
        return;
    }

    public final com.yunke.helper.autoTask.WeChatTasksManager a()
    {
        return new com.yunke.helper.autoTask.WeChatTasksManager(this.a);
    }

    public bridge synthetic Object invoke()
    {
        return this.a();
    }
}
