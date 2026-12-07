package com.yunke.helper.autoTask;
final class AutoTaskQueueService$n0 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic com.yunke.helper.autoTask.AutoTaskQueueService a;

    AutoTaskQueueService$n0(com.yunke.helper.autoTask.AutoTaskQueueService p1)
    {
        this.a = p1;
        super(3);
        return;
    }

    public final void a(String p9, String p10, String p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "taskKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "logTag");
        com.yunke.helper.autoTask.AutoTaskQueueService.O(this.a, p9, p10, p11, 0, 8, 0);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        this.a(((String) p1), ((String) p2), ((String) p3));
        return kotlin.Unit.INSTANCE;
    }
}
