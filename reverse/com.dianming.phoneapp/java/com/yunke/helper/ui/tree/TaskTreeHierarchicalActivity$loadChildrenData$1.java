package com.yunke.helper.ui.tree;
public final class TaskTreeHierarchicalActivity$loadChildrenData$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.tree.model.TreeNode a;
    final synthetic com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity b;
    final synthetic String c;

    TaskTreeHierarchicalActivity$loadChildrenData$1(com.yunke.helper.ui.tree.model.TreeNode p1, com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity p2, String p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public void a(com.yunke.entity.YunkeDataListEntity p2)
    {
        com.yunke.common.util.a.b(this.b, "加载子数据失败");
        return;
    }

    public void b(com.yunke.entity.YunkeDataListEntity p10)
    {
        com.yunke.util.LogUtils v0 = com.yunke.util.LogUtils.a;
        String v1_4 = this.a.m().getName();
        StringBuilder v2_2 = new StringBuilder();
        v2_2.append("网络请求成功: ");
        v2_2.append(v1_4);
        v0.c(v2_2.toString());
        StringBuilder v2_0 = 0;
        if (p10 != null) {
            String v10_1 = p10.getData();
            if (v10_1 != null) {
                String v3_0 = this.b;
                StringBuilder v4_0 = this.c;
                com.yunke.helper.ui.tree.model.TreeNode v5 = this.a;
                String v6_0 = v10_1.size();
                String v7_1 = new StringBuilder();
                v7_1.append("获取到 ");
                v7_1.append(v6_0);
                v7_1.append(" 个子项");
                v0.c(v7_1.toString());
                String v6_3 = com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity.N(v3_0);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_0, "parentId");
                v6_3.put(v4_0, v10_1);
                if (v10_1.isEmpty()) {
                    com.yunke.common.util.a.b(v3_0, "该部门下暂无数据");
                } else {
                    com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity.K(v3_0, v5, v10_1);
                    if (v5.m().isChecked()) {
                        String v10_5 = v5.m().getName();
                        StringBuilder v4_3 = new StringBuilder();
                        v4_3.append("父节点已预选，应用级联选择: ");
                        v4_3.append(v10_5);
                        v0.c(v4_3.toString());
                        com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity.S(v3_0, v5);
                    }
                    String v10_7 = com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity.O(v3_0);
                    if (v10_7 != null) {
                        v2_0 = v10_7;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    }
                    v2_0.expandNodeWithData(v5);
                    com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity.V(v3_0);
                    com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity.T(v3_0);
                    String v10_10 = v5.l().size();
                    StringBuilder v2_4 = new StringBuilder();
                    v2_4.append("展开完成，子节点数量: ");
                    v2_4.append(v10_10);
                    v0.c(v2_4.toString());
                }
                v2_0 = kotlin.Unit.INSTANCE;
            }
        }
        if (v2_0 == null) {
            String v10_12 = this.b;
            v0.c("响应数据为空");
            com.yunke.common.util.a.b(v10_12, "该部门下暂无数据");
        }
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        com.yunke.common.util.a.b(this.b, "网络异常");
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }
}
