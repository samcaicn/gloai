package com.yunke.helper.script;
final class CoroutineScriptExecutor$i extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic kotlin.jvm.functions.Function1 a;

    CoroutineScriptExecutor$i(kotlin.jvm.functions.Function1 p1)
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
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "it");
        com.yunke.util.j.c("AutoTaskQueueService", "-中断----失败");
        kotlin.jvm.functions.Function1 v2_2 = this.a;
        if (v2_2 != null) {
            v2_2.invoke("失败");
        }
        return;
    }
}
