package com.yunke.helper.autoTask;
final class AutoTaskQueueService$u0 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function4 {
    final synthetic com.yunke.helper.autoTask.AutoTaskQueueService a;

    AutoTaskQueueService$u0(com.yunke.helper.autoTask.AutoTaskQueueService p1)
    {
        this.a = p1;
        super(4);
        return;
    }

    public final void a(String p2, String p3, java.util.List p4, boolean p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "checkList");
        com.yunke.helper.autoTask.AutoTaskQueueService.H(this.a, p2, p3, p4, p5);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3, Object p4)
    {
        this.a(((String) p1), ((String) p2), ((java.util.List) p3), ((Boolean) p4).booleanValue());
        return kotlin.Unit.INSTANCE;
    }
}
