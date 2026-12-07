package com.yunke.helper.autoTask;
final class AutoTaskQueueService$k$a extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic com.yunke.helper.autoTask.AutoTaskQueueService a;

    AutoTaskQueueService$k$a(com.yunke.helper.autoTask.AutoTaskQueueService p1)
    {
        this.a = p1;
        super(3);
        return;
    }

    public final void a(String p3, String p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "taskKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "logTag");
        com.yunke.helper.autoTask.AutoTaskQueueService.c(this.a, p3, p4, p5, Boolean.TRUE);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        this.a(((String) p1), ((String) p2), ((String) p3));
        return kotlin.Unit.INSTANCE;
    }
}
