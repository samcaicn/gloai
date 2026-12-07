package com.yunke.helper.ui.tree;
final class TaskTreeHierarchicalActivity$initRecyclerView$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity a;

    TaskTreeHierarchicalActivity$initRecyclerView$1(com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity p1)
    {
        this.a = p1;
        super(2);
        return;
    }

    public final void a(com.yunke.helper.ui.tree.model.TreeNode p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "node");
        com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity.P(this.a).o(p3, p2.m());
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.a(((com.yunke.helper.ui.tree.model.TreeNode) p1), ((Boolean) p2).booleanValue());
        return kotlin.Unit.INSTANCE;
    }
}
