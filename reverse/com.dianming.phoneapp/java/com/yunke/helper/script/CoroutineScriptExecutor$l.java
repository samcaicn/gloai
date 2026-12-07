package com.yunke.helper.script;
final class CoroutineScriptExecutor$l extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic kotlin.jvm.functions.Function1 a;

    CoroutineScriptExecutor$l(kotlin.jvm.functions.Function1 p1)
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
        kotlin.jvm.functions.Function1 v2_1 = this.a;
        if (v2_1 != null) {
            v2_1.invoke("失败");
        }
        return;
    }
}
