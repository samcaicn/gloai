package com.yunke.helper.script;
final class CheckAppInfoScriptSuspend$c extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic kotlinx.coroutines.CancellableContinuation a;

    CheckAppInfoScriptSuspend$c(kotlinx.coroutines.CancellableContinuation p1)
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
        kotlinx.coroutines.CancellableContinuation v0_5 = new StringBuilder();
        v0_5.append("-检测账号---");
        v0_5.append(p3);
        com.yunke.util.j.c("AutoTaskQueueService", v0_5.toString());
        if (this.a.isActive()) {
            this.a.resumeWith(kotlin.Result.constructor-impl(p3));
        }
        return;
    }
}
