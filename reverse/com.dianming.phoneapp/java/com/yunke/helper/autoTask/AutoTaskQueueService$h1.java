package com.yunke.helper.autoTask;
final class AutoTaskQueueService$h1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.autoTask.AutoTaskQueueService a;

    AutoTaskQueueService$h1(com.yunke.helper.autoTask.AutoTaskQueueService p1)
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

    public final void invoke(String p11, String p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "appInstanceJson");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "taskEntityJson");
        com.yunke.helper.autoTask.AiTaskAutoUtil.I1(com.yunke.helper.autoTask.AiTaskAutoUtil.a, this.a, p11, p12, 0, 0, 0, 56, 0);
        return;
    }
}
