package com.yunke.helper.script;
final class CoroutineScriptExecutor$g extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic boolean a;
    final synthetic kotlin.jvm.functions.Function1 b;

    CoroutineScriptExecutor$g(boolean p1, kotlin.jvm.functions.Function1 p2)
    {
        this.a = p1;
        this.b = p2;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((String) p1), ((String) p2));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(String p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "result");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "tag");
        com.yunke.helper.script.Script v0_5 = this.a;
        String v1_2 = new StringBuilder();
        v1_2.append("-中断----");
        v1_2.append(p4);
        v1_2.append("--");
        v1_2.append(v0_5);
        com.yunke.util.j.c("AutoTaskQueueService", v1_2.toString());
        if (this.a) {
            com.yunke.helper.script.Script.a.V(p4, p5);
        }
        kotlin.jvm.functions.Function1 v5_1 = this.b;
        if (v5_1 != null) {
            v5_1.invoke(p4);
        }
        return;
    }
}
