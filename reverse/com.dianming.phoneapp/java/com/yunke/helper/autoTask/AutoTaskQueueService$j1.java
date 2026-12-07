package com.yunke.helper.autoTask;
final class AutoTaskQueueService$j1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function5 {
    final synthetic com.yunke.helper.autoTask.AutoTaskQueueService a;

    AutoTaskQueueService$j1(com.yunke.helper.autoTask.AutoTaskQueueService p1)
    {
        this.a = p1;
        super(5);
        return;
    }

    public final void a(boolean p8, String p9, java.util.List p10, String p11, boolean p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "list");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "type");
        com.yunke.helper.autoTask.AutoTaskQueueService.y(this.a, p8, p9, p10, p11, p12);
        return;
    }

    public bridge synthetic Object invoke(Object p7, Object p8, Object p9, Object p10, Object p11)
    {
        this.a(((Boolean) p7).booleanValue(), ((String) p8), ((java.util.List) p9), ((String) p10), ((Boolean) p11).booleanValue());
        return kotlin.Unit.INSTANCE;
    }
}
