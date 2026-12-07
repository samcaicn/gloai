package com.yunke.helper.autoTask;
final class AutoTaskQueueService$e1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.autoTask.AutoTaskQueueService a;

    AutoTaskQueueService$e1(com.yunke.helper.autoTask.AutoTaskQueueService p1)
    {
        this.a = p1;
        super(2);
        return;
    }

    public final void a(String p1, boolean p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "userId");
        com.yunke.helper.autoTask.AutoTaskQueueService.f(this.a, p1);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.a(((String) p1), ((Boolean) p2).booleanValue());
        return kotlin.Unit.INSTANCE;
    }
}
