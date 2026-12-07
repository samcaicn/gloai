package com.yunke.helper.autoTask;
final class AutoTaskQueueService$k$c extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.autoTask.AutoTaskQueueService a;

    AutoTaskQueueService$k$c(com.yunke.helper.autoTask.AutoTaskQueueService p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((String) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "userId");
        com.yunke.helper.autoTask.AutoTaskQueueService.f(this.a, p2);
        return;
    }
}
