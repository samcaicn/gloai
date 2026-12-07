package com.yunke.helper.autoTask;
final class AutoTaskQueueService$b extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic com.yunke.helper.autoTask.AutoTaskQueueService a;

    AutoTaskQueueService$b(com.yunke.helper.autoTask.AutoTaskQueueService p1)
    {
        this.a = p1;
        super(0);
        return;
    }

    public final com.yunke.helper.autoTask.AddFriendsTaskManager a()
    {
        return new com.yunke.helper.autoTask.AddFriendsTaskManager(this.a);
    }

    public bridge synthetic Object invoke()
    {
        return this.a();
    }
}
