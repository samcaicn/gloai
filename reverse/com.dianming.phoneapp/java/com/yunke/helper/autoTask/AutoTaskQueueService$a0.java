package com.yunke.helper.autoTask;
final class AutoTaskQueueService$a0 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    public static final com.yunke.helper.autoTask.AutoTaskQueueService$a0 a;

    static AutoTaskQueueService$a0()
    {
        com.yunke.helper.autoTask.AutoTaskQueueService$a0.a = new com.yunke.helper.autoTask.AutoTaskQueueService$a0();
        return;
    }

    AutoTaskQueueService$a0()
    {
        super(2);
        return;
    }

    public final void a(String p5, android.content.Context p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "serviceContext");
        com.yunke.helper.autoTask.AiAutoDBUtil v0_2 = com.yunke.helper.autoTask.AiAutoDBUtil.a;
        java.util.List v3 = 0;
        if (com.yunke.helper.autoTask.AiAutoDBUtil.x(v0_2, 0, 1, 0) == null) {
            v3 = kotlin.collections.CollectionsKt.listOf("36");
        }
        v0_2.A(p5, p6, v3);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.a(((String) p1), ((android.content.Context) p2));
        return kotlin.Unit.INSTANCE;
    }
}
