package com.yunke.helper.autoTask;
final class AutoTaskQueueService$b0 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.autoTask.AutoTaskQueueService a;
    final synthetic com.yunke.common.net.entity.TaskEntity b;

    AutoTaskQueueService$b0(com.yunke.helper.autoTask.AutoTaskQueueService p1, com.yunke.common.net.entity.TaskEntity p2)
    {
        this.a = p1;
        this.b = p2;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((String) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(String p3)
    {
        int v1_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "userId");
        com.yunke.helper.autoTask.AutoTaskQueueService v0_1 = this.a;
        int v1_0 = this.b;
        if (v1_0 == 0) {
            v1_1 = 0;
        } else {
            v1_1 = v1_0.getTaskKey();
        }
        v0_1.V(p3, v1_1);
        return;
    }
}
