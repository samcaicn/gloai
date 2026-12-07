package com.yunke.helper.ui.task;
final class TaskDataUtils$downResourcesWithResult$2$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic kotlinx.coroutines.CancellableContinuation a;

    TaskDataUtils$downResourcesWithResult$2$1$1(kotlinx.coroutines.CancellableContinuation p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(java.util.ArrayList p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "latestDownloadList");
        this.a.resumeWith(kotlin.Result.constructor-impl(new kotlin.Pair(Boolean.TRUE, p4)));
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((java.util.ArrayList) p1));
        return kotlin.Unit.INSTANCE;
    }
}
