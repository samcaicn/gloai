package com.yunke.helper.ui.tree;
final class TaskTreeSearchActivity$initSearch$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.tree.TaskTreeSearchActivity a;

    TaskTreeSearchActivity$initSearch$2(com.yunke.helper.ui.tree.TaskTreeSearchActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((java.util.List) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(java.util.List p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p4, "list");
        com.yunke.helper.ui.materialHome.adapter.TaskTreeAdapter v2 = 0;
        if (p4.isEmpty()) {
            java.util.List v4_1 = com.yunke.helper.ui.tree.TaskTreeSearchActivity.L(this.a);
            if (v4_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v4_1 = 0;
            }
            v4_1.setNewInstance(0);
            return;
        } else {
            com.yunke.helper.ui.materialHome.adapter.TaskTreeAdapter v0_2 = com.yunke.helper.ui.tree.TaskTreeSearchActivity.L(this.a);
            if (v0_2 != null) {
                v2 = v0_2;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            v2.setNewInstance(kotlin.collections.CollectionsKt.toMutableList(p4));
            return;
        }
    }
}
