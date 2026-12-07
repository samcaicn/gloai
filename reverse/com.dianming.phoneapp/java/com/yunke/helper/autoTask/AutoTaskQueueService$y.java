package com.yunke.helper.autoTask;
final class AutoTaskQueueService$y extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic com.yunke.helper.autoTask.AutoTaskQueueService a;

    AutoTaskQueueService$y(com.yunke.helper.autoTask.AutoTaskQueueService p1)
    {
        this.a = p1;
        super(3);
        return;
    }

    public final void a(String p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "<anonymous parameter 1>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "<anonymous parameter 2>");
        com.yunke.helper.autoTask.AutoTaskQueueService.f(this.a, p2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        this.a(((String) p1), ((String) p2), ((String) p3));
        return kotlin.Unit.INSTANCE;
    }
}
