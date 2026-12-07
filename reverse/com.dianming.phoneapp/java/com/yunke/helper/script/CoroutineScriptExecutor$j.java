package com.yunke.helper.script;
final class CoroutineScriptExecutor$j extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    public static final com.yunke.helper.script.CoroutineScriptExecutor$j a;

    static CoroutineScriptExecutor$j()
    {
        com.yunke.helper.script.CoroutineScriptExecutor$j.a = new com.yunke.helper.script.CoroutineScriptExecutor$j();
        return;
    }

    CoroutineScriptExecutor$j()
    {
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
        return;
    }
}
