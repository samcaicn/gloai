package com.yunke.helper.utils;
final class JiKeDataUtils$c extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic kotlinx.coroutines.CancellableContinuation a;

    JiKeDataUtils$c(kotlinx.coroutines.CancellableContinuation p1)
    {
        this.a = p1;
        super(0);
        return;
    }

    public bridge synthetic Object invoke()
    {
        this.invoke();
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke()
    {
        if (this.a.isActive()) {
            this.a.resumeWith(kotlin.Result.constructor-impl(Boolean.FALSE));
        }
        return;
    }
}
