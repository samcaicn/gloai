package com.yunke.helper.autoTask;
public final class AutoTaskQueueService$updateTaskStatus$1 implements com.yunke.helper.autoTask.AiNetUtil$TaskCallback {
    final synthetic com.yunke.helper.autoTask.AutoTaskQueueService a;

    AutoTaskQueueService$updateTaskStatus$1(com.yunke.helper.autoTask.AutoTaskQueueService p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p9, String p10, String p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "action");
        com.yunke.helper.autoTask.AutoTaskQueueService.O(this.a, p9, p10, p11, 0, 8, 0);
        return;
    }
}
