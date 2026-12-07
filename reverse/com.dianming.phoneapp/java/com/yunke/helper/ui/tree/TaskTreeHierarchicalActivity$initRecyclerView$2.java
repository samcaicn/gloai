package com.yunke.helper.ui.tree;
final class TaskTreeHierarchicalActivity$initRecyclerView$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity a;

    TaskTreeHierarchicalActivity$initRecyclerView$2(com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity p1)
    {
        this.a = p1;
        super(2);
        return;
    }

    public final void a(com.yunke.helper.ui.tree.model.TreeNode p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "node");
        if (p3 != 0) {
            if (!p2.l().isEmpty()) {
                int v3_1 = com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity.O(this.a);
                if (v3_1 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v3_1 = 0;
                }
                v3_1.expandNodeWithData(p2);
                com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity.V(this.a);
            } else {
                com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity.R(this.a, p2);
                return;
            }
        }
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.a(((com.yunke.helper.ui.tree.model.TreeNode) p1), ((Boolean) p2).booleanValue());
        return kotlin.Unit.INSTANCE;
    }
}
