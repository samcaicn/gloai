package com.yunke.helper.script;
final class CoroutineScriptExecutor$a extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic kotlin.jvm.functions.Function0 a;

    CoroutineScriptExecutor$a(kotlin.jvm.functions.Function0 p1)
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
        kotlin.jvm.functions.Function0 v2_1 = this.a;
        if (v2_1 != null) {
            v2_1.invoke();
        }
        return;
    }
}
