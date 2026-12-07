package com.yunke.helper.ui.tree;
public final class TaskTreeHierarchicalActivity$initRecyclerView$3 implements com.chad.library.adapter.base.listener.OnItemChildClickListener {
    final synthetic com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity a;

    TaskTreeHierarchicalActivity$initRecyclerView$3(com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onItemChildClick(com.chad.library.adapter.base.BaseQuickAdapter p6, android.view.View p7, int p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "adapter");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "view");
        com.yunke.helper.ui.tree.adapter.TreeExpandableAdapter v6_3 = p6.getItem(p8);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v6_3, "null cannot be cast to non-null type com.yunke.helper.ui.tree.model.TreeNode");
        com.yunke.helper.ui.tree.adapter.TreeExpandableAdapter v6_6 = ((com.yunke.helper.ui.tree.model.TreeNode) v6_3);
        int v7_1 = p7.getId();
        com.yunke.helper.ui.tree.adapter.TreeExpandableAdapter v0_1 = 0;
        if (v7_1 == 2131362054) {
            com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity.Q(this.a, v6_6, (v6_6.m().isChecked() ^ 1));
            com.yunke.helper.ui.tree.adapter.TreeExpandableAdapter v6_2 = com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity.O(this.a);
            if (v6_2 != null) {
                v0_1 = v6_2;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            v0_1.notifyDataSetChanged();
            return;
        } else {
            if (v7_1 == 2131363545) {
                int v7_6 = com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity.O(this.a);
                if (v7_6 != 0) {
                    v0_1 = v7_6;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                }
                v0_1.toggleNode(v6_6);
                return;
            } else {
                if (v7_1 == 2131363952) {
                    if (!v6_6.v()) {
                        com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity.Q(this.a, v6_6, (v6_6.m().isChecked() ^ 1));
                        com.yunke.helper.ui.tree.adapter.TreeExpandableAdapter v6_5 = com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity.O(this.a);
                        if (v6_5 != null) {
                            v0_1 = v6_5;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        }
                        v0_1.notifyDataSetChanged();
                        return;
                    } else {
                        com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity v8_8 = v6_6.m().getName();
                        boolean v2 = v6_6.w();
                        StringBuilder v3_1 = new StringBuilder();
                        v3_1.append("点击部门: ");
                        v3_1.append(v8_8);
                        v3_1.append(", 当前展开状态: ");
                        v3_1.append(v2);
                        com.yunke.util.LogUtils.a.c(v3_1.toString());
                        int v7_13 = com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity.O(this.a);
                        if (v7_13 != 0) {
                            v0_1 = v7_13;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        }
                        v0_1.toggleNode(v6_6);
                        return;
                    }
                } else {
                    return;
                }
            }
        }
    }
}
