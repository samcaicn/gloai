package com.yunke.helper.autoTask;
final class AutoTaskQueueService$e extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.autoTask.AutoTaskQueueService a;

    AutoTaskQueueService$e(com.yunke.helper.autoTask.AutoTaskQueueService p1)
    {
        this.a = p1;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((String) p1), ((String) p2));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "<anonymous parameter 1>");
        com.yunke.helper.autoTask.AutoTaskQueueService.f(this.a, p2);
        return;
    }
}
