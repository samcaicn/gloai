package com.yunke.helper.script;
final class CheckAppInfoScriptSuspend$d extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic kotlinx.coroutines.CancellableContinuation a;

    CheckAppInfoScriptSuspend$d(kotlinx.coroutines.CancellableContinuation p1)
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

    public final void invoke(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "result");
        Object v0_4 = new StringBuilder();
        v0_4.append("-检测账号---");
        v0_4.append(p3);
        com.yunke.util.j.c("AutoTaskQueueService", v0_4.toString());
        if (this.a.isActive()) {
            this.a.resumeWith(kotlin.Result.constructor-impl("主动中断"));
        }
        return;
    }
}
