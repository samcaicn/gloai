package com.yunke.helper.utils;
final class JiKeDataUtils$b extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic kotlinx.coroutines.CancellableContinuation a;

    JiKeDataUtils$b(kotlinx.coroutines.CancellableContinuation p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(java.util.ArrayList p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "it");
        if (this.a.isActive()) {
            this.a.resumeWith(kotlin.Result.constructor-impl(Boolean.TRUE));
        }
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((java.util.ArrayList) p1));
        return kotlin.Unit.INSTANCE;
    }
}
