package com.yunke.helper.ui.tree;
final class TaskTreeFragment$onViewCreated$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.tree.TaskTreeFragment a;

    TaskTreeFragment$onViewCreated$1(com.yunke.helper.ui.tree.TaskTreeFragment p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((androidx.activity.OnBackPressedCallback) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.activity.OnBackPressedCallback p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$this$addCallback");
        com.yunke.util.LogUtils.a.c("---处理返回逻辑---");
        this.a.w();
        return;
    }
}
