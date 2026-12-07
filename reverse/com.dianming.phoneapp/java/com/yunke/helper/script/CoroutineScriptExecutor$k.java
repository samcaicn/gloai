package com.yunke.helper.script;
final class CoroutineScriptExecutor$k extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic kotlin.jvm.functions.Function1 a;

    CoroutineScriptExecutor$k(kotlin.jvm.functions.Function1 p1)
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
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "result");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "tag");
        com.yunke.helper.script.Script.a.V(p2, p3);
        kotlin.jvm.functions.Function1 v3_1 = this.a;
        if (v3_1 != null) {
            v3_1.invoke(p2);
        }
        return;
    }
}
