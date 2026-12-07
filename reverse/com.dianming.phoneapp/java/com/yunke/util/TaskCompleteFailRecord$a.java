package com.yunke.util;
final class TaskCompleteFailRecord$a extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic String a;

    TaskCompleteFailRecord$a(String p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final Boolean a(com.yunke.util.TaskCompleteFailRecord$FailModel p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "it");
        return Boolean.valueOf(kotlin.jvm.internal.Intrinsics.areEqual(p2.getKey(), this.a));
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.a(((com.yunke.util.TaskCompleteFailRecord$FailModel) p1));
    }
}
